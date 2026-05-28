package truck.project

import com.google.firebase.remoteconfig.FirebaseRemoteConfig
import com.google.firebase.remoteconfig.FirebaseRemoteConfigSettings
import truck.project.core.data.remote.FirebaseConfig

class AndroidFirebaseConfig : FirebaseConfig {
    private val remoteConfig: FirebaseRemoteConfig = FirebaseRemoteConfig.getInstance()

    init {
        val configSettings = FirebaseRemoteConfigSettings.Builder()
            .setMinimumFetchIntervalInSeconds(0)
            .build()
        remoteConfig.setConfigSettingsAsync(configSettings)

        // Valores por defecto para el Onboarding Dinámico
        val defaultOnboardingJson = """
            {
              "slides": [
                {
                  "id": "1",
                  "title": { "es": "Bienvenido", "en": "Welcome", "fr": "Bienvenue" },
                  "description": { "es": "Gestiona tus rutas fácilmente", "en": "Manage your routes easily", "fr": "Gérez vos itinéraires facilement" },
                  "image_url": { "es": "https://img.icons8.com/color/200/truck.png", "en": "https://img.icons8.com/color/200/truck.png", "fr": "https://img.icons8.com/color/200/truck.png" }
                },
                {
                  "id": "2",
                  "title": { "es": "Seguimiento Real", "en": "Real-time Tracking", "fr": "Suivi en temps réel" },
                  "description": { "es": "Monitorea tus camiones en el mapa", "en": "Monitor your trucks on the map", "fr": "Surveillez vos camions sur la carte" },
                  "image_url": { "es": "https://img.icons8.com/color/200/map-marker.png", "en": "https://img.icons8.com/color/200/map-marker.png", "fr": "https://img.icons8.com/color/200/map-marker.png" }
                },
                {
                  "id": "3",
                  "title": { "es": "Todo Listo", "en": "All Set", "fr": "Tout est prêt" },
                  "description": { "es": "Comienza a optimizar tu logística", "en": "Start optimizing your logistics", "fr": "Commencez à optimiser votre logistique" },
                  "image_url": { "es": "https://img.icons8.com/color/200/checked-checkbox.png", "en": "https://img.icons8.com/color/200/checked-checkbox.png", "fr": "https://img.icons8.com/color/200/checked-checkbox.png" }
                }
              ]
            }
        """.trimIndent()

        remoteConfig.setDefaultsAsync(mapOf(
            "onboarding_config" to defaultOnboardingJson,
            "is_maintenance" to "false"
        ))
    }

    override fun getString(key: String): String {
        return remoteConfig.getString(key)
    }

    override fun fetchAndActivate(onComplete: (Boolean) -> Unit) {
        remoteConfig.fetchAndActivate()
            .addOnCompleteListener { task ->
                onComplete(task.isSuccessful)
            }
    }
}
