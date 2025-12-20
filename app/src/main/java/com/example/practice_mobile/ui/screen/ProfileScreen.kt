package com.example.practice_mobile.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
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
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.practice_mobile.R
import com.example.practice_mobile.ui.HideSystemBars
import com.example.practice_mobile.ui.ProfileUiState

// СОЗДАНИЕ ЭКРАНА ПРОФИЛЯ, Артем Щедрин, 18.02.25
@Composable
fun ProfileScreen(
    state: ProfileUiState,
    onEditClick: () -> Unit,
    onHomeClick: () -> Unit
) {
    HideSystemBars()

    var selectedItem by remember { mutableStateOf(BottomItem.Profile) }
    val scrollState = rememberScrollState()

    Scaffold(
        bottomBar = {
            BottomBar1(
                selected = selectedItem,
                onItemClick = { item -> selectedItem = item },
                onCenterClick = {},
                onHomeClick = onHomeClick
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 24.dp)
                .verticalScroll(scrollState)
        ) {

            Spacer(Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                IconButton(onClick = { /* меню */ }) {
                    Icon(
                        painter = painterResource(R.drawable.ic_menu),
                        contentDescription = "Меню",
                        modifier = Modifier.size(28.dp)
                    )
                }

                Text(
                    text = "Профиль",
                    style = MaterialTheme.typography.titleMedium,
                    fontSize = 16.sp
                )

                IconButton(
                    onClick = onEditClick,
                    modifier = Modifier
                        .size(25.dp)
                        .background(Color(0xFF48B2E7), shape = RoundedCornerShape(50.dp))
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_edit),
                        contentDescription = "Редактировать",
                        tint = Color.White
                    )
                }
            }

            Spacer(Modifier.height(24.dp))

            // Аватар + имя
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                if (state.photo != null) {
                    Image(
                        bitmap = state.photo.asImageBitmap(),
                        contentDescription = "Фото профиля",
                        modifier = Modifier
                            .size(96.dp)
                            .clip(CircleShape),
                        contentScale = ContentScale.Crop
                    )
                } else {
                    Image(
                        painter = painterResource(R.drawable.ic_profile_photo),
                        contentDescription = "Фото профиля",
                        modifier = Modifier
                            .size(96.dp)
                            .clip(CircleShape),
                        contentScale = ContentScale.Crop
                    )
                }

                Spacer(Modifier.height(12.dp))

                Text(
                    text = "${state.firstName} ${state.lastName}",
                    fontSize = 20.sp,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
            }

            Spacer(Modifier.height(24.dp))
            BarcodeBlock()
            Spacer(Modifier.height(24.dp))

            ProfileField(label = "Имя", value = state.firstName)
            Spacer(Modifier.height(12.dp))

            ProfileField(label = "Фамилия", value = state.lastName)
            Spacer(Modifier.height(12.dp))

            ProfileField(label = "Адрес", value = state.address)
            Spacer(Modifier.height(12.dp))

            ProfileField(label = "Телефон", value = state.phone)
            Spacer(Modifier.height(12.dp))

            BuyButton1()
        }
    }
}


// СОЗДАНИЕ ШТРИХКОДА, Артем Щедрин, 18.02.25
@Composable
fun BarcodeBlock() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(Color(0xFFF5F6FA))
            .padding(horizontal = 8.dp),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(R.drawable.ic_barcode),
            contentDescription = "Штрих-код",
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 60.dp)
                .background(Color.White),
            contentScale = ContentScale.FillWidth
        )

    }
}

// СОЗДАНИЕ ПОЛЕЙ, Артем Щедрин, 18.02.25
@Composable
fun ProfileField(
    label: String,
    value: String
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = Color.Gray
        )
        Spacer(Modifier.height(4.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(Color(0xFFF5F6FA))
                .padding(horizontal = 16.dp),
            contentAlignment = Alignment.CenterStart
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.bodyMedium,
                color = Color.Black
            )
        }
    }
}

// СОЗДАНИЕ КНОПКИ ПОКУПКИ, Артем Щедрин, 18.02.25
@Composable
fun BuyButton1() {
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
fun BottomBar1(
    selected: BottomItem,
    onItemClick: (BottomItem) -> Unit,
    onCenterClick: () -> Unit,
    onHomeClick: () -> Unit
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
            BottomIcon1(
                icon = R.drawable.ic_home,
                selected = selected == BottomItem.Home
            ) { onItemClick(BottomItem.Home)
                onHomeClick()
            }

            BottomIcon1(
                icon = R.drawable.ic_heart,
                selected = selected == BottomItem.Favorite
            ) { onItemClick(BottomItem.Favorite) }

            BottomIcon1(
                icon = R.drawable.ic_bell,
                selected = selected == BottomItem.Notifications,

            ) { onItemClick(BottomItem.Notifications) }

            BottomIcon1(
                icon = R.drawable.ic_user,
                selected = selected == BottomItem.Profile
            ) { onItemClick(BottomItem.Profile) }
        }
    }
}

enum class BottomItem1 { Home, Favorite, Notifications, Profile }

@Composable
fun BottomIcon1(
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



