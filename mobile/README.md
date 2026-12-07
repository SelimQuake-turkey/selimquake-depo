# SELİM QUAKE MOBILE

Android companion app for SELİM QUAKE.

- Starts in landscape orientation.
- Reuses the current SELİM QUAKE map interface in an Android WebView.
- Android WorkManager checks the USGS past-hour feed periodically (minimum interval: 15 minutes) and sends notifications for newly recorded events.
- Supports Android 6.0 (API 23) and newer in principle; device testing is still required.
- Internet access is required for map tiles and earthquake data.
- Location and notification permissions are requested by Android.

**Important:** Earthquakes cannot be reliably predicted. Notifications report earthquakes after they are published by USGS; they are not an early-warning or life-safety system. Always follow official local authorities.

APK builds are produced by the GitHub Actions workflow.

- Mobil görünüm dikey (portrait) olarak ayarlandı; kontrol düğmeleri küçültülerek ekranın alt bölümüne taşındı.
