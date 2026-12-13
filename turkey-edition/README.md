# SELİMQUAKE TÜRKİYE

Türkiye'ye özel, ana SELİM QUAKE uygulamasından ayrı geliştirilen bağımsız web prototipi.

## Uygulama olarak kurma
Bu proje, Windows 10/11'de Chrome veya Microsoft Edge üzerinden masaüstü uygulaması olarak kurulabilecek bir PWA (ilerleyen web uygulaması) şeklinde hazırlanıyor. GitHub Pages yayını tamamlanıp HTTPS bağlantısı açıldığında tarayıcı menüsünden **Uygulamayı yükle** seçeneği kullanılabilir. Yayın adresi henüz doğrulanmadı; bu nedenle şu anda kurulum bağlantısı hazır değildir.

GitHub Pages dağıtımı `.github/workflows/deploy-turkey-edition.yml` iş akışıyla hazırlanmıştır. Depo ayarlarında Pages kaynağı **GitHub Actions** olarak etkinleştirilmelidir. Harita ve canlı deprem verileri için internet bağlantısı gerekir. Uygulama kabuğu önbelleğe alınır; deprem verilerinin çevrimdışı güncellenmesi mümkün değildir.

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
- M 2, M 3, M 4 ve M 5 alt sınır büyüklük filtreleri.
- PWA manifesti, uygulama simgesi ve temel uygulama kabuğu önbelleği.

## Önemli sınırlamalar
- USGS verisi tek veri kaynağıdır; AFAD/Kandilli verilerinin tamamını veya her küçük depremi kapsadığı garanti edilmez.
- Türkiye alanı bu prototipte yaklaşık bir sınır poligonu ile filtrelenir; resmî idari sınır verisi değildir.
- Dalga halkaları fiziksel olarak basitleştirilmiş görsel simülasyondur. Etkilenen alan/hasar tahmini veya resmî erken uyarı değildir.
- Resmî uyarılarda AFAD ve yetkili kurumların duyuruları esas alınmalıdır.

## Sonraki geliştirme adımları
Önce GitHub Pages yayını ve Windows 10/11 üzerinde kurulum kontrolü; ardından resmî Türkiye sınır geometrisi, AFAD/Kandilli veri seçeneklerinin araştırılması, daha kapsamlı ayarlar ve bildirimler. Ayrı bir Windows yükleyicisi ancak güvenli şekilde oluşturulup test edildikten sonra değerlendirilecektir.
