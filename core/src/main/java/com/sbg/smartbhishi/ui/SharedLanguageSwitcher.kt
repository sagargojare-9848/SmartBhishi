package com.sbg.smartbhishi.ui

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import android.util.Log
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import com.sbg.core.R

@Composable
fun SharedLanguageSwitcher() {

    val currentLangCode = LocaleHelper.getCurrentLanguageCode()

    var selectedIndex by remember {
        mutableIntStateOf(if (currentLangCode == "mr") 1 else 0)
    }

    val context = LocalContext.current

    val options = listOf("English", "मराठी")

    SingleChoiceSegmentedButtonRow {
        options.forEachIndexed { index, label ->
            SegmentedButton(
                shape = SegmentedButtonDefaults.itemShape(index, options.size),
                selected = index == selectedIndex,
                onClick = {
                    val newLang = if (index == 0) "en" else "mr"
                    selectedIndex = index
                    LocaleHelper.updateLocale(newLang)

                    var ctx = context
                    while (ctx is ContextWrapper) {
                        if (ctx is Activity) {
                            ctx.recreate()
                            break
                        }
                        ctx = ctx.baseContext
                    }
                }
            ) {
                Text(label)
            }
        }
    }
}
