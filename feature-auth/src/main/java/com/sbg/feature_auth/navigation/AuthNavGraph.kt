package com.sbg.feature_auth.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.sbg.feature_auth.presentation.screen.Members.AddGroupMembersScreen
import com.sbg.feature_auth.presentation.screen.Group.CreateBhishiGroupScreen
import com.sbg.feature_auth.presentation.screen.PreLogin
import com.sbg.smartbhishi.ui.NavigationRoutes.Routes


fun NavGraphBuilder.bhishiNavGraph(
    navController: NavController
) {
    composable(Routes.PRE_LOGIN) {
        PreLogin(
            onCreateGroupClick = {
                navController.navigate(Routes.CREATE_BHISHI_GROUP)
            }
        )
    }

    composable(Routes.CREATE_BHISHI_GROUP) {
        CreateBhishiGroupScreen(
            onBack = { navController.popBackStack() },
            onNext = { navController.navigate(Routes.ADD_GROUP_MEMBERS) }
        )
    }

    composable(Routes.ADD_GROUP_MEMBERS) {
        AddGroupMembersScreen(
            onBack = { navController.popBackStack() }
        )
    }
}
