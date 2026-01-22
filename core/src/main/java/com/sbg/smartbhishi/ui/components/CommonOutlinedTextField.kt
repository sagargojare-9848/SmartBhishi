package com.sbg.smartbhishi.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sbg.smartbhishi.ui.theme.DarkSkyBlue
import com.sbg.smartbhishi.ui.theme.MidSBGray

@Composable
fun CommonOutlinedTextField(
    title: String,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    placeholderColor: Color = Color(0xFF9CA3AF),
    modifier: Modifier = Modifier,
    maxLength: Int? = null,
    singleLine: Boolean = true,
    isNumber: Boolean = false
) {
    Column(modifier = modifier) {

        Text(
            text = title,
            modifier = Modifier.fillMaxWidth(),
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium
        )

        Spacer(modifier = Modifier.height(1.dp))

        OutlinedTextField(
            value = value,
            onValueChange = {
                if (maxLength == null || it.length <= maxLength) {
                    onValueChange(it)
                }
            },
            modifier = Modifier.fillMaxWidth().height(52.dp),
            placeholder = {
                Text(
                    text = placeholder,
                    fontSize = 14.sp,
                    color = placeholderColor,
                )
            },
            singleLine = singleLine,
            shape = RoundedCornerShape(10.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = DarkSkyBlue,
                unfocusedBorderColor = MidSBGray
            ),
            keyboardOptions = KeyboardOptions.Default.copy(
                keyboardType = if (isNumber) KeyboardType.Number else KeyboardType.Text
            )
        )
    }
}
