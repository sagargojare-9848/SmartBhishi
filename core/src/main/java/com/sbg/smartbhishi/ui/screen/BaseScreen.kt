package com.sbg.smartbhishi.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp


import androidx.compose.foundation.background
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.sbg.smartbhishi.ui.components.CommonTopBar
import com.sbg.smartbhishi.ui.theme.DarkSkyBlue
import com.sbg.smartbhishi.ui.theme.LightSkyBlue
import com.sbg.smartbhishi.ui.theme.PureWhite


@Composable
fun BaseScreen(
    title: String = "",
    showTopBar: Boolean = true,
    showBackButton: Boolean = false,
    showActionButton: Boolean = false,
    actionButtonResource: ImageVector = Icons.Filled.Add,
    onBackClick: (() -> Unit)? = null,
    onActionClick: (() -> Unit)? = null,
    isLoading: Boolean = false,
    errorMessage: String? = null,
    onDismissError: (() -> Unit)? = null,
    snackbarHostState: SnackbarHostState = remember { SnackbarHostState() },
    backgroundColor: Color = Color.White,
    content: @Composable ColumnScope.() -> Unit
) {
    Scaffold(
        topBar = {
            if (showTopBar) {
                CommonTopBar(
                    title = title,
                    showBack = showBackButton,
                    showActionButton = showActionButton,
                    actionButtonResource = actionButtonResource,
                    onBackClick = { onBackClick?.invoke() },
                    onActionClick = { onActionClick?.invoke() }
                )
            }
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { paddingValues ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(backgroundColor)
                .padding(paddingValues)
        ) {

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 20.dp),
                content = content
            )

            if (isLoading) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.Black.copy(alpha = 0.3f)),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        CircularProgressIndicator(color = DarkSkyBlue)
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "Please wait....",
                            fontSize = 12.sp,
                            color = PureWhite,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            if (errorMessage != null) {
                AlertDialog(
                    onDismissRequest = { onDismissError?.invoke() },
                    confirmButton = {
                        TextButton(onClick = { onDismissError?.invoke() }) {
                            Text("OK")
                        }
                    },
                    title = { Text("Error") },
                    text = { Text(errorMessage) }
                )
            }
        }
    }
}
