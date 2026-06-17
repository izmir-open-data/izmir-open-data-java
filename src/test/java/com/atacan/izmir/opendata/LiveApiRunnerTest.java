package com.atacan.izmir.opendata;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfSystemProperty;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

@Tag("live")
public class LiveApiRunnerTest {

    @Test
    public void testAllEndpointsLive() throws Exception {
        System.out.println("===============================================");
        System.out.println("🚀 CANLI API TESTİ (LIVE TESTING) BAŞLIYOR 🚀");
        System.out.println("===============================================");

        IzmirDataClient client = IzmirDataClientBuilder.builder().build();
        Method[] clientMethods = IzmirDataClient.class.getDeclaredMethods();

        int successCount = 0;
        int errorCount = 0;
        int skippedCount = 0;

        for (Method clientMethod : clientMethods) {
            // Sadece alt servisleri döndüren metotları al (eshot(), bisim() vb.)
            if (clientMethod.getParameterCount() == 0 && clientMethod.getReturnType().isInterface()) {
                Object serviceInstance = clientMethod.invoke(client);
                Class<?> serviceInterface = clientMethod.getReturnType();

                System.out.println("\n-> Taranıyor: " + serviceInterface.getSimpleName());

                for (Method serviceMethod : serviceInterface.getDeclaredMethods()) {
                    // Sadece parametresiz, Senkron (Async olmayan) ve Deprecated olmayanları test et
                    if (serviceMethod.getParameterCount() == 0 
                            && !serviceMethod.getName().endsWith("Async")) {
                        
                        if (serviceMethod.isAnnotationPresent(Deprecated.class)) {
                            System.out.printf("  [SKIPPED] %s (Deprecated)%n", serviceMethod.getName());
                            skippedCount++;
                            continue;
                        }

                        long startTime = System.currentTimeMillis();
                        try {
                            serviceMethod.invoke(serviceInstance);
                            long duration = System.currentTimeMillis() - startTime;
                            System.out.printf("  [OK] %s - %d ms%n", serviceMethod.getName(), duration);
                            successCount++;
                        } catch (InvocationTargetException e) {
                            long duration = System.currentTimeMillis() - startTime;
                            Throwable cause = e.getCause();
                            System.out.printf("  [FAIL] %s - %d ms - Hata: %s%n", serviceMethod.getName(), duration, cause.getMessage());
                            errorCount++;
                        } catch (Exception e) {
                            System.out.printf("  [ERROR] %s - Beklenmeyen Hata: %s%n", serviceMethod.getName(), e.getMessage());
                            errorCount++;
                        }
                    }
                }
            }
        }

        System.out.println("\n===============================================");
        System.out.println("📊 TEST ÖZETİ");
        System.out.println("Başarılı: " + successCount);
        System.out.println("Hatalı  : " + errorCount);
        System.out.println("Atlanan : " + skippedCount);
        System.out.println("===============================================");
    }
}
