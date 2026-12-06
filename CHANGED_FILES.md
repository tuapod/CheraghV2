# جدول کامل فایل‌های تغییر یافته — سخت‌سازی آنتی‌ویروس CheraghV2

> خلاصه: تغییر فضای‌نام `com.v2ray.ang` → `ir.cheragh.v2`، حذف کامل حالت روت، حذف دسترسی `QUERY_ALL_PACKAGES`، بستن ترافیک HTTP و گواهی کاربر، و پاک‌سازی ردپای نام v2rayNG.

## ۱) فایل‌های حذف‌شده (18)

| # | مسیر فایل (قبلی) | دلیل |
|---|---|---|
| 1 | `V2rayNG/app/src/main/java/com/v2ray/ang/root/RootLanSharing.kt` | کد اجرای روت (su/iptables) — حذف حالت روت |
| 2 | `V2rayNG/app/src/main/java/com/v2ray/ang/root/RootManager.kt` | کد اجرای روت (su/iptables) — حذف حالت روت |
| 3 | `V2rayNG/app/src/main/java/com/v2ray/ang/root/RootProcessRunner.kt` | کد اجرای روت (su/iptables) — حذف حالت روت |
| 4 | `V2rayNG/app/src/main/java/com/v2ray/ang/root/RootProxyManager.kt` | کد اجرای روت (su/iptables) — حذف حالت روت |
| 5 | `V2rayNG/app/src/main/java/com/v2ray/ang/root/RootShell.kt` | کد اجرای روت (su/iptables) — حذف حالت روت |
| 6 | `V2rayNG/app/src/main/java/com/v2ray/ang/service/CoreRootService.kt` | سرویس حالت روت — حذف از مانیفست و کد |
| 7 | `V2rayNG/app/src/test/java/com/v2ray/ang/root/RootProxyManagerTest.kt` | تست مخصوص حالت روت — همراه آن حذف شد |
| 8 | `V2rayNG/app/src/test/java/com/v2ray/ang/root/RootProcessRunnerTest.kt` | تست مخصوص حالت روت — همراه آن حذف شد |
| 9 | `V2rayNG/app/src/test/java/com/v2ray/ang/service/CoreRootServiceTest.kt` | تست مخصوص حالت روت — همراه آن حذف شد |
| 10 | `V2rayNG/app/src/test/java/com/v2ray/ang/core/CoreConfigManagerRootDnsTest.kt` | تست configureRootModeDns (حالت روت) — همراه آن حذف شد |
| 11 | `V2rayNG/app/libs/arm64-v8a/libhevsockstun.so` | باینری مخصوص حالت روت (ROOT_TUN2SOCKS_BIN) |
| 12 | `V2rayNG/app/libs/armeabi-v7a/libhevsockstun.so` | باینری مخصوص حالت روت (ROOT_TUN2SOCKS_BIN) |
| 13 | `V2rayNG/app/libs/x86/libhevsockstun.so` | باینری مخصوص حالت روت (ROOT_TUN2SOCKS_BIN) |
| 14 | `V2rayNG/app/libs/x86_64/libhevsockstun.so` | باینری مخصوص حالت روت (ROOT_TUN2SOCKS_BIN) |
| 15 | `V2rayNG/app/libs/arm64-v8a/hev-socks5-tunnel-bin` | فایل بدون پسوند .so — هرگز در APK پک نمی‌شد (حذف از مخزن) |
| 16 | `V2rayNG/app/libs/armeabi-v7a/hev-socks5-tunnel-bin` | فایل بدون پسوند .so — هرگز در APK پک نمی‌شد (حذف از مخزن) |
| 17 | `V2rayNG/app/libs/x86/hev-socks5-tunnel-bin` | فایل بدون پسوند .so — هرگز در APK پک نمی‌شد (حذف از مخزن) |
| 18 | `V2rayNG/app/libs/x86_64/hev-socks5-tunnel-bin` | فایل بدون پسوند .so — هرگز در APK پک نمی‌شد (حذف از مخزن) |

## ۲) تغییر نام فایل (۲)

| # | نام قبلی | نام فعلی |
|---|---|---|
| 1 | `V2rayNG/app/src/main/java/com/v2ray/ang/AngApplication.kt` | `V2rayNG/app/src/main/java/ir/cheragh/v2/CheraghApplication.kt` |
| 2 | `V2rayNG/app/src/main/java/com/v2ray/ang/handler/AngConfigManager.kt` | `V2rayNG/app/src/main/java/ir/cheragh/v2/handler/CheraghConfigManager.kt` |

## ۳) ویرایش‌های هدفمند (20)

