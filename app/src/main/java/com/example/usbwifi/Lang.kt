package com.example.usbwifi

import android.content.Context
import java.util.Locale

/**
 * 应用语言。默认：系统为中文用中文，土耳其语用土耳其语，其余用英语。
 * 可在设置中手动选择（中文版 fork 新增中文）。
 * Original project: berkk-05/usb_wifi (GPL-2.0). Chinese localization added in this fork.
 */
object Lang {
    private const val FILE = "usbwifi_lang"
    private const val KEY = "language"   // "auto" | "zh" | "tr" | "en"

    @Volatile var current: String = systemLang()
        private set

    @Volatile var english: Boolean = current == "en"
        private set

    private fun systemLang(): String = when (Locale.getDefault().language) {
        "zh" -> "zh"
        "tr" -> "tr"
        else -> "en"
    }

    fun mode(ctx: Context): String =
        ctx.getSharedPreferences(FILE, Context.MODE_PRIVATE).getString(KEY, "auto") ?: "auto"

    fun init(ctx: Context) {
        current = when (val m = mode(ctx)) {
            "zh", "tr", "en" -> m
            else -> systemLang()
        }
        english = current == "en"
    }

    fun setMode(ctx: Context, mode: String) {
        ctx.getSharedPreferences(FILE, Context.MODE_PRIVATE).edit().putString(KEY, mode).apply()
        init(ctx)
    }
}

/** 按当前语言返回土耳其语 / 英语 / 中文文案；未提供中文时回退英语。 */
fun loc(tr: String, en: String, zh: String? = null): String = when (Lang.current) {
    "zh" -> zh ?: en
    "en" -> en
    else -> tr
}
