package com.workmanagerroomretrofit.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.workmanagerroomretrofit.ui.navigation.BottomNavigationBar
import com.workmanagerroomretrofit.utils.BottomNavItem

    @Composable
    fun MainScreenComponent() {
        val navController = rememberNavController()

        Scaffold(topBar = {
            Box(modifier = Modifier.fillMaxWidth()
                .statusBarsPadding().height(60.dp)
                .background(color = androidx.compose.ui.graphics.Color.DarkGray), contentAlignment = Alignment.Center){
                Text(text = "Posts", fontWeight = FontWeight.Medium, fontSize = 22.sp, color= androidx.compose.ui.graphics.Color.White)
            }
        },
            bottomBar = {
                BottomNavigationBar(navController)
            }
        ) { paddingValues ->
            NavHost(
                navController = navController,
                startDestination = BottomNavItem.Posts.route,
                modifier = Modifier.padding(paddingValues)
            ) {
                composable(BottomNavItem.Posts.route) {
                    PostsScreenComponent()
                }

                composable(BottomNavItem.AddPost.route) {
                    AddPostScreenComponent()
                }

                composable(BottomNavItem.Profile.route) {
                    ProfileScreenComponent()
                }
            }
        }
    }