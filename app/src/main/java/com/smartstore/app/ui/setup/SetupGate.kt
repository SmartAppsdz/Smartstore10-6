package com.smartstore.app.ui.setup

import android.app.Activity
import android.content.Context
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.platform.LocalContext
import com.smartstore.app.AppLanguage
import com.smartstore.app.ui.StoreProfile
import com.smartstore.app.ui.StoreProfilePrefs

/** رمز العملة المعروض في التطبيق والفواتير لكل رمز اختاره المستخدم. */
fun currencySymbolOf(code: String): String = when (code) {
    "DZD" -> "د.ج"
    "MAD" -> "د.م"
    "TND" -> "د.ت"
    "EUR" -> "€"
    "USD" -> "$"
    else -> "د.ج"
}

/** حالة الإعداد الأولي (علامة الانتهاء وإحداثيات الموقع). */
object SetupPrefs {
    private const val P = "smartstore_setup"
    private const val K_DONE = "done_v10_5"

    fun isDone(ctx: Context): Boolean =
        ctx.getSharedPreferences(P, Context.MODE_PRIVATE).getBoolean(K_DONE, false)

    /** يحفظ بيانات المتجر في المصدر الواحد ويطبّق اللغة المختارة. */
    fun applyStore(ctx: Context, s: StoreSetup) {
        StoreProfilePrefs.save(
            ctx,
            StoreProfile(
                storeName = s.storeName,
                phone = s.phone,
                address = s.address,
                currency = currencySymbolOf(s.currencyCode),
                showCurrency = true
            )
        )
        AppLanguage.set(ctx, s.languageTag)
        ctx.getSharedPreferences(P, Context.MODE_PRIVATE).edit()
            .putFloat("lat", (s.latitude ?: 0.0).toFloat())
            .putFloat("lng", (s.longitude ?: 0.0).toFloat())
            .apply()
    }

    fun markDone(ctx: Context) {
        ctx.getSharedPreferences(P, Context.MODE_PRIVATE).edit().putBoolean(K_DONE, true).apply()
    }
}

/**
 * تدفق أول تشغيل: المتجر ثم حساب المدير، ثم إعادة تشغيل النشاط لتطبيق اللغة، ثم التطبيق.
 */
@Composable
fun SetupGate(
    onCreateAdmin: (username: String, password: String) -> Unit,
    content: @Composable () -> Unit
) {
    val ctx = LocalContext.current
    var done by remember { mutableStateOf(SetupPrefs.isDone(ctx)) }
    var step by rememberSaveable { mutableStateOf(1) }
    var store by remember { mutableStateOf<StoreSetup?>(null) }

    if (done) {
        content()
        return
    }
    when (step) {
        1 -> SetupStoreScreen(onNext = { s ->
            store = s
            step = 2
        })
        else -> AccountSetupScreen(
            onBack = { step = 1 },
            onFinish = { user, pass ->
                store?.let { SetupPrefs.applyStore(ctx, it) }
                onCreateAdmin(user, pass)
                SetupPrefs.markDone(ctx)
                done = true
                // إعادة إنشاء النشاط لتطبيق اللغة الجديدة على كامل الواجهة
                (ctx as? Activity)?.recreate()
            }
        )
    }
}
