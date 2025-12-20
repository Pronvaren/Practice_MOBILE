package com.example.practice_mobile.ui.screen

import android.R.attr.onClick
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.practice_mobile.R
import com.example.practice_mobile.ui.CatalogViewModel
import com.example.practice_mobile.ui.HideSystemBars
import com.example.practice_mobile.ui.Product

// СОЗДАНИЕ ДОМАШНЕГО ЭКРАНА, Артем Щедрин, 17.02.25
@Composable
fun CatalogScreen(
    onAllClick: () -> Unit,
    onBackClick: () -> Unit
) {
    HideSystemBars()
    var selectedItem by remember { mutableStateOf(BottomItem.Home) }

    val products = listOf(
        Product(1, "PUMA CA Pro Classic", "₽13,999", R.drawable.shoe_blue),
        Product(2, "STREETBEAT Plimsoll Retro", "₽8,499", R.drawable.shoe_blue),
        Product(3, "STREETBEAT Wave", "₽4,899", R.drawable.shoe_blue),
        Product(4, "Adidas Niteball", "₽19,499", R.drawable.shoe_blue),
        Product(5, "PUMA Velophasis Phased", "₽16,999", R.drawable.shoe_blue),
        Product(6, "HUGO Leon Run", "₽19,999", R.drawable.shoe_blue),
        Product(7, "Adidas Ozmillen", "₽20,599", R.drawable.shoe_blue),
        Product(8, "HUGO Go1st", "₽21,999", R.drawable.shoe_blue),
        Product(9, "Reebok Floatzig 1", "₽14,999", R.drawable.shoe_blue),
        Product(10, "PUMA Orkid II", "₽14,999", R.drawable.shoe_blue),
        Product(11, "PUMA Blktop Rider", "₽13,999", R.drawable.shoe_blue),
        Product(12, "STREETBEAT Wave Runner", "₽4,899", R.drawable.shoe_blue),
        Product(13, "PUMA All-Pro Nitro", "₽14,499", R.drawable.shoe_blue),
        Product(14, "PUMA Genetics", "₽11,499", R.drawable.shoe_blue)
    )


    Scaffold(
        bottomBar = {
            BottomBar2(
                selected = selectedItem,
                onItemClick = { item -> selectedItem = item },
                onCenterClick = {}
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
        ) {
            Spacer(Modifier.height(10.dp))
            TopBar1(onBackClick = onBackClick)
            Spacer(Modifier.height(20.dp))
            CategoriesRow1(
                onAllClick = onAllClick
            )
            Spacer(Modifier.height(20.dp))
            PopularSection1(products = products)
        }
    }
}

// СОЗДАНИЕ ШАПКИ, Артем Щедрин, 19.02.25
@Composable
fun TopBar1(
    onBackClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        IconButton(
            onClick = { onBackClick() },
            modifier = Modifier.size(44.dp)
        ) {
            Icon(
                painter = painterResource(R.drawable.back),
                contentDescription = "Назад",
                tint = Color.Unspecified
            )
        }

        Text(
            text = "Outdoor",
            style = MaterialTheme.typography.titleLarge,
            fontSize = 32.sp,
            modifier = Modifier.weight(1f),
            textAlign = TextAlign.Center
        )
        Box(
            modifier = Modifier.size(44.dp)
        )
    }
}


// СОЗДАНИЕ КАТЕГОРИЙ, Артем Щедрин, 19.02.25
@Composable
fun CategoriesRow1(
    onAllClick: () -> Unit
) {
    var selected by remember { mutableStateOf("Outdoor") }

    Column {
        Text("Категории", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(16.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            CategoryChip("Все", selected == "Все") {
                selected = "Все"
                onAllClick()
            }
            CategoryChip("Outdoor", selected == "Outdoor") {
                selected = "Outdoor"
            }
            CategoryChip("Tennis", selected == "Tennis") {
                selected = "Tennis"
            }
        }
    }
}

@Composable
fun CategoryChip1(
    text: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .height(40.dp)
            .width(108.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(if (selected) Color(0xFF48B2E7) else Color.White)
            .clickable { onClick() }
            .padding(horizontal = 16.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = if (selected) Color.White else Color.Black,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}

// СОЗДАНИЕ ВКЛАДКИ ТОВАРЫ, Артем Щедрин, 19.02.25
@Composable
fun PopularSection1(
    products: List<Product>,
    viewModel: CatalogViewModel = viewModel()
) {
    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Популярное", style = MaterialTheme.typography.titleMedium)
            Text("Все", color = Color(0xFF48B2E7), fontSize = 14.sp)
        }

        Spacer(Modifier.height(12.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(products.size) { index ->
                val product = products[index]
                ProductCard1(
                    product = product,
                    viewModel = viewModel,
                    onClick = { /* открыть детали продукта */ }
                )
            }
        }
    }
}


@Composable
fun ProductCard1(
    product: Product,
    viewModel: CatalogViewModel = viewModel(),
    onClick: () -> Unit
) {
    var isFavorite by remember { mutableStateOf(viewModel.favorites.contains(product)) }

    Box(
        modifier = Modifier
            .width(170.dp)
            .clip(RoundedCornerShape(24.dp))
            .clickable { onClick() }
            .background(Color.White)
            .padding(12.dp)
    ) {
        Column {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Start
            ) {
                IconButton(
                    onClick = { isFavorite = !isFavorite },
                    modifier = Modifier
                        .background(Color.LightGray, shape = RoundedCornerShape(50.dp))
                        .height(28.dp)
                        .width(28.dp)
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_heart),
                        contentDescription = "Избранное",
                        tint = if (isFavorite) Color.Red else Color.Black,
                        modifier = Modifier
                            .height(16.dp)
                            .width(18.dp)
                    )
                }
            }

            Image(
                painter = painterResource(product.imageRes), // картинка из объекта
                contentDescription = product.name,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(90.dp),
                contentScale = ContentScale.Fit
            )

            Text(
                text = product.name, // название продукта из списка
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.SemiBold
            )

            Text(
                text = product.price, // цена из списка
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Medium
            )

        }

        Box(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .size(40.dp)
                .clip(
                    RoundedCornerShape(
                        topStart = 16.dp,
                        topEnd = 0.dp,
                        bottomEnd = 16.dp,
                        bottomStart = 0.dp
                    )
                )
                .background(Color(0xFF48B2E7))
                .clickable { /* добавить в корзину */ },
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_favorite_my),
                contentDescription = null,
                tint = Color.White
            )
        }
    }
}