| # | مسیر فعلی فایل | نوع | شرح تغییر |
|---|---|---|---|
| 1 | `V2rayNG/app/src/main/AndroidManifest.xml` | بازنویسی پکیج + ویرایش دستی | حذف سرویس روت، حذف QUERY_ALL_PACKAGES و افزودن <queries>، allowBackup=false، حذف usesCleartextTraffic، تغییر اسکیم به cheraghv2:// |
| 2 | `V2rayNG/app/src/main/res/xml/network_security_config.xml` | بازنویسی کامل | cleartextTrafficPermitted=false و حذف trust گواهی‌های کاربر (فقط CA سیستم) |
| 3 | `V2rayNG/app/build.gradle.kts` | بازنویسی پکیج + ویرایش دستی | namespace="ir.cheragh.v2" و افزودن ndkVersion = "30.0.16248370" |
| 4 | `.github/workflows/build.yml` | بازنویسی پکیج + ویرایش دستی | مسیر جدید CheraghManager.kt و حذف هک sed برای ndkVersion |
| 5 | `V2rayNG/app/src/main/java/ir/cheragh/v2/core/LauncherManager.kt` | بازنویسی پکیج + ویرایش دستی | حذف شاخهٔ انتخاب سرویس روت (CoreRootService/RootManager) |
| 6 | `V2rayNG/app/src/main/java/ir/cheragh/v2/service/CoreVpnService.kt` | بازنویسی پکیج + ویرایش دستی | حذف فراخوانی‌های RootLanSharing (start/stop) |
| 7 | `V2rayNG/app/src/main/java/ir/cheragh/v2/core/CoreConfigManager.kt` | بازنویسی پکیج + ویرایش دستی | حذف configureRootModeDns و شرط PREF_ROOT_LAN_SHARING |
| 8 | `V2rayNG/app/src/main/java/ir/cheragh/v2/handler/SettingsManager.kt` | بازنویسی پکیج + ویرایش دستی | حذف تابع isRootMode() |
| 9 | `V2rayNG/app/src/main/java/ir/cheragh/v2/vm/SettingsViewModel.kt` | بازنویسی پکیج + ویرایش دستی | حذف checkAndRequestRoot() و import روت |
| 10 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/mobile/SettingsActivity.kt` | بازنویسی پکیج + ویرایش دستی | حذف سطرهای «حالت روت» و «اشتراک LAN» از تنظیمات |
| 11 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/tv/settings/TvSettingsForm.kt` | بازنویسی پکیج + ویرایش دستی | حذف سطر «حالت روت» از تنظیمات TV |
| 12 | `V2rayNG/app/src/main/java/ir/cheragh/v2/AppConfig.kt` | بازنویسی پکیج + ویرایش دستی | حذف همه ثابت‌های ROOT_* و PREF_ROOT_*؛ لینک بروزرسانی/محرمانگی از 2dust/v2rayNG به cheraghv2/CheraghV2 |
| 13 | `V2rayNG/app/src/main/java/ir/cheragh/v2/util/AppManagerUtil.kt` | بازنویسی پکیج + بازنویسی کامل | لیست اپ‌ها با queryIntentActivities (MAIN/LAUNCHER) به‌جای getInstalledPackages |
| 14 | `V2rayNG/app/src/main/java/ir/cheragh/v2/util/HttpUtil.kt` | بازنویسی پکیج + ویرایش دستی | User-Agent از v2rayNG/… به CheraghV2/… |
| 15 | `V2rayNG/app/src/main/java/ir/cheragh/v2/vm/LogcatViewModel.kt` | بازنویسی پکیج + ویرایش دستی | نام فایل لاگ خروجی به CheraghV2_logcat_… |
| 16 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/tv/main/TvMainDrawer.kt` | بازنویسی پکیج + ویرایش دستی | تغییر نام V2rayNgFontFamily به CheraghFontFamily |
| 17 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/UrlSchemeActivity.kt` | بازنویسی پکیج + ویرایش دستی | به‌روزرسانی کامنت اسکیم به cheraghv2:// |
| 18 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/mobile/main/component/MainScreen.kt` | بازنویسی پکیج + ویرایش دستی | به‌روزرسانی کامنت |
| 19 | `V2rayNG/app/src/main/java/ir/cheragh/v2/service/AGENTS.md` | ویرایش دستی | هماهنگسازی مستندات سرویس با حذف کامل حالت روت |
| 20 | `V2rayNG/app/src/test/java/ir/cheragh/v2/ui/userasset/UserAssetViewModelTest.kt` | بازنویسی پکیج + ویرایش دستی | نام پوشهٔ موقت تست از v2rayng-asset- به cheraghv2-asset- |

## ۴) رشته‌های رابط کاربری — حذف نام v2rayNG از متن‌ها (14)

| # | مسیر فایل | شرح |
|---|---|---|
| 1 | `V2rayNG/app/src/main/res/values/strings.xml` | جایگزینی v2rayNG با CheraghV2 در متن‌ها (کانال اعلان، ویجت، پیام‌ها) |
| 2 | `V2rayNG/app/src/main/res/values-fa/strings.xml` | جایگزینی v2rayNG با CheraghV2 در متن‌ها (کانال اعلان، ویجت، پیام‌ها) |
| 3 | `V2rayNG/app/src/main/res/values-ar/strings.xml` | جایگزینی v2rayNG با CheraghV2 در متن‌ها (کانال اعلان، ویجت، پیام‌ها) |
| 4 | `V2rayNG/app/src/main/res/values-az/strings.xml` | جایگزینی v2rayNG با CheraghV2 در متن‌ها (کانال اعلان، ویجت، پیام‌ها) |
| 5 | `V2rayNG/app/src/main/res/values-bn/strings.xml` | جایگزینی v2rayNG با CheraghV2 در متن‌ها (کانال اعلان، ویجت، پیام‌ها) |
| 6 | `V2rayNG/app/src/main/res/values-bqi-rIR/strings.xml` | جایگزینی v2rayNG با CheraghV2 در متن‌ها (کانال اعلان، ویجت، پیام‌ها) |
| 7 | `V2rayNG/app/src/main/res/values-pt-rBR/strings.xml` | جایگزینی v2rayNG با CheraghV2 در متن‌ها (کانال اعلان، ویجت، پیام‌ها) |
| 8 | `V2rayNG/app/src/main/res/values-ru/strings.xml` | جایگزینی v2rayNG با CheraghV2 در متن‌ها (کانال اعلان، ویجت، پیام‌ها) |
| 9 | `V2rayNG/app/src/main/res/values-vi/strings.xml` | جایگزینی v2rayNG با CheraghV2 در متن‌ها (کانال اعلان، ویجت، پیام‌ها) |
| 10 | `V2rayNG/app/src/main/res/values-zh-rCN/strings.xml` | جایگزینی v2rayNG با CheraghV2 در متن‌ها (کانال اعلان، ویجت، پیام‌ها) |
| 11 | `V2rayNG/app/src/main/res/values-zh-rTW/strings.xml` | جایگزینی v2rayNG با CheraghV2 در متن‌ها (کانال اعلان، ویجت، پیام‌ها) |
| 12 | `V2rayNG/app/src/dev/res/values/strings.xml` | جایگزینی v2rayNG با CheraghV2 در متن‌ها (کانال اعلان، ویجت، پیام‌ها) |
| 13 | `V2rayNG/app/src/fdroid/res/values/strings.xml` | جایگزینی v2rayNG با CheraghV2 در متن‌ها (کانال اعلان، ویجت، پیام‌ها) |
| 14 | `V2rayNG/app/src/pre_release/res/values/strings.xml` | جایگزینی v2rayNG با CheraghV2 در متن‌ها (کانال اعلان، ویجت، پیام‌ها) |

## ۵) تغییر گروهی فضای‌نام `com.v2ray.ang` → `ir.cheragh.v2` (240 فایل)

جابجایی پوشه‌ها: `V2rayNG/app/src/main/java/com/v2ray/ang/` → `V2rayNG/app/src/main/java/ir/cheragh/v2/` و `V2rayNG/app/src/test/java/com/v2ray/ang/` → `V2rayNG/app/src/test/java/ir/cheragh/v2/`

مسیرها زیر **مسیر فعلی** روی دیسک هستند (فایل‌های جابجاشده). در همهٔ این فایل‌ها package/import/ارجاع‌ها به `ir.cheragh.v2` بازنویسی شده است؛ فایل‌هایی که علاوه بر این ویرایش دستی هم داشتند در بخش ۳ آمده‌اند.

| # | مسیر فعلی فایل |
|---|---|
| 1 | `V2rayNG/app/src/fdroid/res/xml/shortcuts.xml` |
| 2 | `V2rayNG/app/src/main/java/ir/cheragh/v2/contracts/IDialerService.kt` |
| 3 | `V2rayNG/app/src/main/java/ir/cheragh/v2/contracts/ServiceControl.kt` |
| 4 | `V2rayNG/app/src/main/java/ir/cheragh/v2/contracts/Tun2SocksControl.kt` |
| 5 | `V2rayNG/app/src/main/java/ir/cheragh/v2/core/CoreConfigContextBuilder.kt` |
| 6 | `V2rayNG/app/src/main/java/ir/cheragh/v2/core/CoreNativeManager.kt` |
| 7 | `V2rayNG/app/src/main/java/ir/cheragh/v2/core/CoreOutboundBuilder.kt` |
| 8 | `V2rayNG/app/src/main/java/ir/cheragh/v2/core/CoreServiceManager.kt` |
| 9 | `V2rayNG/app/src/main/java/ir/cheragh/v2/dto/AppInfo.kt` |
| 10 | `V2rayNG/app/src/main/java/ir/cheragh/v2/dto/CertSha256.kt` |
| 11 | `V2rayNG/app/src/main/java/ir/cheragh/v2/dto/CheckUpdateResult.kt` |
| 12 | `V2rayNG/app/src/main/java/ir/cheragh/v2/dto/ConfigResult.kt` |
| 13 | `V2rayNG/app/src/main/java/ir/cheragh/v2/dto/ConnectionTestResult.kt` |
| 14 | `V2rayNG/app/src/main/java/ir/cheragh/v2/dto/CoreConfigContext.kt` |
| 15 | `V2rayNG/app/src/main/java/ir/cheragh/v2/dto/GitHubRelease.kt` |
| 16 | `V2rayNG/app/src/main/java/ir/cheragh/v2/dto/GroupMapItem.kt` |
| 17 | `V2rayNG/app/src/main/java/ir/cheragh/v2/dto/IPAPIInfo.kt` |
| 18 | `V2rayNG/app/src/main/java/ir/cheragh/v2/dto/LocateTarget.kt` |
| 19 | `V2rayNG/app/src/main/java/ir/cheragh/v2/dto/OutboundTrafficStat.kt` |
| 20 | `V2rayNG/app/src/main/java/ir/cheragh/v2/dto/RealPingEvent.kt` |
| 21 | `V2rayNG/app/src/main/java/ir/cheragh/v2/dto/RealPingResult.kt` |
| 22 | `V2rayNG/app/src/main/java/ir/cheragh/v2/dto/SubscriptionUpdateMessage.kt` |
| 23 | `V2rayNG/app/src/main/java/ir/cheragh/v2/dto/SubscriptionUpdateResult.kt` |
| 24 | `V2rayNG/app/src/main/java/ir/cheragh/v2/dto/TestServiceMessage.kt` |
| 25 | `V2rayNG/app/src/main/java/ir/cheragh/v2/dto/TranslatorsCredit.kt` |
| 26 | `V2rayNG/app/src/main/java/ir/cheragh/v2/dto/UrlContentRequest.kt` |
| 27 | `V2rayNG/app/src/main/java/ir/cheragh/v2/dto/V2rayConfig.kt` |
| 28 | `V2rayNG/app/src/main/java/ir/cheragh/v2/dto/V2rayNShareItem.kt` |
| 29 | `V2rayNG/app/src/main/java/ir/cheragh/v2/dto/VmessQRCode.kt` |
| 30 | `V2rayNG/app/src/main/java/ir/cheragh/v2/dto/entities/AssetUrlCache.kt` |
| 31 | `V2rayNG/app/src/main/java/ir/cheragh/v2/dto/entities/AssetUrlItem.kt` |
| 32 | `V2rayNG/app/src/main/java/ir/cheragh/v2/dto/entities/ProfileEntry.kt` |
| 33 | `V2rayNG/app/src/main/java/ir/cheragh/v2/dto/entities/ProfileItem.kt` |
| 34 | `V2rayNG/app/src/main/java/ir/cheragh/v2/dto/entities/RulesetItem.kt` |
| 35 | `V2rayNG/app/src/main/java/ir/cheragh/v2/dto/entities/ServerAffiliationInfo.kt` |
| 36 | `V2rayNG/app/src/main/java/ir/cheragh/v2/dto/entities/ServersCache.kt` |
| 37 | `V2rayNG/app/src/main/java/ir/cheragh/v2/dto/entities/SubscriptionCache.kt` |
| 38 | `V2rayNG/app/src/main/java/ir/cheragh/v2/dto/entities/SubscriptionItem.kt` |
| 39 | `V2rayNG/app/src/main/java/ir/cheragh/v2/dto/entities/SubscriptionUsageInfo.kt` |
| 40 | `V2rayNG/app/src/main/java/ir/cheragh/v2/dto/entities/WebDavConfig.kt` |
| 41 | `V2rayNG/app/src/main/java/ir/cheragh/v2/enums/BalancerStrategyType.kt` |
| 42 | `V2rayNG/app/src/main/java/ir/cheragh/v2/enums/BrowserDialerMode.kt` |
| 43 | `V2rayNG/app/src/main/java/ir/cheragh/v2/enums/CoreResolvedType.kt` |
| 44 | `V2rayNG/app/src/main/java/ir/cheragh/v2/enums/EConfigType.kt` |
| 45 | `V2rayNG/app/src/main/java/ir/cheragh/v2/enums/Language.kt` |
| 46 | `V2rayNG/app/src/main/java/ir/cheragh/v2/enums/NetworkType.kt` |
| 47 | `V2rayNG/app/src/main/java/ir/cheragh/v2/enums/NotificationChannelType.kt` |
| 48 | `V2rayNG/app/src/main/java/ir/cheragh/v2/enums/PermissionType.kt` |
| 49 | `V2rayNG/app/src/main/java/ir/cheragh/v2/enums/RoutingType.kt` |
| 50 | `V2rayNG/app/src/main/java/ir/cheragh/v2/enums/VpnInterfaceAddressConfig.kt` |
| 51 | `V2rayNG/app/src/main/java/ir/cheragh/v2/extension/ListExt.kt` |
| 52 | `V2rayNG/app/src/main/java/ir/cheragh/v2/extension/StringExt.kt` |
| 53 | `V2rayNG/app/src/main/java/ir/cheragh/v2/extension/ToastExt.kt` |
| 54 | `V2rayNG/app/src/main/java/ir/cheragh/v2/extension/_Ext.kt` |
| 55 | `V2rayNG/app/src/main/java/ir/cheragh/v2/fmt/CustomFmt.kt` |
| 56 | `V2rayNG/app/src/main/java/ir/cheragh/v2/fmt/CustomOutboundFmt.kt` |
| 57 | `V2rayNG/app/src/main/java/ir/cheragh/v2/fmt/FmtBase.kt` |
| 58 | `V2rayNG/app/src/main/java/ir/cheragh/v2/fmt/Hysteria2Fmt.kt` |
| 59 | `V2rayNG/app/src/main/java/ir/cheragh/v2/fmt/MasqueFmt.kt` |
| 60 | `V2rayNG/app/src/main/java/ir/cheragh/v2/fmt/ShadowsocksFmt.kt` |
| 61 | `V2rayNG/app/src/main/java/ir/cheragh/v2/fmt/SocksFmt.kt` |
| 62 | `V2rayNG/app/src/main/java/ir/cheragh/v2/fmt/TrojanFmt.kt` |
| 63 | `V2rayNG/app/src/main/java/ir/cheragh/v2/fmt/V2rayNFmt.kt` |
| 64 | `V2rayNG/app/src/main/java/ir/cheragh/v2/fmt/VlessFmt.kt` |
| 65 | `V2rayNG/app/src/main/java/ir/cheragh/v2/fmt/VmessFmt.kt` |
| 66 | `V2rayNG/app/src/main/java/ir/cheragh/v2/fmt/WireguardFmt.kt` |
| 67 | `V2rayNG/app/src/main/java/ir/cheragh/v2/handler/AppLocaleManager.kt` |
| 68 | `V2rayNG/app/src/main/java/ir/cheragh/v2/handler/AppNotificationManager.kt` |
| 69 | `V2rayNG/app/src/main/java/ir/cheragh/v2/handler/CertificateFingerprintManager.kt` |
| 70 | `V2rayNG/app/src/main/java/ir/cheragh/v2/handler/CheraghManager.kt` |
| 71 | `V2rayNG/app/src/main/java/ir/cheragh/v2/handler/MmkvManager.kt` |
| 72 | `V2rayNG/app/src/main/java/ir/cheragh/v2/handler/NotificationManager.kt` |
| 73 | `V2rayNG/app/src/main/java/ir/cheragh/v2/handler/OrphanProfileCleaner.kt` |
| 74 | `V2rayNG/app/src/main/java/ir/cheragh/v2/handler/ProfileReplacement.kt` |
| 75 | `V2rayNG/app/src/main/java/ir/cheragh/v2/handler/SettingsChangeManager.kt` |
| 76 | `V2rayNG/app/src/main/java/ir/cheragh/v2/handler/SpeedtestManager.kt` |
| 77 | `V2rayNG/app/src/main/java/ir/cheragh/v2/handler/SubscriptionInfoParser.kt` |
| 78 | `V2rayNG/app/src/main/java/ir/cheragh/v2/handler/SubscriptionUpdater.kt` |
| 79 | `V2rayNG/app/src/main/java/ir/cheragh/v2/handler/UpdateCheckerManager.kt` |
| 80 | `V2rayNG/app/src/main/java/ir/cheragh/v2/handler/WebDavManager.kt` |
| 81 | `V2rayNG/app/src/main/java/ir/cheragh/v2/helper/FileChooserHelper.kt` |
| 82 | `V2rayNG/app/src/main/java/ir/cheragh/v2/helper/MessageHelper.kt` |
| 83 | `V2rayNG/app/src/main/java/ir/cheragh/v2/helper/NotificationHelper.kt` |
| 84 | `V2rayNG/app/src/main/java/ir/cheragh/v2/helper/PermissionHelper.kt` |
| 85 | `V2rayNG/app/src/main/java/ir/cheragh/v2/helper/QRCodeScannerHelper.kt` |
| 86 | `V2rayNG/app/src/main/java/ir/cheragh/v2/receiver/BootReceiver.kt` |
| 87 | `V2rayNG/app/src/main/java/ir/cheragh/v2/receiver/TaskerReceiver.kt` |
| 88 | `V2rayNG/app/src/main/java/ir/cheragh/v2/receiver/WidgetProvider.kt` |
| 89 | `V2rayNG/app/src/main/java/ir/cheragh/v2/service/CoreProxyOnlyService.kt` |
| 90 | `V2rayNG/app/src/main/java/ir/cheragh/v2/service/CoreTestService.kt` |
| 91 | `V2rayNG/app/src/main/java/ir/cheragh/v2/service/DialerNativeService.kt` |
| 92 | `V2rayNG/app/src/main/java/ir/cheragh/v2/service/DialerWebviewService.kt` |
| 93 | `V2rayNG/app/src/main/java/ir/cheragh/v2/service/NetworkMonitor.kt` |
| 94 | `V2rayNG/app/src/main/java/ir/cheragh/v2/service/ProcessService.kt` |
| 95 | `V2rayNG/app/src/main/java/ir/cheragh/v2/service/QSTileService.kt` |
| 96 | `V2rayNG/app/src/main/java/ir/cheragh/v2/service/RealPingWorkerService.kt` |
| 97 | `V2rayNG/app/src/main/java/ir/cheragh/v2/service/SubscriptionUpdateService.kt` |
| 98 | `V2rayNG/app/src/main/java/ir/cheragh/v2/service/TProxyService.kt` |
| 99 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/TranslatorsActivity.kt` |
| 100 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/mobile/AboutActivity.kt` |
| 101 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/mobile/AppPickerActivity.kt` |
| 102 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/mobile/AppSelection.kt` |
| 103 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/mobile/BackupActivity.kt` |
| 104 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/mobile/CheckUpdateActivity.kt` |
| 105 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/mobile/LogcatActivity.kt` |
| 106 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/mobile/PerAppProxyActivity.kt` |
| 107 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/mobile/RoutingEditActivity.kt` |
| 108 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/mobile/RoutingSettingActivity.kt` |
| 109 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/mobile/ScannerActivity.kt` |
| 110 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/mobile/SubEditActivity.kt` |
| 111 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/mobile/SubSettingActivity.kt` |
| 112 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/mobile/UserAssetActivity.kt` |
| 113 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/mobile/UserAssetUrlActivity.kt` |
| 114 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/mobile/base/BaseComponentActivity.kt` |
| 115 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/mobile/base/HelperBaseComponentActivity.kt` |
| 116 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/mobile/compose/AppNotification.kt` |
| 117 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/mobile/compose/Components.kt` |
| 118 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/mobile/compose/Dialog.kt` |
| 119 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/mobile/compose/EditorFocus.kt` |
| 120 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/mobile/compose/FormFields.kt` |
| 121 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/mobile/compose/Menu.kt` |
| 122 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/mobile/compose/Scrollbar.kt` |
| 123 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/mobile/compose/ServerSelectListDialog.kt` |
| 124 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/mobile/compose/SettingsItem.kt` |
| 125 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/mobile/compose/SubscriptionUpdateDialog.kt` |
| 126 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/mobile/compose/Theme.kt` |
| 127 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/mobile/main/MainActivity.kt` |
| 128 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/mobile/main/MainContract.kt` |
| 129 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/mobile/main/component/MainBottomBar.kt` |
| 130 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/mobile/main/component/MainDialogs.kt` |
| 131 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/mobile/main/component/MainDrawer.kt` |
| 132 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/mobile/main/component/MainGroupTab.kt` |
| 133 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/mobile/main/component/MainImportMenu.kt` |
| 134 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/mobile/main/component/MainServerPager.kt` |
| 135 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/mobile/main/component/MainTopBar.kt` |
| 136 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/mobile/server/BaseServerActivity.kt` |
| 137 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/mobile/server/ProfileEditorResult.kt` |
| 138 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/mobile/server/ProxyChainMembers.kt` |
| 139 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/mobile/server/ServerCustomConfigActivity.kt` |
| 140 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/mobile/server/ServerGroupActivity.kt` |
| 141 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/mobile/server/ServerHttpActivity.kt` |
| 142 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/mobile/server/ServerHysteria2Activity.kt` |
| 143 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/mobile/server/ServerMasqueActivity.kt` |
| 144 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/mobile/server/ServerProxyChainActivity.kt` |
| 145 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/mobile/server/ServerShadowsocksActivity.kt` |
| 146 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/mobile/server/ServerSocksActivity.kt` |
| 147 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/mobile/server/ServerTrojanActivity.kt` |
| 148 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/mobile/server/ServerUiState.kt` |
| 149 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/mobile/server/ServerVlessActivity.kt` |
| 150 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/mobile/server/ServerVmessActivity.kt` |
| 151 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/mobile/server/ServerWireguardActivity.kt` |
| 152 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/shortcut/ScScannerActivity.kt` |
| 153 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/shortcut/ScStartActivity.kt` |
| 154 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/shortcut/ScStopActivity.kt` |
| 155 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/shortcut/ScSwitchActivity.kt` |
| 156 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/shortcut/TaskerActivity.kt` |
| 157 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/tv/compose/DpadFocus.kt` |
| 158 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/tv/compose/DpadReorder.kt` |
| 159 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/tv/compose/TvControls.kt` |
| 160 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/tv/compose/TvFormInput.kt` |
| 161 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/tv/compose/TvFormTextField.kt` |
| 162 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/tv/compose/TvListRowControls.kt` |
| 163 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/tv/compose/TvMainDialogs.kt` |
| 164 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/tv/compose/TvReorderableItem.kt` |
| 165 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/tv/compose/TvSearchableOptionsDialog.kt` |
| 166 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/tv/compose/TvTextField.kt` |
| 167 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/tv/main/TvGroupTab.kt` |
| 168 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/tv/main/TvMainActivity.kt` |
| 169 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/tv/main/TvMainDialogs.kt` |
| 170 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/tv/main/TvMainProfiles.kt` |
| 171 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/tv/main/TvMainScreen.kt` |
| 172 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/tv/main/TvMainStatusBar.kt` |
| 173 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/tv/main/TvMainTopBar.kt` |
| 174 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/tv/main/TvProfileGroup.kt` |
| 175 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/tv/settings/TvSettingsActivity.kt` |
| 176 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/tv/settings/TvSettingsDialogs.kt` |
| 177 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/tv/settings/TvSettingsRows.kt` |
| 178 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/tv/subscription/TvSubEditActivity.kt` |
| 179 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/tv/subscription/TvSubSettingActivity.kt` |
| 180 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/tv/subscription/TvSubscriptionEditor.kt` |
| 181 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/tv/subscription/TvSubscriptionList.kt` |
| 182 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/tv/subscription/TvSubscriptionRow.kt` |
| 183 | `V2rayNG/app/src/main/java/ir/cheragh/v2/ui/tv/subscription/TvSubscriptionUpdateDialog.kt` |
| 184 | `V2rayNG/app/src/main/java/ir/cheragh/v2/util/AppIconFetcher.kt` |
| 185 | `V2rayNG/app/src/main/java/ir/cheragh/v2/util/JsonUtil.kt` |
| 186 | `V2rayNG/app/src/main/java/ir/cheragh/v2/util/LogUtil.kt` |
| 187 | `V2rayNG/app/src/main/java/ir/cheragh/v2/util/PackageUidResolver.kt` |
| 188 | `V2rayNG/app/src/main/java/ir/cheragh/v2/util/QRCodeDecoder.kt` |
| 189 | `V2rayNG/app/src/main/java/ir/cheragh/v2/util/Utils.kt` |
| 190 | `V2rayNG/app/src/main/java/ir/cheragh/v2/util/ZipUtil.kt` |
| 191 | `V2rayNG/app/src/main/java/ir/cheragh/v2/vm/AboutViewModel.kt` |
| 192 | `V2rayNG/app/src/main/java/ir/cheragh/v2/vm/AppPickerViewModel.kt` |
| 193 | `V2rayNG/app/src/main/java/ir/cheragh/v2/vm/BackupViewModel.kt` |
| 194 | `V2rayNG/app/src/main/java/ir/cheragh/v2/vm/BaseViewModel.kt` |
| 195 | `V2rayNG/app/src/main/java/ir/cheragh/v2/vm/CheckUpdateViewModel.kt` |
| 196 | `V2rayNG/app/src/main/java/ir/cheragh/v2/vm/MainViewModel.kt` |
| 197 | `V2rayNG/app/src/main/java/ir/cheragh/v2/vm/PerAppProxyViewModel.kt` |
| 198 | `V2rayNG/app/src/main/java/ir/cheragh/v2/vm/RoutingEditViewModel.kt` |
| 199 | `V2rayNG/app/src/main/java/ir/cheragh/v2/vm/RoutingSettingsViewModel.kt` |
| 200 | `V2rayNG/app/src/main/java/ir/cheragh/v2/vm/ScannerViewModel.kt` |
| 201 | `V2rayNG/app/src/main/java/ir/cheragh/v2/vm/ServerViewModel.kt` |
| 202 | `V2rayNG/app/src/main/java/ir/cheragh/v2/vm/SubEditViewModel.kt` |
| 203 | `V2rayNG/app/src/main/java/ir/cheragh/v2/vm/SubscriptionUpdateViewModel.kt` |
| 204 | `V2rayNG/app/src/main/java/ir/cheragh/v2/vm/SubscriptionsViewModel.kt` |
| 205 | `V2rayNG/app/src/main/java/ir/cheragh/v2/vm/TaskerViewModel.kt` |
| 206 | `V2rayNG/app/src/main/java/ir/cheragh/v2/vm/UrlSchemeViewModel.kt` |
| 207 | `V2rayNG/app/src/main/java/ir/cheragh/v2/vm/UserAssetUrlViewModel.kt` |
| 208 | `V2rayNG/app/src/main/java/ir/cheragh/v2/vm/UserAssetViewModel.kt` |
| 209 | `V2rayNG/app/src/main/java/ir/cheragh/v2/vm/ViewModelEvent.kt` |
| 210 | `V2rayNG/app/src/main/res/xml/shortcuts.xml` |
| 211 | `V2rayNG/app/src/test/java/ir/cheragh/v2/HttpUtilTest.kt` |
| 212 | `V2rayNG/app/src/test/java/ir/cheragh/v2/UtilsTest.kt` |
| 213 | `V2rayNG/app/src/test/java/ir/cheragh/v2/core/CoreOutboundBuilderXdriveTest.kt` |
| 214 | `V2rayNG/app/src/test/java/ir/cheragh/v2/dto/TranslatorsParserTest.kt` |
| 215 | `V2rayNG/app/src/test/java/ir/cheragh/v2/extension/ListExtTest.kt` |
| 216 | `V2rayNG/app/src/test/java/ir/cheragh/v2/fmt/FmtBaseTest.kt` |
| 217 | `V2rayNG/app/src/test/java/ir/cheragh/v2/fmt/Hysteria2FmtTest.kt` |
| 218 | `V2rayNG/app/src/test/java/ir/cheragh/v2/fmt/ShadowsocksFmtTest.kt` |
| 219 | `V2rayNG/app/src/test/java/ir/cheragh/v2/fmt/V2rayNFmtTest.kt` |
| 220 | `V2rayNG/app/src/test/java/ir/cheragh/v2/handler/DnsServerListTest.kt` |
| 221 | `V2rayNG/app/src/test/java/ir/cheragh/v2/handler/OrphanProfileCleanerTest.kt` |
| 222 | `V2rayNG/app/src/test/java/ir/cheragh/v2/handler/ProfileReplacementTest.kt` |
| 223 | `V2rayNG/app/src/test/java/ir/cheragh/v2/handler/SubscriptionIndexTest.kt` |
| 224 | `V2rayNG/app/src/test/java/ir/cheragh/v2/handler/SubscriptionInfoParserTest.kt` |
| 225 | `V2rayNG/app/src/test/java/ir/cheragh/v2/service/DialerWebviewServiceTest.kt` |
| 226 | `V2rayNG/app/src/test/java/ir/cheragh/v2/service/RealPingExecutionLimiterTest.kt` |
| 227 | `V2rayNG/app/src/test/java/ir/cheragh/v2/ui/ScannerActivityTest.kt` |
| 228 | `V2rayNG/app/src/test/java/ir/cheragh/v2/ui/apppicker/AppPickerViewModelTest.kt` |
| 229 | `V2rayNG/app/src/test/java/ir/cheragh/v2/ui/compose/FormFieldsTest.kt` |
| 230 | `V2rayNG/app/src/test/java/ir/cheragh/v2/ui/logcat/LogcatEntryTest.kt` |
| 231 | `V2rayNG/app/src/test/java/ir/cheragh/v2/ui/main/MainImportMenuTest.kt` |
| 232 | `V2rayNG/app/src/test/java/ir/cheragh/v2/ui/main/MainTestRequestsTest.kt` |
| 233 | `V2rayNG/app/src/test/java/ir/cheragh/v2/ui/main/ServerDeleteTargetTest.kt` |
| 234 | `V2rayNG/app/src/test/java/ir/cheragh/v2/ui/main/ServerGroupUiStateTest.kt` |
| 235 | `V2rayNG/app/src/test/java/ir/cheragh/v2/ui/server/ProxyChainMembersTest.kt` |
| 236 | `V2rayNG/app/src/test/java/ir/cheragh/v2/ui/settings/SettingsViewModelTest.kt` |
| 237 | `V2rayNG/app/src/test/java/ir/cheragh/v2/ui/tv/main/TvMainInteractionTest.kt` |
| 238 | `V2rayNG/app/src/test/java/ir/cheragh/v2/util/JsonUtilTest.kt` |
| 239 | `V2rayNG/app/src/test/java/ir/cheragh/v2/util/ZipUtilTest.kt` |
| 240 | `﻿.github/workflows/build.yml` |

---

جمع کل: 18 حذف + 2 تغییر نام + 20 ویرایش هدفمند + 14 فایل رشته‌ها + 240 تغییر پکیج گروهی = **294 ردیف**
