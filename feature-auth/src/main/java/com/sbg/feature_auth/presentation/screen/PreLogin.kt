package com.sbg.feature_auth.presentation.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Divider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sbg.feature_auth.R
import com.sbg.smartbhishi.ui.SharedLanguageSwitcher
import com.sbg.smartbhishi.ui.components.CommonOutlinedTextField
import com.sbg.smartbhishi.ui.components.CommonPrimaryButton
import com.sbg.smartbhishi.ui.components.CommonTopBar
import com.sbg.smartbhishi.ui.theme.DarkGreen
import com.sbg.smartbhishi.ui.theme.DarkSBGrayGray
import com.sbg.smartbhishi.ui.theme.LightGray
import com.sbg.smartbhishi.ui.theme.LightMidSBGrayGray
import com.sbg.smartbhishi.ui.theme.LightSkyBlue


@Composable
fun PreLogin(onCreateGroupClick: () -> Unit) {

    var mobile by remember { mutableStateOf("") }
    var showOtpSheet by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(LightMidSBGrayGray)
            .padding(top = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(38.dp))

        Box(
            modifier = Modifier
                .size(90.dp)
                .clip(CircleShape)
                .background(LightSkyBlue),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(com.sbg.core.R.drawable.ic_community),
                contentDescription = "Bhishi Icon",
                modifier = Modifier.size(60.dp)
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = stringResource(R.string.welcome_title),
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = stringResource(R.string.welcome_sub_title),
            fontSize = 14.sp,
            color = Color(0xFF6B7280),
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(24.dp))

        CommonOutlinedTextField(
            title = stringResource(R.string.txt_mobile_no),
            value = mobile,
            onValueChange = { mobile = it },
            placeholder = stringResource(R.string.mobile_no_placeholder),
            placeholderColor = DarkSBGrayGray,
            maxLength = 10,
            isNumber = true,
            modifier = Modifier.padding(horizontal = 24.dp)
        )

        Spacer(modifier = Modifier.height(24.dp))

        CommonPrimaryButton(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),

            text = stringResource(R.string.txt_request_otp),
            onClick = {
                showOtpSheet = true
            }
        )

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
        ) {
            Divider(modifier = Modifier.weight(1f), color = LightGray)
            Text(
                text = "  OR  ",
                fontSize = 12.sp,
                color = LightGray
            )
            Divider(modifier = Modifier.weight(1f), color = LightGray)
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = stringResource(R.string.txt_new_to_bhishi),
            fontSize = 14.sp,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(24.dp))

        CommonPrimaryButton(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            containerColor = DarkGreen,
            text = stringResource(R.string.txt_sign_up_new_group),
            onClick = onCreateGroupClick
        )

        Spacer(modifier = Modifier.weight(1f))

        Text(
            text = stringResource(R.string.txt_tmc_dash),
            fontSize = 11.sp,
            lineHeight = 16.sp,
            color = Color.LightGray,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(start = 24.dp, end = 24.dp, bottom = 24.dp)
        )
    }

    if (showOtpSheet) {
        OTPBottomSheetDemoWrapper(
            onDismiss = { showOtpSheet = false }
        )
    }


}