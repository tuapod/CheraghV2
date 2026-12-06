package ir.cheragh.v2.handler

import android.content.Context
import ir.cheragh.v2.AppConfig
import ir.cheragh.v2.dto.entities.SubscriptionItem
import ir.cheragh.v2.util.LogUtil

/**
 * CheraghV2 backend integration.
 *
 * CheraghV2 is a fully backend-managed client: the user cannot add configurations
 * manually. All servers live in a single managed subscription group whose content
 * is fetched from the URL below and refreshed automatically (on launch and every
 * 6 hours). If the backend is unreachable, bundled fallback servers shipped in
 * the APK assets are used, so the app always works out of the box.
 *
 * To point the app at your own backend (for example a Cloudflare Worker):
 * either change [CHERAGH_SUB_URL] and rebuild, or set the BACKEND_URL
 * repository variable in GitHub and let the CI workflow inject it at build time.
 */
object CheraghManager {

    /** Subscription URL served by the CheraghV2 backend. Change and rebuild. */
    const val CHERAGH_SUB_URL = "https://cheraghv2-backend.YOUR-NAME.workers.dev/cheragh/subscription"

    /** Fixed subscription id of the managed backend group (never user-visible editing). */
    const val CHERAGH_SUB_ID = "cheraghv2_managed_subscription"

    /** Display name of the managed group (kept internal; no group tabs are shown). */
    const val CHERAGH_SUB_REMARK = "CheraghV2"

    /** Bundled fallback subscription shipped inside the APK. */
    const val BUNDLED_SUB_ASSET = "cheragh_servers.txt"

    /** Auto-update interval for the managed subscription, in minutes (6 hours). */
    private const val UPDATE_INTERVAL_MINUTES = 360L

    /**
     * Makes sure the managed backend subscription exists and its periodic update
     * task is scheduled. Safe to call on every startup.
     *
     * @return true when the subscription was created now (first run).
     */
    fun ensureSubscription(context: Context): Boolean {
        return try {
            val exists = MmkvManager.decodeSubscription(CHERAGH_SUB_ID) != null
            if (!exists) {
                val subItem = SubscriptionItem(
                    remarks = CHERAGH_SUB_REMARK,
                    url = CHERAGH_SUB_URL,
                    enabled = true,
                    autoUpdate = true,
                    updateInterval = UPDATE_INTERVAL_MINUTES
                )
                MmkvManager.encodeSubscription(CHERAGH_SUB_ID, subItem)
                LogUtil.i(AppConfig.TAG, "CheraghManager: managed subscription created")
            }
            SubscriptionUpdater.syncOne(context, CHERAGH_SUB_ID)
            !exists
        } catch (e: Exception) {
            LogUtil.e(AppConfig.TAG, "CheraghManager: failed to ensure managed subscription", e)
            false
        }
    }

    /**
     * Imports the bundled fallback servers into the managed group so the app has
     * working servers before (or without) any successful backend fetch.
     * A later successful subscription update replaces them with the fresh list.
     */
    fun seedBundledServers(context: Context) {
        try {
            if (MmkvManager.decodeServerList(CHERAGH_SUB_ID).isNotEmpty()) return
            val text = context.assets.open(BUNDLED_SUB_ASSET).bufferedReader().use { it.readText() }
            CheraghConfigManager.importBatchConfig(text, CHERAGH_SUB_ID, false)
            LogUtil.i(AppConfig.TAG, "CheraghManager: bundled fallback servers imported")
        } catch (e: Exception) {
            LogUtil.e(AppConfig.TAG, "CheraghManager: failed to import bundled servers", e)
        }
    }

    /**
     * True when the managed group has never been fetched or is currently empty,
     * so an immediate refresh is required on launch.
     */
    fun needsImmediateUpdate(): Boolean {
        return try {
            val sub = MmkvManager.decodeSubscription(CHERAGH_SUB_ID) ?: return true
            if (sub.lastUpdated <= 0L) return true
            MmkvManager.decodeServerList(CHERAGH_SUB_ID).isEmpty()
        } catch (e: Exception) {
            LogUtil.e(AppConfig.TAG, "CheraghManager: failed to check managed group state", e)
            false
        }
    }
}
