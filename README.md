# SELİM QUAKE 1.2.0

Windows 10/11 için masaüstü deprem takip uygulaması.

## 1.2.0 yenilikleri
- Üst çubukta konum ve koordinat gösterimi
- İlk açılış konumu Bolu, Türkiye (40.735°N, 31.606°E)
- İsteğe bağlı konum bulma (izin verilirse)
- Dil seçenekleri: yalnızca TR ve EN
- Uygulama paketine dahil dört WAV ses efekti
- Türkçe/İngilizce sesli deprem anonsu
- Dünya ve Türkiye deprem haritası, son 30 gün, dakikalık yenileme

## Geliştirme
```bash
npm install
npm start
npm run dist:win
```

Ses efektleri `assets/sounds/` klasöründedir ve Windows kurulumuna dahil edilir.
Veri kaynağı: USGS Earthquake Hazards Program. Harita: OpenStreetMap.
Tsunami alanı yalnızca USGS kataloğundaki işareti gösterir; resmî tsunami/acil durum uyarısı değildir.
