package com.v2ray.ang.ui

import android.content.Intent
import android.os.Bundle
import androidx.compose.runtime.Composable
import com.v2ray.ang.ui.mobile.base.BaseComponentActivity
import com.v2ray.ang.ui.mobile.main.MainActivity

class UrlSchemeActivity : BaseComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // CheraghV2: external config imports (v2rayng:// deep links) are disabled.
        // Servers come only from the managed backend subscription, so the intent
        // payload is ignored and the user is simply routed to the main screen.
        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }

    @Composable
    override fun ScreenContent() {
    }
}
