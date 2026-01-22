package com.sbg.feature_auth.presentation.screen.Members

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.material.icons.Icons
import androidx.compose.material3.*
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sbg.feature_auth.R
import com.sbg.smartbhishi.ui.screen.BaseScreen
import com.sbg.smartbhishi.ui.theme.LightMidSBGrayGray
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.Group
import androidx.compose.material3.Divider
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import com.sbg.smartbhishi.ui.components.CommonPrimaryButton
import com.sbg.smartbhishi.ui.theme.DarkGray
import com.sbg.smartbhishi.ui.theme.DarkGreen
import com.sbg.smartbhishi.ui.theme.DarkSkyBlue
import com.sbg.smartbhishi.ui.theme.LightGray


data class GroupMember(
    val name: String,
    val mobile: String,
    val email: String? = null
)

@Composable
fun AddGroupMembersScreen(onBack: () -> Unit) {

    val members = remember { mutableStateListOf<GroupMember>() }
    var showDialog by remember { mutableStateOf(false) }

    BaseScreen(
        title = stringResource(R.string.add_group_members),
        showTopBar = true,
        showBackButton = true,
        backgroundColor = LightMidSBGrayGray,
        onBackClick = onBack,
        showActionButton = true,
        onActionClick = { showDialog = true }
    ) {

        Box(modifier = Modifier.fillMaxSize()) {

            Column(modifier = Modifier.fillMaxSize()) {

                // Top summary
                GroupSummaryCard(
                    groupName = "Shiv Sankalp",
                    memberCount = members.size
                )

                Spacer(Modifier.height(12.dp))

                if (members.isEmpty()) {
                    EmptyMembersState(onAddClick = { showDialog = true })
                } else {
                    LazyColumn(
                        modifier = Modifier
                            .weight(1f)
                            .padding(horizontal = 16.dp)
                    ) {
                        items(members) { member ->
                            MemberItemImproved(member, onEdit = {}, onDelete = {})
                            Spacer(Modifier.height(10.dp))
                        }
                    }
                }

                CommonPrimaryButton(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    containerColor = DarkGreen,
                    text = "Finish Setup",
                    onClick = { /* Save group */ }
                )
            }

        }

        if (showDialog) {
            AddMemberDialog(
                onDismiss = { showDialog = false },
                onAddMember = { members.add(it) }
            )
        }
    }
}


@Composable
fun GroupSummaryCard(
    groupName: String,
    memberCount: Int
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 24.dp),
        colors = CardDefaults.cardColors(containerColor = DarkSkyBlue),
        shape = RoundedCornerShape(16.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(115.dp)
        ) {

            Image(
                painter = painterResource(id = com.sbg.core.R.drawable.bg_card_pattern),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .matchParentSize()
                    .alpha(0.15f) // control visibility
            )

            Column(
                modifier = Modifier
                    .padding(16.dp)
            ) {
                Text(
                    text = groupName,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Spacer(Modifier.height(6.dp))
                Text(
                    text = "$memberCount Members",
                    fontSize = 13.sp,
                    color = Color.White.copy(alpha = 0.9f)
                )
                Spacer(Modifier.height(6.dp))
                Text(
                    text = stringResource(R.string.subtitle_add_member_hint),
                    fontSize = 13.sp,
                    color = Color.White.copy(alpha = 0.9f)
                )
            }
        }
    }
}


@Composable
fun MemberItemImproved(
    member: GroupMember,
    onEdit: () -> Unit = {},
    onDelete: () -> Unit = {}
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(3.dp)
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(CircleShape)
                    .background(DarkSkyBlue.copy(alpha = 0.15f)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = member.name.first().uppercase(),
                    fontWeight = FontWeight.Bold,

                    color = DarkSkyBlue
                )
            }

            Spacer(Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = member.name,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 14.sp
                )
                Text(
                    text = member.mobile,
                    fontSize = 12.sp,
                    color = DarkGray
                )

                member.email?.let {
                    Text(
                        text = it,
                        fontSize = 12.sp,
                        color = Color.Gray
                    )
                }
            }

            IconButton(onClick = onEdit) {
                Icon(Icons.Outlined.Edit, null, tint = DarkSkyBlue)
            }

//            IconButton(onClick = onDelete) {
//                Icon(Icons.Outlined.DeleteOutline, null, tint = DarkGray)
//            }
        }
    }
}

@Composable
fun EmptyMembersState(onAddClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 80.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            Icons.Outlined.Group,
            contentDescription = null,
            modifier = Modifier.size(80.dp),
            tint = LightGray
        )

        Spacer(Modifier.height(16.dp))

        Text(
            text = "No members added yet",
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Tap below to add your first member",
            fontSize = 13.sp,
            color = DarkGray
        )

        Spacer(Modifier.height(20.dp))

        OutlinedButton(onClick = onAddClick) {
            Text("Add Member")
        }
    }
}




