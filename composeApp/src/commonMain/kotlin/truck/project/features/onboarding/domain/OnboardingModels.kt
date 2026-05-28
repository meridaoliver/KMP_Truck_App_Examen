package truck.project.features.onboarding.domain

import kotlinx.serialization.Serializable

@Serializable
data class OnboardingConfig(
    val slides: List<OnboardingSlide>
)

@Serializable
data class OnboardingSlide(
    val id: String,
    val title: Map<String, String>,
    val description: Map<String, String>,
    val image_url: Map<String, String>
)

data class OnboardingSlideDisplay(
    val id: String,
    val title: String,
    val description: String,
    val imageUrl: String
)
