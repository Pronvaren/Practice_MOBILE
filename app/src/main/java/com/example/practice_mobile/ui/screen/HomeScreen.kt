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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.practice_mobile.R
import com.example.practice_mobile.ui.CatalogViewModel
import com.example.practice_mobile.ui.HideSystemBars
import com.example.practice_mobile.ui.Product

// СОЗДАНИЕ ДОМАШНЕГО ЭКРАНА, Артем Щедрин, 17.02.25
@Composable
fun HomeScreen(
    onOutdoorClick: () -> Unit,
    onProfileClick: () -> Unit,
    onFavClick: () -> Unit
) {
    HideSystemBars()
    var selectedItem by remember { mutableStateOf(BottomItem.Home) }
    val scrollState = rememberScrollState()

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
            BottomBar(
                selected = selectedItem,
                onItemClick = { item ->
                    selectedItem = item
                },
                onCenterClick = {},
                onProfileClick = onProfileClick,
                onFavClick = onFavClick
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
                .verticalScroll(scrollState)
        ) {
            Spacer(Modifier.height(10.dp))
            TopBar()
            Spacer(Modifier.height(10.dp))
            SearchRow()
            Spacer(Modifier.height(20.dp))
            CategoriesRow(
                onOutdoorClick = onOutdoorClick
            )
            Spacer(Modifier.height(20.dp))
            PopularSection(products = products)
            Spacer(Modifier.height(20.dp))
            PromoSection()
            Spacer(Modifier.height(5.dp))
            BuyButton()
        }

    }
}

// СОЗДАНИЕ ШАПКИ, Артем Щедрин, 17.02.25
@Composable
fun TopBar() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        IconButton(
            onClick = {},
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_menu),
                contentDescription = "Меню",
                modifier = Modifier
                    .size(28.dp)
            )
        }
        Text(
            text = "Главная",
            style = MaterialTheme.typography.titleLarge,
            fontSize = 32.sp
        )
        IconButton(
            onClick = {},
            modifier = Modifier
                .size(44.dp)
                .background(Color.White, shape = RoundedCornerShape(50.dp))
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_profile),
                contentDescription = "Профиль",
            )
        }
    }
}

// СОЗДАНИЕ СТРОКИ ПОИСКА, Артем Щедрин, 17.02.25
@Composable
fun SearchRow() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        OutlinedTextField(
            value = "",
            onValueChange = { },
            modifier = Modifier
                .weight(1f)
                .height(52.dp),
            placeholder = { Text("Поиск", color = Color.Gray,) },
            leadingIcon = {
                IconButton(
                    onClick = {},
                    modifier = Modifier
                        .size(24.dp)
                        .background(Color.White, shape = RoundedCornerShape(50.dp))
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_search),
                        contentDescription = "Поиск",
                    )
                }
            },
            shape = RoundedCornerShape(16.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White
            )
        )

        Spacer(Modifier.width(12.dp))

        IconButton(
            onClick = {},
            modifier = Modifier
                .size(52.dp)
                .background(Color(0xFF48B2E7), shape = RoundedCornerShape(50.dp))
        ) {
            Icon(
                painter = painterResource(R.drawable.filtr),
                contentDescription = "Фильтр",
                tint = Color.White
            )
        }
    }
}

