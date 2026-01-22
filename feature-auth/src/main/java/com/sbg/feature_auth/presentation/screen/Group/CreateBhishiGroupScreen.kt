package com.sbg.feature_auth.presentation.screen.Group

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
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
import com.sbg.smartbhishi.ui.components.CommonOutlinedTextField
import com.sbg.smartbhishi.ui.components.CommonOutlinedTextFieldLarge
import com.sbg.smartbhishi.ui.components.CommonPrimaryButton
import com.sbg.smartbhishi.ui.screen.BaseScreen
import com.sbg.smartbhishi.ui.theme.DarkSBGrayGray
import com.sbg.smartbhishi.ui.theme.LightMidSBGrayGray
import com.sbg.smartbhishi.ui.theme.LightSkyBlue


@Composable
fun CreateBhishiGroupScreen(
    onBack: () -> Unit,
    onNext: () -> Unit
) {
    var groupName by remember { mutableStateOf("") }
    var groupAddress by remember { mutableStateOf("") }
    var groupStartDate by remember { mutableStateOf("") }
    var adminName by remember { mutableStateOf("") }
    var adminMobile by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }

    BaseScreen(
        title = stringResource(R.string.txt_create_bhishi_group),
        showTopBar = true,
        showBackButton = true,
        backgroundColor = LightMidSBGrayGray,
        onBackClick = onBack,
        isLoading = isLoading
    ) {

        LazyColumn(
            modifier = Modifier
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(
                top = 32.dp,
                bottom = 32.dp
            )
        ) {

            item {
                Box(
                    modifier = Modifier
                        .size(60.dp)
                        .clip(CircleShape)
                        .background(LightSkyBlue),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(com.sbg.core.R.drawable.ic_group),
                        contentDescription = null,
                        modifier = Modifier.size(30.dp)
                    )
                }
            }

            item {
                Text(
                    text = stringResource(R.string.txt_setup_bhishi_group),
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            item {
                Text(
                    text = stringResource(R.string.txt_setup_bhishi_group_desc),
                    fontSize = 14.sp,
                    color = Color(0xFF6B7280),
                    textAlign = TextAlign.Center
                )
            }

            item {
                CommonOutlinedTextField(
                    title = stringResource(R.string.group_name),
                    value = groupName,
                    onValueChange = { groupName = it },
                    placeholder = stringResource(R.string.group_name_placeholder),
                    placeholderColor = DarkSBGrayGray
                )
            }

            item {
                CommonOutlinedTextFieldLarge(
                    title = stringResource(R.string.group_address),
                    value = groupAddress,
                    onValueChange = { groupAddress = it },
                    placeholder = stringResource(R.string.group_address_placeholder),
                    placeholderColor = DarkSBGrayGray
                )
            }

            item {
                CommonOutlinedTextField(
                    title = stringResource(R.string.group_start_date),
                    value = groupStartDate,
                    onValueChange = { groupStartDate = it },
                    placeholder = "mm/dd/yyyy",
                    placeholderColor = DarkSBGrayGray
                )
            }

            item {
                CommonOutlinedTextField(
                    title = stringResource(R.string.admin_name),
                    value = adminName,
                    onValueChange = { adminName = it },
                    placeholder = stringResource(R.string.admin_name_placeholder),
                    placeholderColor = DarkSBGrayGray
                )
            }

            item {
                CommonOutlinedTextField(
                    title = stringResource(R.string.admin_mobile_no),
                    value = adminMobile,
                    onValueChange = { adminMobile = it },
                    placeholder = stringResource(R.string.admin_mobile_no),
                    placeholderColor = DarkSBGrayGray,
                    maxLength = 10,
                    isNumber = true
                )
            }

            item {
                CommonPrimaryButton(
                    modifier = Modifier.fillMaxWidth(),
                    text = stringResource(R.string.txt_create_bhishi_group),
                    onClick = onNext
                )
            }
        }
    }
}
