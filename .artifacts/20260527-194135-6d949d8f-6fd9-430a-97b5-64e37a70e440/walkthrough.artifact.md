# Walkthrough - Dinamyc Onboarding Implementation

He finalizado la implementación del Onboarding Dinámico siguiendo todas las reglas de negocio solicitadas. A continuación, detallo los cambios y cómo verificarlos.

## Resumen de Cambios

### 1. Configuración de Firebase y JSON
He configurado `AndroidFirebaseConfig` para que tenga un JSON por defecto con 3 slides. Cada slide soporta `es`, `en` y `fr`.
- **Archivo**: [AndroidFirebaseConfig.kt](file:///C:/MOVILES/KMP_Truck_App/composeApp/src/androidMain/kotlin/truck/project/AndroidFirebaseConfig.kt)

### 2. Detección de Idioma
El `OnboardingViewModel` ahora detecta el idioma del sistema y selecciona el texto/imagen correspondiente. Si el idioma no es `en` o `fr`, usa `es` por defecto.
- **Archivo**: [OnboardingViewModel.kt](file:///C:/MOVILES/KMP_Truck_App/composeApp/src/commonMain/kotlin/truck/project/features/onboarding/presentation/OnboardingViewModel.kt)

### 3. Lógica de Navegación y Persistencia
- **Omitir (Skip)**: Redirige al Home (Selection) sin guardar nada. Si cierras y abres, vuelve a salir.
- **Iniciar (Start)**: Solo en el último slide. Guarda el flag en `DataStore` para que no vuelva a salir.
- **Botón Anterior**: Oculto en el primer slide.
- **Archivo**: [OnboardingScreen.kt](file:///C:/MOVILES/KMP_Truck_App/composeApp/src/commonMain/kotlin/truck/project/features/onboarding/presentation/OnboardingScreen.kt)

### 4. Enrutamiento Inicial
Se modificó el `App.kt` para que el `NavGraph` reciba el estado real de la persistencia y decida la pantalla de inicio.
- **Archivo**: [App.kt](file:///C:/MOVILES/KMP_Truck_App/composeApp/src/commonMain/kotlin/truck/project/App.kt)

---

## Verificación Sugerida

### Prueba de Persistencia
1. Abre la app por primera vez -> Debería salir el Onboarding.
2. Dale a "Omitir" -> Vas al Home. Cierra la app y ábrela -> Debería salir el Onboarding otra vez.
3. Llega al final y dale a "Iniciar" -> Vas al Home. Cierra la app y ábrela -> Debería ir directo al Home.

### Prueba de Idioma
1. Cambia el idioma de tu emulador a Inglés o Francés.
2. Abre la app -> Los textos e imágenes deberían estar en el idioma seleccionado.

### Prueba de Botones
1. En el slide 1: El botón "Anterior" no debe existir.
2. En los slides intermedios: Botones "Anterior" y "Siguiente" visibles.
3. En el último slide: Botón "Iniciar" reemplaza a "Siguiente".
