# İzmir Open Data Java SDK - Desteklenen Servisler

Bu SDK, İzmir Büyükşehir Belediyesi Açık Veri Portalı üzerinde bulunan toplam 30 ana kategorideki (servis) veriye erişim sağlar. Aşağıda `IzmirDataClient` üzerinden ulaşabileceğiniz tüm servis arayüzleri listelenmiştir:

- **AfetlerService** (`client.afetler()`) - Afet toplanma alanları ve acil durum konumları.
- **BisimService** (`client.bisim()`) - BİSİM akıllı bisiklet istasyonları ve doluluk oranları.
- **CografiService** (`client.cografi()`) - Coğrafi bilgi sistemleri verileri.
- **EczanelerService** (`client.eczaneler()`) - Nöbetçi eczaneler ve genel eczane listesi.
- **EgitimService** (`client.egitim()`) - Eğitim kurumları ve okul yerleşkeleri.
- **EshotService** (`client.eshot()`) - Otobüs hatları, hareket saatleri ve durak bilgileri.
- **EtkinliklerService** (`client.etkinlikler()`) - Şehirdeki kültürel ve sanatsal etkinlikler.
- **HizmetService** (`client.hizmet()`) - Çeşitli belediye hizmet noktaları.
- **IklimService** (`client.iklim()`) - Hava kalitesi, hava durumu ve iklimsel veriler.
- **IzbanService** (`client.izban()`) - İZBAN istasyonları ve sefer tarifeleri.
- **IzmirimkartService** (`client.izmirimkart()`) - Bakiye yükleme noktaları ve kart bayileri.
- **IzsuService** (`client.izsu()`) - İZSU baraj doluluk oranları ve su kesintileri.
- **IztekService** (`client.iztek()`) - Teknoloji ve inovasyon merkezleri.
- **KamuService** (`client.kamu()`) - Kamu binaları ve resmi daireler.
- **KutuphaneService** (`client.kutuphane()`) - Kütüphaneler ve kitap kafe konumları.
- **MetroService** (`client.metro()`) - İzmir Metrosu istasyonları ve sefer saatleri.
- **MuhtarliklarService** (`client.muhtarliklar()`) - Muhtarlık binaları ve iletişim bilgileri.
- **OtoparkService** (`client.otopark()`) - Otopark konumları, kapasiteleri ve anlık doluluk oranları.
- **PazarlarService** (`client.pazarlar()`) - Pazar yerleri ve hal fiyatları.
- **PlajService** (`client.plaj()`) - Plajlar, mavi bayrak durumları ve deniz suyu sıcaklıkları.
- **SaglikService** (`client.saglik()`) - Hastaneler ve sağlık ocakları.
- **SosyalService** (`client.sosyal()`) - Sosyal yardım merkezleri ve tesisler.
- **SporService** (`client.spor()`) - Spor salonları, stadyumlar ve yürüyüş yolları.
- **TaksiService** (`client.taksi()`) - Taksi durakları.
- **TarihiService** (`client.tarihi()`) - Tarihi yerler, müzeler ve turistik mekanlar.
- **TrafikService** (`client.trafik()`) - Anlık trafik yoğunluğu ve kameralar.
- **TramvayService** (`client.tramvay()`) - Tramvay hatları (Karşıyaka, Konak vb.) ve sefer sıklıkları.
- **TrenService** (`client.tren()`) - Nostaljik tramvay ve diğer raylı sistemler.
- **VapurService** (`client.vapur()`) - İZDENİZ vapur iskeleleri, hatlar ve sefer saatleri.
- **WizmirnetService** (`client.wizmirnet()`) - Ücretsiz Wi-Fi noktaları (WizmirNET).

> Her bir servisin içerisindeki uç noktaların (metotların) hem senkron (Örn: `getList()`) hem de asenkron (Örn: `getListAsync()`) versiyonları mevcuttur. Asenkron metotlar `CompletableFuture` döndürür.
