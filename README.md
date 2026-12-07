# SELİM QUAKE 1.2.0

Windows 10/11 için harita merkezli masaüstü deprem takip uygulaması.\n\n**Selim tarafından AI yardımıyla yapılmıştır.**

## 1.2.0 özellikleri
- Harita ana ekrandır; Dünya ve Türkiye görünümleri bulunur.
- Depremler büyüklüklerine göre renkli işaretlerle gösterilir.
- Deprem seçilince yaklaşık P (birincil) ve S (ikincil) dalga halkaları görüntülenir.
- Konum izni verilirse gerçek konum haritada mavi işaretle ve koordinatlarla gösterilir.
- Konum izni verilmezse Bolu varsayılan başlangıç noktası olarak kalır.
- Arayüz, deprem ayrıntıları ve sesli anonslar TR/EN diline göre değişir.
- Yeni deprem ve tsunami alarmı ses efektleri `assets/sounds/` klasöründedir.
- Ayarlardan koyu/açık tema, Türkçe/İngilizce ve ses efektleri seçilebilir; tercihler cihazda saklanır.
- Instagram: https://www.instagram.com/selimquake_eartquake/
- Deprem verileri USGS'den alınır ve dakikada bir yenilenir.

## Önemli açıklamalar
- P ve S halkaları, ortalama hızlarla çizilen yaklaşık görsel anlatımlardır. Yer altındaki gerçek dalga yayılımını ölçmez ve erken uyarı sistemi değildir.
- Konumun gösterilmesi için Windows/uygulama konum iznine izin verilmelidir.
- Tsunami veya acil durum uyarısı için bu uygulamaya güvenilmemelidir. Resmî kurumların duyurularını takip edin.

## Geliştirme
```bash
npm install
npm start
npm run dist:win
```

Veri: USGS Earthquake Hazards Program. Harita: OpenStreetMap. Ses dosyaları: `assets/sounds/`.
