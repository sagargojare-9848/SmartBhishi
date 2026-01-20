package com.sbg.smartbhishi.ui

import android.annotation.SuppressLint
import android.app.Application
import android.content.Context
import android.content.res.Configuration
import java.util.Locale
import androidx.core.content.edit

object LocaleHelper {
    private const val PREF = "lang_pref"
    private const val KEY = "language"

    private var appContext: Context? = null

    fun init(application: Application) {
        appContext = application.applicationContext
    }

    fun getCurrentLanguageCode(): String {
        val saved = appContext!!
            .getSharedPreferences(PREF, Context.MODE_PRIVATE)
            .getString(KEY, null)

        return saved ?: Locale.getDefault().language
    }

    fun updateLocale(languageCode: String) {
        appContext!!
            .getSharedPreferences(PREF, Context.MODE_PRIVATE)
            .edit {
                putString(KEY, languageCode)
            }
        applyLocale(languageCode)

    }

    @SuppressLint("ApplySharedPref")
    private fun applyLocale(lang: String) {
        val locale = Locale(lang)
        Locale.setDefault(locale)
        val config = Configuration(appContext!!.resources.configuration)
        config.setLocale(locale)
        appContext!!.resources.updateConfiguration(config, appContext!!.resources.displayMetrics)
    }

    fun attachBaseContext(base: Context): Context {
        val locale = Locale(getCurrentLanguageCode())
        Locale.setDefault(locale)

        val config = Configuration(base.resources.configuration)
        config.setLocale(locale)

        return base.createConfigurationContext(config)
    }
}