package com.example.shoppingapp1

import android.annotation.SuppressLint
import android.app.AlertDialog
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModelProvider
import com.example.shoppingapp1.ui.theme.ShoppingApp1Theme
import com.razorpay.PaymentResultListener

class MainActivity : ComponentActivity(), PaymentResultListener{
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
       // val authViewModel = ViewModelProvider(this)[AuthViewModel::class.java]
        val authViewModel : AuthViewModel by viewModels()
        setContent {
            ShoppingApp1Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AppNavigation(Modifier.padding(innerPadding), authViewModel)
                }
            }
        }
    }

    @SuppressLint("SuspiciousIndentation")
    override fun onPaymentSuccess(p0: String?) {

        AppUtil.clearCartAndAddToOrders()

        val builder = AlertDialog.Builder(this)
            builder.setTitle("Payment Successful")
                .setMessage("Thank you! Your payment was completed successfully and your order has been placed")
                .setPositiveButton("OK"){ _, _ ->
                    val navController = GlobalNavigation.navController
                    navController.popBackStack()
                    navController.navigate("home")
                }
                .setCancelable(false)
                .show()
    }

    override fun onPaymentError(p0: Int, p1: String?) {
        AppUtil.showToast(this, "Payment Failed")
    }
}

