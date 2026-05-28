package truck.project

import android.content.Context
import org.koin.dsl.module
import truck.project.core.data.remote.RemoteDatabase
import truck.project.core.storage.AndroidImageStorage
import truck.project.core.storage.ImageStorage
import truck.project.features.onboarding.data.createDataStore

actual val platformModule = module {
    single { getDatabaseBuilder(get()) }
    single<RemoteDatabase> { AndroidRemoteDatabase() }
    single<ImageStorage> { AndroidImageStorage(get()) }
    single { createDataStore(get<Context>()) }
}
