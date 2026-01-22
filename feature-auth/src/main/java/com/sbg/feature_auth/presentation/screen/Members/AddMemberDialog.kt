package com.sbg.feature_auth.presentation.screen.Members

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.sbg.feature_auth.R
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.AlertDialog
import com.sbg.smartbhishi.ui.components.CommonOutlinedTextField
import com.sbg.smartbhishi.ui.components.CommonPrimaryButton
import com.sbg.smartbhishi.ui.theme.PureWhite



@Composable
fun AddMemberDialog(
    onDismiss: () -> Unit,
    onAddMember: (GroupMember) -> Unit
) {
    var memberName by remember { mutableStateOf("") }
    var mobileNumber by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        confirmButton = {},
        containerColor = PureWhite,
        shape = RoundedCornerShape(16.dp),
        title = {
            Text(
                text = "Add Member",
                fontWeight = FontWeight.Bold
            )
        },
        text = {
            Column {

                CommonOutlinedTextField(
                    title = stringResource(R.string.label_member_name),
                    value = memberName,
                    onValueChange = { memberName = it },
                    placeholder = stringResource(R.string.hint_member_full_name)
                )

                Spacer(modifier = Modifier.height(8.dp))

                CommonOutlinedTextField(
                    title = stringResource(R.string.label_mobile_number),
                    value = mobileNumber,
                    onValueChange = { mobileNumber = it },
                    placeholder = stringResource(R.string.hint_mobile_number),
                    maxLength = 10
                )

                Spacer(modifier = Modifier.height(8.dp))

                CommonOutlinedTextField(
                    title = stringResource(R.string.label_email_optional),
                    value = email,
                    onValueChange = { email = it },
                    placeholder = stringResource(R.string.hint_email)
                )

                Spacer(modifier = Modifier.height(22.dp))

                CommonPrimaryButton(
                    modifier = Modifier.fillMaxWidth(),
                    text = stringResource(R.string.btn_add_member),
                    onClick = {
                        if (memberName.isNotBlank() && mobileNumber.length == 10) {

                            onAddMember(
                                GroupMember(
                                    name = memberName,
                                    mobile = mobileNumber,
                                    email = email.ifBlank { null }
                                )
                            )
                            onDismiss()
                        }
                    }
                )
            }
        }
    )
}
