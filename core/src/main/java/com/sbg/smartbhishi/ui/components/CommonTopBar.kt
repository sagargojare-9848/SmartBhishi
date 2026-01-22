package com.sbg.smartbhishi.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.sbg.smartbhishi.ui.theme.LightGray
import com.sbg.smartbhishi.ui.theme.LightMidSBGrayGray
import com.sbg.smartbhishi.ui.theme.LightSkyBlue

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CommonTopBar(
    title: String,
    showBack: Boolean = true,
    showActionButton: Boolean = false,
    actionButtonResource: ImageVector = Icons.Filled.Add,
    onActionClick: () -> Unit = {},
    onBackClick: () -> Unit = {}
) {
    Surface(
        tonalElevation = 2.dp,
        modifier = Modifier
            .background(LightMidSBGrayGray)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(LightMidSBGrayGray)
                .padding(top = 32.dp, start = 8.dp, end = 8.dp)
        ) {

            if (showBack) {
                IconButton(
                    onClick = onBackClick,
                    modifier = Modifier.align(Alignment.CenterStart)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "back"
                    )
                }
            }

            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.align(Alignment.Center)
            )

            Spacer(
                modifier = Modifier
                    .width(48.dp)
                    .align(Alignment.CenterEnd)
            )

            if (showActionButton) {
                IconButton(
                    onClick = onActionClick,
                    modifier = Modifier.align(Alignment.CenterEnd)
                ) {
                    Icon(
                        imageVector = actionButtonResource,
                        contentDescription = "action"
                    )
                }
            }

            Divider(modifier = Modifier.align(Alignment.BottomCenter), color = LightGray)
        }
    }
}
