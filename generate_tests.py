import os
import ast

endpoints_dir = "/Users/atacan/ata-codes/izmir-open-data-py/src/izmir_open_data/endpoints"
java_test_base_dir = "/Users/atacan/ata-codes/izmir-open-data-java/src/test/java/com/atacan/izmir/opendata"

services = []

def to_camel_case(snake_str):
    components = snake_str.split('_')
    return components[0] + ''.join(x.title() for x in components[1:])

def to_pascal_case(snake_str):
    return ''.join(x.title() for x in snake_str.split('_'))

for filename in os.listdir(endpoints_dir):
    if not filename.endswith(".py") or filename in ["__init__.py", "base.py"]:
        continue
    
    module_name = filename[:-3]
    filepath = os.path.join(endpoints_dir, filename)
    with open(filepath, "r", encoding="utf-8") as f:
        tree = ast.parse(f.read(), filename=filepath)
    
    endpoint_classes = [node for node in tree.body if isinstance(node, ast.ClassDef) and any(b.id == 'BaseEndpoint' for b in node.bases if isinstance(b, ast.Name))]
    if not endpoint_classes:
        continue
        
    cls = endpoint_classes[0]
    service_name = to_pascal_case(module_name) + "Service"
    impl_name = to_pascal_case(module_name) + "ServiceImpl"
    test_class_name = to_pascal_case(module_name) + "ServiceTest"
    
    methods = []
    
    for node in cls.body:
        if isinstance(node, ast.AsyncFunctionDef):
            method_name = node.name
            if method_name.startswith("get_") or method_name.startswith("post_"):
                url = ""
                http_method = "GET"
                for child in ast.walk(node):
                    if isinstance(child, ast.Call) and getattr(child.func, 'attr', '') in ['get', 'post']:
                        http_method = child.func.attr.upper()
                        if child.args and isinstance(child.args[0], ast.Constant):
                            url = child.args[0].value
                
                return_type = "Object"
                if node.returns:
                    if isinstance(node.returns, ast.Subscript):
                        if getattr(node.returns.value, 'id', '') == 'OnemliYerWrapper':
                            return_type = "OnemliYerWrapper<DefaultOnemliYer>"
                        elif getattr(node.returns.value, 'id', '') == 'list':
                            return_type = "java.util.List<Object>"
                    elif getattr(node.returns, 'id', '') == 'dict':
                        return_type = "java.util.Map<String, Object>"
                
                if url:
                    methods.append({
                        "name": to_camel_case(method_name),
                        "url": url,
                        "http_method": http_method,
                        "return_type": return_type
                    })
                
    services.append({
        "module": module_name,
        "service_name": service_name,
        "impl_name": impl_name,
        "test_class_name": test_class_name,
        "methods": methods
    })

for s in services:
    pkg_dir = os.path.join(java_test_base_dir, "service", s['module'])
    os.makedirs(pkg_dir, exist_ok=True)
    
    test_code = f"package com.atacan.izmir.opendata.service.{s['module']};\n\n"
    test_code += "import com.atacan.izmir.opendata.client.ApiClient;\n"
    test_code += "import com.fasterxml.jackson.databind.DeserializationFeature;\n"
    test_code += "import com.fasterxml.jackson.databind.ObjectMapper;\n"
    test_code += "import okhttp3.OkHttpClient;\n"
    test_code += "import okhttp3.mockwebserver.MockResponse;\n"
    test_code += "import okhttp3.mockwebserver.MockWebServer;\n"
    test_code += "import okhttp3.mockwebserver.RecordedRequest;\n"
    test_code += "import org.junit.jupiter.api.AfterEach;\n"
    test_code += "import org.junit.jupiter.api.BeforeEach;\n"
    test_code += "import org.junit.jupiter.api.Test;\n\n"
    test_code += "import java.io.IOException;\n"
    test_code += "import static org.junit.jupiter.api.Assertions.*;\n\n"
    
    test_code += f"class {s['test_class_name']} {{\n\n"
    test_code += "    private MockWebServer mockWebServer;\n"
    test_code += f"    private {s['service_name']} service;\n\n"
    
    test_code += "    @BeforeEach\n"
    test_code += "    void setUp() throws IOException {\n"
    test_code += "        mockWebServer = new MockWebServer();\n"
    test_code += "        mockWebServer.start();\n"
    test_code += "        ObjectMapper mapper = new ObjectMapper().configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);\n"
    test_code += "        ApiClient apiClient = new ApiClient(new OkHttpClient(), mapper, mockWebServer.url(\"/\").toString());\n"
    test_code += f"        service = new {s['impl_name']}(apiClient);\n"
    test_code += "    }\n\n"
    
    test_code += "    @AfterEach\n"
    test_code += "    void tearDown() throws IOException {\n"
    test_code += "        mockWebServer.shutdown();\n"
    test_code += "    }\n\n"
    
    for m in s['methods']:
        test_method_name = "test" + m['name'][0].upper() + m['name'][1:]
        url = m['url']
        if not url.startswith("/"):
            url = "/" + url
            
        mock_body = "{}"
        if m['return_type'].startswith("java.util.List"):
            mock_body = "[]"
        elif "OnemliYerWrapper" in m['return_type']:
            mock_body = "{\\\"kayit_sayisi\\\": 0, \\\"sayfa_numarasi\\\": 0, \\\"sayfa_basina_kayit_sayisi\\\": 0, \\\"toplam_sayfa_sayisi\\\": 0, \\\"kayitlar\\\": []}"

        test_code += "    @Test\n"
        test_code += f"    void {test_method_name}() throws Exception {{\n"
        test_code += f"        mockWebServer.enqueue(new MockResponse().setBody(\"{mock_body}\").setResponseCode(200));\n\n"
        test_code += "        // Call service method\n"
        test_code += f"        var result = service.{m['name']}();\n"
        test_code += "        assertNotNull(result);\n\n"
        test_code += "        // Verify request\n"
        test_code += "        RecordedRequest request = mockWebServer.takeRequest();\n"
        test_code += f"        assertEquals(\"{m['http_method']}\", request.getMethod());\n"
        test_code += f"        assertEquals(\"{url}\", request.getPath());\n"
        test_code += "    }\n\n"
        
    test_code += "}\n"
    
    with open(os.path.join(pkg_dir, f"{s['test_class_name']}.java"), "w", encoding="utf-8") as f:
        f.write(test_code)

print(f"Generated tests for {len(services)} services.")
