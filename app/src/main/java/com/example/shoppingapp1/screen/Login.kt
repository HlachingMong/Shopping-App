package com.example.shoppingapp1.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import com.example.shoppingapp1.AppUtil
import com.example.shoppingapp1.AuthViewModel
import com.example.shoppingapp1.R

@Composable
fun Login(modifier: Modifier = Modifier, authViewModel: AuthViewModel, navController: NavHostController) {

    var email by remember {
        mutableStateOf("")
    }
    var password by remember {
        mutableStateOf("")
    }
    val context = LocalContext.current

    var isLoading by remember {
        mutableStateOf(false)
    }
    
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = R.drawable.userlogin),
            contentDescription = "Login Logo",
            modifier = modifier.size(100.dp)
        )
        Spacer(modifier = Modifier.height(40.dp))
        OutlinedTextField(
            modifier = Modifier.fillMaxWidth(0.8f),
            value = email,
            onValueChange = {
                email = it
            },
            label = {
                Text("Email Address")
            }
        )
        Spacer(modifier = Modifier.height(10.dp))
        OutlinedTextField(
            modifier = Modifier.fillMaxWidth(0.8f),
            value = password,
            onValueChange = {
                password = it
            },
            label = {
                Text("Password")
            }
        )
        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                isLoading = true
                if (email.isNotEmpty() && password.isNotEmpty()){
                    authViewModel.login(email, password){ success, errorMessage->
                        if (success){
                            isLoading = false
                            navController.navigate("home"){
                                popUpTo("login"){
                                    inclusive = true
                                }
                                popUpTo("auth"){
                                    inclusive = true
                                }
                            }
                        }else{
                            isLoading = false
                            AppUtil.showToast(context, errorMessage?: "Something went wrong")
                        }
                    }
                }

            },
            enabled = !isLoading,
            modifier = Modifier.fillMaxWidth(0.8f).height(60.dp)
        ) {
            Text("Login", fontSize = 22.sp)
        }

        Spacer(modifier = Modifier.height(40.dp))

        Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Center) {
            Text("Don't have an account?")
            TextButton(
                onClick = {
                    navController.navigate("signup")
                }
            ) {
                Text("Sign Up")
            }
        }
    }
}