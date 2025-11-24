package com.example.nsda_one

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.rememberAsyncImagePainter

import com.example.nsda_one.product.ProductViewmodel

@Preview(showSystemUi = true)
@Composable
fun ProductScreen(
    productViewmodel: ProductViewmodel = viewModel(),
    modifier: Modifier = Modifier
) {

    val products by productViewmodel.products
    val isLoading by productViewmodel.isLoading
    val error by productViewmodel.error

    Column(modifier = Modifier.fillMaxSize()) {

        Text(
            "Products",
            modifier = Modifier
                .padding(vertical = 25.dp)
                .fillMaxWidth(),
            textAlign = TextAlign.Center,
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold
        )

        if (isLoading) {
            CircularProgressIndicator(modifier = Modifier.align(Alignment.CenterHorizontally))
        } else if (!error.isNullOrEmpty()) {
            Text(
                "Error: $error",
                color = Color.Red,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
        } else {
            LazyColumn {
                items(products) { item ->
                    ProductCard(item.image, item.title, item.price)
                }
            }
        }
    }
}


@Composable
fun ProductCard(img: String, title: String, price: Double){
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = rememberAsyncImagePainter(
                model = img,
                placeholder = painterResource(R.drawable.ic_launcher_background),
            ),
            contentDescription = null,
            modifier = Modifier
                .size(80.dp)
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp),
        ) {
            Text(
                title,
                fontSize = 20.sp,
                maxLines = 2,
                fontWeight = FontWeight.Bold
            )
            Text("$${price}")
        }
    }
}

