package com.sbg.feature_auth.presentation.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sbg.feature_auth.R
import com.sbg.feature_auth.presentation.screen.Members.GroupMember
import com.sbg.smartbhishi.ui.components.CommonPrimaryButton
import com.sbg.smartbhishi.ui.theme.DarkGray
import com.sbg.smartbhishi.ui.theme.DarkSkyBlue
import com.sbg.smartbhishi.ui.theme.LightGray
import com.sbg.smartbhishi.ui.theme.PureWhite

@Composable
fun OTPFields(
    otp: List<String>,
    onOtpChange: (index: Int, value: String) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        otp.forEachIndexed { index, value ->
            Box(
                modifier = Modifier
                    .weight(1f)
                    .aspectRatio(1f)
                    .border(1.dp, Color.LightGray, RoundedCornerShape(8.dp)),
                contentAlignment = Alignment.Center
            ) {
                BasicTextField(
                    value = value,
                    onValueChange = { newChar ->
                        val char = newChar.lastOrNull()?.toString() ?: ""
                        if (char.isEmpty() || char.all { it.isDigit() }) {
                            onOtpChange(index, char)
                        }
                    },
                    singleLine = true,
                    textStyle = LocalTextStyle.current.copy(
                        textAlign = TextAlign.Center,
                        fontSize = 18.sp
                    ),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.wrapContentSize() // Don't let the text field push the box boundaries
                )
            }
        }
    }
}


@Composable
fun OTPContent(
    onVerifyClick: () -> Unit,
    onResendClick: () -> Unit,
    onGoBackClick: () -> Unit
) {
    var otp by remember { mutableStateOf(List(6) { "" }) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(PureWhite)
            .padding(horizontal = 24.dp, vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Enter OTP",
            fontSize = 20.sp,
            color = Color.Black,
            modifier = Modifier.padding(bottom = 4.dp)
        )
        Text(
            text = "A 6-digit code has been sent to your mobile number.",
            fontSize = 14.sp,
            color = Color.Gray,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        OTPFields(otp = otp) { index, value ->
            otp = otp.toMutableList().also { it[index] = value }
        }

        CommonPrimaryButton(
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp),
            text = "Verify OTP",
            onClick = onVerifyClick
        )

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Start
        ) {
            Text(
                "Didn't receive the code?", color = DarkGray,
                fontSize = 12.sp,
                fontWeight = FontWeight.Normal,
            )

            TextButton(onClick = onResendClick) {
                Text(
                    "Resend", color = DarkSkyBlue,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OTPBottomSheetDemoWrapper(
    onDismiss: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var showSheet by remember { mutableStateOf(true) }

    LaunchedEffect(showSheet) {
        if (showSheet) sheetState.show() else {
            sheetState.hide()
            onDismiss()
        }
    }

    ModalBottomSheet(
        containerColor = PureWhite,
        onDismissRequest = {
            showSheet = false
        },
        sheetState = sheetState
    ) {
        OTPContent(
            onVerifyClick = { showSheet = false },
            onResendClick = { /* handle resend */ },
            onGoBackClick = { showSheet = false }
        )
    }
}
