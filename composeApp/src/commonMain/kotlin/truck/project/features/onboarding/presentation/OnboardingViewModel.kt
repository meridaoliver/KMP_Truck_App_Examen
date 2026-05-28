package truck.project.features.onboarding.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json
import truck.project.core.data.remote.FirebaseConfig
import truck.project.core.utils.getSystemLanguage
import truck.project.features.onboarding.data.OnboardingStorage
import truck.project.features.onboarding.domain.OnboardingConfig
import truck.project.features.onboarding.domain.OnboardingSlideDisplay

class OnboardingViewModel(
    private val firebaseConfig: FirebaseConfig,
    private val onboardingStorage: OnboardingStorage
) : ViewModel() {

    private val _uiState = MutableStateFlow<OnboardingUiState>(OnboardingUiState.Loading)
    val uiState: StateFlow<OnboardingUiState> = _uiState

    init {
        fetchOnboardingConfig()
    }

    private fun fetchOnboardingConfig() {
        firebaseConfig.fetchAndActivate { success ->
            if (success) {
                val jsonConfig = firebaseConfig.getString("onboarding_config")
                if (jsonConfig.isNotEmpty()) {
                    try {
                        val config = Json { ignoreUnknownKeys = true }.decodeFromString<OnboardingConfig>(jsonConfig)
                        val language = getSystemLanguage()
                        val supportedLanguages = listOf("es", "en", "fr")
                        val currentLanguage = if (language in supportedLanguages) language else "es"
                        
                        val slides = config.slides.map { slide ->
                            OnboardingSlideDisplay(
                                id = slide.id,
                                title = slide.title[currentLanguage] ?: slide.title["es"] ?: "",
                                description = slide.description[currentLanguage] ?: slide.description["es"] ?: "",
                                imageUrl = slide.image_url[currentLanguage] ?: slide.image_url["es"] ?: ""
                            )
                        }
                        _uiState.value = OnboardingUiState.Success(slides)
                    } catch (e: Exception) {
                        _uiState.value = OnboardingUiState.Error("Error parsing config: ${e.message}")
                    }
                } else {
                    _uiState.value = OnboardingUiState.Error("Empty config")
                }
            } else {
                _uiState.value = OnboardingUiState.Error("Failed to fetch config")
            }
        }
    }

    fun completeOnboarding() {
        viewModelScope.launch {
            onboardingStorage.setOnboardingCompleted(true)
        }
    }
}

sealed class OnboardingUiState {
    object Loading : OnboardingUiState()
    data class Success(val slides: List<OnboardingSlideDisplay>) : OnboardingUiState()
    data class Error(val message: String) : OnboardingUiState()
}
