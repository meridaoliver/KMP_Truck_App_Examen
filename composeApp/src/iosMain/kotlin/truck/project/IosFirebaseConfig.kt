package truck.project

import truck.project.core.data.remote.FirebaseConfig

class IosFirebaseConfig : FirebaseConfig {
    override fun getString(key: String): String {
        return ""
    }

    override fun fetchAndActivate(onComplete: (Boolean) -> Unit) {
        onComplete(false)
    }
}
