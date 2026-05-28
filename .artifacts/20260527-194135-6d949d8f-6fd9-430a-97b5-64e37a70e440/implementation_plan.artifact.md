# Dynamic Onboarding Implementation Plan

Finalize the implementation of a dynamic onboarding feature that reads configuration from Firebase Remote Config, supports multi-language detection, and follows specific business rules for persistence and navigation.

## User Review Required

> [!IMPORTANT]
> - **Firebase Setup**: The implementation assumes a Firebase project is configured for Android. I will add default values in the code so the onboarding works even if Remote Config is not yet set up in the Firebase Console.
> - **iOS Support**: Although the course might focus on Android, I will add a stub for iOS to prevent crashes and ensure the app is truly "Multiplatform".

## Proposed Changes

### Core & Navigation
Integrate the onboarding state into the main application flow.

#### [App.kt](file:///C:/MOVILES/KMP_Truck_App/composeApp/src/commonMain/kotlin/truck/project/App.kt)
- Inject `OnboardingStorage`.
- Collect `isOnboardingCompleted` state.
- Pass the state to `NavGraph`.

#### [NavGraph.kt](file:///C:/MOVILES/KMP_Truck_App/composeApp/src/commonMain/kotlin/truck/project/navigation/NavGraph.kt)
- Ensure the `startDestination` logic correctly handles `isOnboardingCompleted`. (Already mostly implemented, just verifying).

---

### Remote Config & Data
Ensure the configuration is robust and has default values.

#### [AndroidFirebaseConfig.kt](file:///C:/MOVILES/KMP_Truck_App/composeApp/src/androidMain/kotlin/truck/project/AndroidFirebaseConfig.kt)
- Add default values for `onboarding_config` JSON to the `init` block.

#### [NEW] [IosFirebaseConfig.kt](file:///C:/MOVILES/KMP_Truck_App/composeApp/src/iosMain/kotlin/truck/project/IosFirebaseConfig.kt)
- Provide a stub implementation for iOS to avoid `Koin` injection errors.

#### [KoinModule.ios.kt](file:///C:/MOVILES/KMP_Truck_App/composeApp/src/iosMain/kotlin/truck/project/KoinModule.ios.kt)
- Bind `IosFirebaseConfig` to the `FirebaseConfig` interface.

---

### UI & UX
Ensure the onboarding screen matches all requirements.

#### [OnboardingScreen.kt](file:///C:/MOVILES/KMP_Truck_App/composeApp/src/commonMain/kotlin/truck/project/features/onboarding/presentation/OnboardingScreen.kt)
- Verify button visibility logic (Next/Previous/Start/Skip). (Already mostly implemented).

## Verification Plan

### Manual Verification
- **First Launch**: Verify that the Onboarding screen appears.
- **Language Detection**: Change device language to 'en' or 'fr' and verify that texts/images change.
- **Skip Logic**: Press "Omitir", restart the app, and verify that Onboarding appears again.
- **Completion Logic**: Reach the last slide, press "Iniciar", restart the app, and verify that it goes directly to the "Selection" (Home) screen.
- **Previous Button**: Verify it is hidden on the first slide.
- **Next/Start Button**: Verify "Siguiente" shows on slides 1 & 2, and "Iniciar" shows only on the last slide.
