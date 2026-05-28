package truck.project.features.onboarding.presentation

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import kotlinx.coroutines.launch
import truck.project.designsystem.theme.DsTheme
import truck.project.features.onboarding.domain.OnboardingSlideDisplay

@Composable
fun OnboardingScreen(
    viewModel: OnboardingViewModel,
    onFinished: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()

    when (val state = uiState) {
        is OnboardingUiState.Loading -> {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        }
        is OnboardingUiState.Success -> {
            OnboardingContent(
                slides = state.slides,
                onSkip = onFinished,
                onComplete = {
                    viewModel.completeOnboarding()
                    onFinished()
                }
            )
        }
        is OnboardingUiState.Error -> {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(text = state.message, color = DsTheme.colors.error)
            }
        }
    }
}

@Composable
fun OnboardingContent(
    slides: List<OnboardingSlideDisplay>,
    onSkip: () -> Unit,
    onComplete: () -> Unit
) {
    val pagerState = rememberPagerState(pageCount = { slides.size })
    val scope = rememberCoroutineScope()

    Scaffold(
        topBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .windowInsetsPadding(WindowInsets.statusBars)
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                contentAlignment = Alignment.TopEnd
            ) {
                TextButton(onClick = onSkip) {
                    Text(
                        text = "Omitir",
                        style = DsTheme.typography.body,
                        color = DsTheme.colors.primary
                    )
                }
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            HorizontalPager(
                state = pagerState,
                modifier = Modifier.weight(1f).fillMaxWidth()
            ) { index ->
                val slide = slides[index]
                OnboardingSlideItem(slide)
            }

            Row(
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Botón Anterior
                if (pagerState.currentPage > 0) {
                    TextButton(onClick = {
                        scope.launch { pagerState.animateScrollToPage(pagerState.currentPage - 1) }
                    }) {
                        Text("Anterior", color = DsTheme.colors.primary)
                    }
                } else {
                    Spacer(modifier = Modifier.width(80.dp))
                }

                // Botón Siguiente / Iniciar
                if (pagerState.currentPage == slides.size - 1) {
                    Button(
                        onClick = onComplete,
                        colors = ButtonDefaults.buttonColors(containerColor = DsTheme.colors.primary)
                    ) {
                        Text("Iniciar", color = DsTheme.colors.background)
                    }
                } else {
                    Button(
                        onClick = {
                            scope.launch { pagerState.animateScrollToPage(pagerState.currentPage + 1) }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = DsTheme.colors.primary)
                    ) {
                        Text("Siguiente", color = DsTheme.colors.background)
                    }
                }
            }
        }
    }
}

@Composable
fun OnboardingSlideItem(slide: OnboardingSlideDisplay) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        AsyncImage(
            model = slide.imageUrl,
            contentDescription = null,
            modifier = Modifier.size(200.dp),
            contentScale = ContentScale.Fit
        )
        Spacer(modifier = Modifier.height(32.dp))
        Text(
            text = slide.title,
            style = DsTheme.typography.heading,
            textAlign = TextAlign.Center,
            color = DsTheme.colors.primary
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = slide.description,
            style = DsTheme.typography.body,
            textAlign = TextAlign.Center,
            color = DsTheme.colors.textSecondary
        )
    }
}
