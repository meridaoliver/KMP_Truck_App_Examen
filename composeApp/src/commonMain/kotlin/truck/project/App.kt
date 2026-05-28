package truck.project

import androidx.compose.runtime.*
import androidx.navigation.compose.rememberNavController
import org.koin.compose.koinInject
import truck.project.core.data.remote.FirebaseConfig
import truck.project.designsystem.theme.DsTheme
import truck.project.features.onboarding.data.OnboardingStorage
import truck.project.navigation.NavGraph

@Composable
fun App() {
    val navController = rememberNavController()
    val firebaseConfig = koinInject<FirebaseConfig>()
    val onboardingStorage = koinInject<OnboardingStorage>()
    
    var isMaintenanceMode by remember { mutableStateOf(false) }
    val isOnboardingCompleted by onboardingStorage.isOnboardingCompleted.collectAsState(initial = true)

    LaunchedEffect(Unit) {
        firebaseConfig.fetchAndActivate { success ->
            if (success) {
                isMaintenanceMode = firebaseConfig.getString("is_maintenance") == "true"
            }
        }
    }

    DsTheme {
        NavGraph(
            navController = navController,
            isMaintenanceMode = isMaintenanceMode,
            isOnboardingCompleted = isOnboardingCompleted,
            onSkipMaintenance = { isMaintenanceMode = false }
        )
    }
}
