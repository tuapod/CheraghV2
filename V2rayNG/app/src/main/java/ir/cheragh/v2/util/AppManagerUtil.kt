package ir.cheragh.v2.util

import android.content.Context
import android.content.Intent
import android.content.pm.ApplicationInfo
import android.content.pm.PackageManager
import ir.cheragh.v2.dto.AppInfo
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

object AppManagerUtil {
    /**
     * Load the list of launchable (user-facing) applications.
     *
     * Uses a launcher-intent query (declared via <queries> in the manifest) instead
     * of getInstalledPackages, so the sensitive QUERY_ALL_PACKAGES permission is not
     * needed. Every app with a launcher icon is exactly the set users can pick for
     * the per-app proxy list.
     *
     * @param context The context to use.
     * @return A list of AppInfo objects representing the launchable applications.
     */
    suspend fun loadNetworkAppList(context: Context): ArrayList<AppInfo> =
        withContext(Dispatchers.IO) {
            val packageManager = context.packageManager
            val launcherIntent = Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_LAUNCHER)
            val resolveInfos = packageManager.queryIntentActivities(launcherIntent, 0)
            val apps = ArrayList<AppInfo>()
            val seenPackages = HashSet<String>()

            for (ri in resolveInfos) {
                val applicationInfo = ri.activityInfo?.applicationInfo ?: continue
                val packageName = applicationInfo.packageName
                if (!seenPackages.add(packageName)) continue

                val appName = applicationInfo.loadLabel(packageManager).toString()
                val isSystemApp = applicationInfo.flags and ApplicationInfo.FLAG_SYSTEM > 0

                val appInfo = AppInfo(appName, packageName, isSystemApp, 0)
                apps.add(appInfo)
            }

            return@withContext apps
        }

    fun getLastUpdateTime(context: Context): Long =
        context.packageManager.getPackageInfo(context.packageName, 0).lastUpdateTime

}