// СОЗДАНИЕ КАТЕГОРИЙ, Артем Щедрин, 17.02.25
@Composable
fun CategoriesRow(
    onOutdoorClick: () -> Unit
) {
    var selected by remember { mutableStateOf("Все") }

    Column {
        Text("Категории", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(16.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            CategoryChip("Все", selected == "Все") {
                selected = "Все"
            }
            CategoryChip("Outdoor", selected == "Outdoor") {
                selected = "Outdoor"
                onOutdoorClick()          // навигация на каталог
            }
            CategoryChip("Tennis", selected == "Tennis") {
                selected = "Tennis"
            }
        }
    }
}

@Composable
fun CategoryChip(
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

// СОЗДАНИЕ ВКЛАДКИ ПОПУЛЯРНОЕ И ТОВАРЫ, Артем Щедрин, 17.02.25
@Composable
fun PopularSection(
    products: List<Product>,
    viewModel: CatalogViewModel = viewModel()
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("Популярное", style = MaterialTheme.typography.titleMedium)
        Text("Все", color = Color(0xFF48B2E7), fontSize = 14.sp)
    }

    Spacer(Modifier.height(12.dp))

    LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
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

@Composable
fun ProductCard(
    product: Product,
    viewModel: CatalogViewModel = viewModel(),
    onClick: () -> Unit
) {
    // Проверяем, есть ли продукт в избранном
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
            // Кнопка "сердечко"
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Start
            ) {
                IconButton(
                    onClick = {
                        if (isFavorite) viewModel.favorites.remove(product)
                        else viewModel.favorites.add(product)
                        isFavorite = !isFavorite
                    },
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

            // Картинка продукта
            Image(
                painter = painterResource(product.imageRes),
                contentDescription = product.name,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(90.dp),
                contentScale = ContentScale.Fit
            )

            Spacer(Modifier.height(8.dp))

            // Надписи с информацией о продукте
            Text(
                text = "BEST SELLER",
                color = Color(0xFF48B2E7),
                fontSize = 12.sp
            )
            Text(
                text = product.name,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = product.price,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Medium
            )
        }

        // Кнопка "добавить в корзину"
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

// СОЗДАНИЕ ВКЛАДКИ АКЦИИ, Артем Щедрин, 17.02.25
@Composable
fun PromoSection() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("Акции", style = MaterialTheme.typography.titleMedium)
        Text("Все", color = Color(0xFF48B2E7), fontSize = 14.sp)
    }

    Spacer(Modifier.height(5.dp))

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(120.dp)
            .clip(RoundedCornerShape(24.dp))
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(R.drawable.shoe_promo),
            contentDescription = "Акция",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
    }
}

// СОЗДАНИЕ КНОПКИ ПОКУПКИ, Артем Щедрин, 18.02.25
@Composable
fun BuyButton() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center
    ) {
        IconButton(
            onClick = { /* ... */ },
            modifier = Modifier
                .size(56.dp)
                .background(Color(0xFF48B2E7), CircleShape)
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_profile),
                contentDescription = "Профиль",
                tint = Color.White,
                modifier = Modifier.size(28.dp)
            )
        }
    }
}

// СОЗДАНИЕ НИЖНЕГО МЕНЮ, Артем Щедрин, 18.02.25
@Composable
fun BottomBar(
    selected: BottomItem,
    onItemClick: (BottomItem) -> Unit,
    onCenterClick: () -> Unit,
    onProfileClick: () -> Unit,
    onFavClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(80.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter)
                .background(Color.White),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            BottomIcon(
                icon = R.drawable.ic_home,
                selected = selected == BottomItem.Home
            ) { onItemClick(BottomItem.Home) }

            BottomIcon(
                icon = R.drawable.ic_heart,
                selected = selected == BottomItem.Favorite
            ) {
                onItemClick(BottomItem.Favorite)
                onFavClick()
            }

            BottomIcon(
                icon = R.drawable.ic_bell,
                selected = selected == BottomItem.Notifications
            ) { onItemClick(BottomItem.Notifications) }

            BottomIcon(
                icon = R.drawable.ic_user,
                selected = selected == BottomItem.Profile
            ) { onItemClick(BottomItem.Profile)
                onProfileClick()
            }
        }
    }
}

enum class BottomItem { Home, Favorite, Notifications, Profile }

@Composable
fun BottomIcon(
    icon: Int,
    selected: Boolean,
    onClick: () -> Unit
) {
    IconButton(onClick = onClick) {
        Icon(
            painter = painterResource(icon),
            contentDescription = null,
            tint = if (selected) Color(0xFF48B2E7) else Color(0xFF8C8C8C),
            modifier = Modifier.size(24.dp)
        )
    }
}





