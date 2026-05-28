package truck.project

import org.koin.dsl.module
import truck.project.core.data.remote.FirebaseConfig
import truck.project.features.onboarding.data.createDataStore

actual val platformModule = module {
    single { getDatabaseBuilder() }
    single<FirebaseConfig> { IosFirebaseConfig() }
    single { createDataStore() }
}
