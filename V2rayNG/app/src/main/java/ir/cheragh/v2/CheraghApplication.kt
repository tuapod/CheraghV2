package ir.cheragh.v2

import android.app.Application
import android.content.Context
import androidx.work.Configuration
import androidx.work.WorkManager
import ir.cheragh.v2.AppConfig.ANG_PACKAGE
import ir.cheragh.v2.handler.AppLocaleManager
import ir.cheragh.v2.handler.MmkvManager
import ir.cheragh.v2.handler.SettingsManager
import ir.cheragh.v2.ui.mobile.compose.ThemeManager

class CheraghApplication : Application() {
    companion object {
        lateinit var application: CheraghApplication
    }

    /**
     * Attaches the base context to the application.
     * @param base The base context.
     */
    override fun attachBaseContext(base: Context?) {
        // AppCompat reads the system locale from this context on Android 12 and earlier.
        super.attachBaseContext(base)
        application = this
    }

    private val workManagerConfiguration: Configuration = Configuration.Builder()
        .setDefaultProcessName("${ANG_PACKAGE}:bg")
        .build()

    /**
     * Initializes the application.
     */
    override fun onCreate() {
        super.onCreate()

        MmkvManager.initialize(this)

        AppLocaleManager.initialize(this)

        // Initialize WorkManager with the custom configuration
        WorkManager.initialize(this, workManagerConfiguration)

        // Ensure critical preference defaults are present in MMKV early
        SettingsManager.initApp(this)

        // Initialize theme state from MMKV
        ThemeManager.refresh()
    }
}
