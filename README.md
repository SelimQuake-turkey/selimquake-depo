# SELİM QUAKE

Windows 10/11 için masaüstü deprem takip uygulaması.

## Özellikler
- Dünya ve Türkiye deprem haritası (OpenStreetMap / Leaflet)
- USGS kataloğundan son 30 günün kayıtları
- Deprem büyüklüğü, derinliği, konumu ve zamanı
- Türkçe sesli anons (uygulama içinde Sesi Aç seçeneği)
- Dakikada bir otomatik yenileme

## Windows uygulaması
GitHub Actions, `v*` etiketi oluşturulduğunda Windows kurulum dosyasını üretir. Releases bölümünden `SELIM-QUAKE-Setup-1.0.0.exe` indirilebilir.

## Yerel geliştirme
```bash
npm install
npm start
npm run dist:win
```

Veri kaynağı: USGS Earthquake Hazards Program. Harita: OpenStreetMap. Bu uygulama resmî acil durum veya tsunami uyarı sistemi değildir.
