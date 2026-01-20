package com.sbg.smartbhishi

import android.app.Application
import com.sbg.smartbhishi.ui.LocaleHelper

class SmartAppl : Application() {
        override fun onCreate() {
            super.onCreate()
            LocaleHelper.init(this)
        }
    }
