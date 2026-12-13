# SELİMQUAKE TÜRKİYE

Türkiye'ye özel, ana SELİM QUAKE uygulamasından ayrı geliştirilen bağımsız web prototipi.

## Açma
GitHub Pages henüz bu klasör için yapılandırılmadı. İlk prototipi görmek için `turkey-edition/index.html` dosyasını bir web sunucusunda açın. Harita döşemeleri ve deprem verileri için internet bağlantısı gerekir.

## Ürün kimliği
- Görünen uygulama adı: **SELİMQUAKE TÜRKİYE**
- Kaynak klasörü: `turkey-edition/`
- Ana uygulamanın `main` dalı değiştirilmedi; çalışmalar `turkey-edition` dalında tutulur.

## Bu ilk prototipte
- Türkiye haritası başlangıç görünümü ve Türkiye sınırlarına göre filtrelenen deprem listesi.
- Son 30 günlük USGS deprem verisi; otomatik 60 saniyelik yenileme.
- Deprem listesi ve harita için M 2, M 3, M 4 ve M 5 alt sınır filtreleri.
- Deprem merkezinde beyaz **X** işareti.
- **P dalgası:** lacivert, yaklaşık 6 km/s hızla büyüyen halka.
- **S dalgası:** kırmızı, yaklaşık 3.5 km/s hızla büyüyen halka.
- Deprem seçilince dalga halkaları, depremin oluşma zamanından itibaren geçen süreye göre konumlanır.
- Ses düğmesi açılırsa, ilk veri yüklemesinden sonraki yenilemelerde yeni USGS kayıtları bulunduğunda kısa bir ses çalar.

## Önemli sınırlamalar
- USGS verisi tek veri kaynağıdır; AFAD/Kandilli verilerinin tamamını veya her küçük depremi kapsadığı garanti edilmez.
- Türkiye alanı bu prototipte yaklaşık bir sınır poligonu ile filtrelenir; resmî idari sınır verisi değildir.
- Dalga halkaları fiziksel olarak basitleştirilmiş görsel simülasyondur. Etkilenen alan/hasar tahmini veya resmî erken uyarı değildir.
- Resmî uyarılarda AFAD ve yetkili kurumların duyuruları esas alınmalıdır.

## Sonraki geliştirme adımları
Resmî Türkiye sınır geometrisi, AFAD/Kandilli veri seçeneklerinin araştırılması, daha kapsamlı ayarlar ve bildirimler, ardından Windows/Android paketleri.
