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
fun FavoriteScreen(
    onProfileClick: () -> Unit,
    onFavClick: () -> Unit,
    onBackClick: () -> Unit
) {
    HideSystemBars()

    val viewModel: CatalogViewModel = viewModel()

    var selectedItem by remember { mutableStateOf(BottomItem.Home) }

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = Modifier.padding(16.dp)
    ) {

        items(viewModel.favorites.size) { index ->
            val product = viewModel.favorites[index]
            ProductCard2(product)
        }
    }

    Scaffold(
        bottomBar = {
            BottomBar(
                selected = selectedItem,
                onItemClick = { item -> selectedItem = item },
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
        ) {
            Spacer(Modifier.height(10.dp))
            TopBar2(onBackClick = onBackClick)
            Spacer(Modifier.height(20.dp))
            PopularSection2()
            Spacer(Modifier.height(5.dp))
            BuyButton3()
        }
    }
}

// СОЗДАНИЕ ШАПКИ, Артем Щедрин, 17.02.25
@Composable
fun TopBar2(
    onBackClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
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
            text = "Избранное",
            style = MaterialTheme.typography.titleLarge,
            fontSize = 16.sp
        )
        IconButton(
            onClick = {},
            modifier = Modifier
                .size(44.dp)
                .background(Color.White, shape = RoundedCornerShape(50.dp))
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_izb),
                contentDescription = "Профиль",
                tint = Color.Unspecified
            )
        }
    }
}

@Composable
fun PopularSection2(
    viewModel: CatalogViewModel = viewModel()
) {
    LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
        items(viewModel.favorites.size) { index ->
            val product = viewModel.favorites[index]
            ProductCard2(
                product = product,
                onClick = {}
            )
        }
    }
}


@Composable
fun ProductCard2(
    product: Product,
    viewModel: CatalogViewModel = viewModel(),
    onClick: () -> Unit = {}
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

            Image(
                painter = painterResource(product.imageRes),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(90.dp),
                contentScale = ContentScale.Fit
            )

            Spacer(Modifier.height(8.dp))

            Text("BEST SELLER", color = Color(0xFF48B2E7), fontSize = 12.sp)
            Text(product.name, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.height(4.dp))
            Text(product.price, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
        }
    }
}

@Composable
fun BuyButton3() {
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
fun BottomBar3(
    selected: BottomItem,
    onItemClick: (BottomItem) -> Unit,
    onCenterClick: () -> Unit,
    onProfileClick: () -> Unit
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
            BottomIcon3(
                icon = R.drawable.ic_home,
                selected = selected == BottomItem.Home
            ) { onItemClick(BottomItem.Home) }

            BottomIcon3(
                icon = R.drawable.ic_heart,
                selected = selected == BottomItem.Favorite
            ) { onItemClick(BottomItem.Favorite) }

            BottomIcon3(
                icon = R.drawable.ic_bell,
                selected = selected == BottomItem.Notifications
            ) { onItemClick(BottomItem.Notifications) }

            BottomIcon3(
                icon = R.drawable.ic_user,
                selected = selected == BottomItem.Profile
            ) { onItemClick(BottomItem.Profile)
                onProfileClick()
            }
        }
    }
}

enum class BottomItem3 { Home, Favorite, Notifications, Profile }

@Composable
fun BottomIcon3(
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
