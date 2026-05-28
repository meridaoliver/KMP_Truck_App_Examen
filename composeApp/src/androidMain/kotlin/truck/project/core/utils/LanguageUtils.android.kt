package truck.project.core.utils

import java.util.Locale

actual fun getSystemLanguage(): String {
    return Locale.getDefault().language
}
