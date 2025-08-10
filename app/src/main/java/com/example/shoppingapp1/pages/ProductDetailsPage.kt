package com.example.shoppingapp1.pages

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.shoppingapp1.AppUtil
import com.example.shoppingapp1.model.ProductModel
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore
import com.tbuonomo.viewpagerdotsindicator.compose.DotsIndicator
import com.tbuonomo.viewpagerdotsindicator.compose.model.DotGraphic
import com.tbuonomo.viewpagerdotsindicator.compose.type.ShiftIndicatorType

@Composable
fun ProductDetailsPage(modifier: Modifier = Modifier, productId : String) {
    var product by remember {
        mutableStateOf(ProductModel())
    }
    val context = LocalContext.current

    var isFavorite by remember {
        mutableStateOf(false)
    }

    LaunchedEffect(Unit) {
        Firebase.firestore.collection("data").document("stock")
            .collection("products").document(productId)
            .get().addOnCompleteListener(){
                if(it.isSuccessful){
                    val result = it.result.toObject(ProductModel::class.java)
                    if (result!=null){
                        product = result
                    }
                }

            }
    }

    Column(modifier = modifier.fillMaxSize().padding(16.dp).verticalScroll(rememberScrollState())) {
        Text(
            product.title,
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp,
            modifier = Modifier.padding(8.dp),
        )

        Column{
            val pagerState = rememberPagerState(0) {
                product.images.size
            }
            HorizontalPager(state = pagerState, pageSpacing = 24.dp) {
                AsyncImage(
                    model = product.images.get(it),
                    contentDescription = "Product images",
                    modifier = Modifier.fillMaxWidth().height(200.dp).clip(RoundedCornerShape(16.dp))
                )
            }
            Spacer(modifier = Modifier.height(10.dp))


            DotsIndicator(
                dotCount = product.images.size,
                type = ShiftIndicatorType(
                    DotGraphic(
                    color = MaterialTheme.colorScheme.primary,
                    size = 6.dp
                )
                ),
                pagerState = pagerState
            )
        }
        Spacer(modifier = Modifier.height(10.dp))

        Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Text(
                "$"+product.price,
                style = TextStyle(textDecoration = TextDecoration.LineThrough),
                fontWeight = FontWeight.SemiBold,
                fontSize = 16.sp,
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                "$"+product.actualPrice,
                fontWeight = FontWeight.SemiBold,
                fontSize = 20.sp,
            )
            Spacer(modifier = Modifier.weight(1f))
            IconButton(
                onClick = {
                    isFavorite = !isFavorite
                }
            ) {
                Icon(imageVector = if (isFavorite)Icons.Default.Favorite else Icons.Default.FavoriteBorder, contentDescription = "Favorite Icon")
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {
                AppUtil.addToCart(context, productId)
            },
            modifier = Modifier.fillMaxWidth().height(50.dp)
        ) {
            Text("Add to Cart", fontSize = 16.sp)
        }
        Spacer(modifier = Modifier.height(20.dp))

        Text(
            "Product description : ",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(product.description)
        Spacer(modifier = Modifier.height(20.dp))


        if (product.otherDetails.isNotEmpty()){
            Text(
                "Other Product details :",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
            product.otherDetails.forEach { (key, value)->
                Row {
                    Text("$key ", fontWeight = FontWeight.Bold)
                    Text(value)
                }
            }
        }

    }
}