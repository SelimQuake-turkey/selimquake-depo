package tr.selimquake.mobile

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import androidx.work.Worker
import androidx.work.WorkerParameters
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

class QuakeWorker(context: Context, params: WorkerParameters) : Worker(context, params) {
    override fun doWork(): Result {
        return try {
            val connection = (URL(FEED_URL).openConnection() as HttpURLConnection).apply {
                connectTimeout = 15000
                readTimeout = 15000
                requestMethod = "GET"
                setRequestProperty("User-Agent", "SelimQuakeMobile/1.0")
            }
            val body = connection.inputStream.bufferedReader().use { it.readText() }
            connection.disconnect()
            val features = JSONObject(body).optJSONArray("features") ?: return Result.retry()
            val prefs = applicationContext.getSharedPreferences("quake_notifications", Context.MODE_PRIVATE)
            val previousIds = prefs.getStringSet("seen_ids", emptySet())?.toMutableSet() ?: mutableSetOf()
            val currentIds = mutableSetOf<String>()
            val fresh = mutableListOf<JSONObject>()
            for (i in 0 until features.length()) {
                val item = features.optJSONObject(i) ?: continue
                val id = item.optString("id")
                if (id.isBlank()) continue
                currentIds.add(id)
                if (id !in previousIds) fresh.add(item)
            }
            if (!prefs.getBoolean("initialized", false)) {
                prefs.edit().putStringSet("seen_ids", currentIds).putBoolean("initialized", true).apply()
                return Result.success()
            }
            prefs.edit().putStringSet("seen_ids", currentIds).apply()
            if (ContextCompat.checkSelfPermission(applicationContext, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
                return Result.success()
            }
            fresh.take(5).forEach { item ->
                val properties = item.optJSONObject("properties") ?: JSONObject()
                val magnitude = properties.optDouble("mag", 0.0)
                val place = properties.optString("place", "Konum belirtilmedi")
                val title = "Yeni deprem: M ${"%.1f".format(java.util.Locale.US, magnitude)}"
                val notification = NotificationCompat.Builder(applicationContext, CHANNEL_ID)
                    .setSmallIcon(android.R.drawable.ic_dialog_alert)
                    .setContentTitle(title)
                    .setContentText(place)
                    .setStyle(NotificationCompat.BigTextStyle().bigText("$place\nUSGS tarafından yeni kaydedildi."))
                    .setPriority(NotificationCompat.PRIORITY_HIGH)
                    .setAutoCancel(true)
                    .build()
                NotificationManagerCompat.from(applicationContext).notify(item.optString("id").hashCode(), notification)
            }
            Result.success()
        } catch (_: Exception) {
            Result.retry()
        }
    }

    companion object {
        const val CHANNEL_ID = "selim_quake_earthquakes"
        private const val FEED_URL = "https://earthquake.usgs.gov/earthquakes/feed/v1.0/summary/all_hour.geojson"
    }
}
