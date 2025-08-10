package com.example.shoppingapp1.pages

import android.provider.ContactsContract.Profile
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.shoppingapp1.AppUtil
import com.example.shoppingapp1.GlobalNavigation
import com.example.shoppingapp1.R
import com.example.shoppingapp1.model.UserModel
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.firestore

@Composable
fun Profile(modifier: Modifier = Modifier) {

    val userModel = remember {
        mutableStateOf(UserModel())
    }

    var addressInput by remember {
        mutableStateOf(userModel.value.address)
    }

    var context = LocalContext.current

    LaunchedEffect(Unit) {
        Firebase.firestore.collection("users")
            .document(FirebaseAuth.getInstance().currentUser?.uid!!)
            .get().addOnCompleteListener(){
                if (it.isSuccessful){
                    val result = it.result.toObject(UserModel::class.java)
                    if (result != null){
                        userModel.value = result
                        addressInput = userModel.value.address
                    }
                }
            }
    }

    Column(modifier = modifier.fillMaxSize().padding(16.dp)) {
        Text(
            "Your Profile",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(20.dp))

        Image(
            painter = painterResource(id = R.drawable.user),
            contentDescription = "Profile icon",
            modifier = Modifier.height(200.dp).fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(10.dp))
        Text(
            userModel.value.name,
            textAlign = TextAlign.Center,
            fontSize = 20.sp,
            modifier = Modifier.fillMaxWidth(),
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(30.dp))
        Text(
            "Address:",
            fontSize = 18.sp,
            fontWeight = FontWeight.Medium
        )

        TextField(
            modifier = Modifier.fillMaxWidth(),
            value = addressInput,
            onValueChange = {
                addressInput = it
            },
            keyboardOptions = KeyboardOptions.Default.copy(imeAction = ImeAction.Done),
            keyboardActions = KeyboardActions(onDone = {

                if (addressInput.isNotEmpty()){
                    Firebase.firestore.collection("users")
                        .document(FirebaseAuth.getInstance().currentUser?.uid!!)
                        .update("address", addressInput)
                        .addOnCompleteListener(){
                            if (it.isSuccessful){
                                AppUtil.showToast(context, "Address updated successfully")
                            }else{
                                AppUtil.showToast(context, "Address can't be empty")
                            }
                        }
                }
            })
        )

        Spacer(modifier = Modifier.height(20.dp))
        Text("Email: "+userModel.value.email)
        Spacer(modifier = Modifier.height(30.dp))

        TextButton(
            onClick = {
                val navController = GlobalNavigation.navController
                navController.popBackStack()
                navController.navigate("auth")
                Firebase.auth.signOut()
            },
            modifier = Modifier.fillMaxWidth().align(Alignment.CenterHorizontally)
        ) {
            Text("Sign out", fontSize = 20.sp)
        }

    }

}