package com.workmanagerroomretrofit.utils

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Person
import androidx.compose.ui.graphics.vector.ImageVector

sealed class BottomNavItem(
    val route: String,
    val title: String,
    val icon: ImageVector
) {
    object Posts : BottomNavItem("posts", "Posts", Icons.Default.List)
    object AddPost : BottomNavItem("add_post", "Add", Icons.Default.Add)
    object Profile : BottomNavItem("profile", "Profile", Icons.Default.Person)
}