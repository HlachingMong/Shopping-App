package com.example.shoppingapp1

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.shoppingapp1.components.ProductItemView
import com.example.shoppingapp1.pages.CategoryProductPage
import com.example.shoppingapp1.pages.Checkout
import com.example.shoppingapp1.pages.ProductDetailsPage
import com.example.shoppingapp1.screen.AuthScreen
import com.example.shoppingapp1.screen.HomeScreen
import com.example.shoppingapp1.screen.Login
import com.example.shoppingapp1.screen.SignUp
import com.google.firebase.Firebase
import com.google.firebase.auth.auth

@Composable
fun AppNavigation(modifier: Modifier = Modifier, authViewModel: AuthViewModel) {
    val navController = rememberNavController()
    GlobalNavigation.navController = navController

    val isLoggedIn = Firebase.auth.currentUser!=null
    val firstPage = if (isLoggedIn) "home" else "auth"

    NavHost(navController = navController, startDestination = firstPage) {
        composable("auth"){
            AuthScreen(modifier, navController)
        }
        composable("login"){
            Login(modifier, authViewModel = authViewModel, navController)
        }
        composable("signup"){
            SignUp(modifier, authViewModel = authViewModel, navController)
        }
        composable("home"){
            HomeScreen(modifier, navController)
        }
        composable("category-products/{categoryId}"){
            val categoryId = it.arguments?.getString("categoryId")
            CategoryProductPage(modifier, categoryId?:"")
        }
        composable("product-details/{productId}"){
            val productId = it.arguments?.getString("productId")
            ProductDetailsPage(modifier, productId?:"")
        }
        composable("checkout"){
            Checkout(modifier)
        }
    }
}

object GlobalNavigation{
    lateinit var navController : NavHostController
}