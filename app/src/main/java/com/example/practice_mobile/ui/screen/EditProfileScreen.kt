package com.example.practice_mobile.ui.screen

import android.Manifest
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import com.example.practice_mobile.R
import com.example.practice_mobile.ui.HideSystemBars
import com.example.practice_mobile.ui.ProfileUiState

// СОЗДАНИЕ ЭКРАНА ПРОФИЛЯ, Артем Щедрин, 18.02.25
@Composable
fun EditProfileScreen(
    state: ProfileUiState,
    onSave: (ProfileUiState) -> Unit
) {

    HideSystemBars()

    var selectedItem by remember { mutableStateOf(BottomItem.Profile) }

    var firstName by remember { mutableStateOf(state.firstName) }
    var lastName by remember { mutableStateOf(state.lastName) }
    var address by remember { mutableStateOf(state.address) }
    var phone by remember { mutableStateOf(state.phone) }
    var photo by remember { mutableStateOf(state.photo) }
    val scrollState = rememberScrollState()

    val context = LocalContext.current

    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicturePreview()
    ) { bitmap ->
        if (bitmap != null) {
            photo = bitmap
        }
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            cameraLauncher.launch(null)
        } else {
            Toast.makeText(context, "Нет доступа к камере", Toast.LENGTH_SHORT).show()
        }
    }

    Scaffold (
        bottomBar = {
            BottomBar2(
                selected = selectedItem,
                onItemClick = { item ->
                    selectedItem = item
                },
                onCenterClick = {}
            )
        }
    ){ innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 24.dp)
                .verticalScroll(scrollState)
        ) {

            Spacer(Modifier.height(16.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
            ) {

                Text(
                    text = "Профиль",
                    style = MaterialTheme.typography.titleMedium,
                    fontSize = 16.sp
                )
            }

            Spacer(Modifier.height(24.dp))

            // Аватар + имя
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                if (photo != null) {
                    Image(
                        bitmap = photo!!.asImageBitmap(),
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
                    text = "Имя Фамилия",
                    fontSize = 20.sp,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(Modifier.height(4.dp))

                Text(
                    text = "Изменить фото профиля",
                    color = Color(0xFF48B2E7),
                    fontSize = 12.sp,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier
                        .clickable {
                            val granted = ContextCompat.checkSelfPermission(
                                context,
                                Manifest.permission.CAMERA
                            ) == PackageManager.PERMISSION_GRANTED

                            if (granted) {
                                cameraLauncher.launch(null)
                            } else {
                                permissionLauncher.launch(Manifest.permission.CAMERA)
                            }
                        }
                        .padding(vertical = 4.dp)
                )

            }

            ProfileField2("Имя", firstName) { firstName = it }

            Spacer(Modifier.height(12.dp))

            ProfileField2(
                label = "Фамилия",
                value = lastName,
                onValueChange = { lastName = it }
            )

            Spacer(Modifier.height(22.dp))

            ProfileField2(
                label = "Адрес",
                value = address,
                onValueChange = { address = it }
            )
            Spacer(Modifier.height(12.dp))

            ProfileField2(
                label = "Телефон",
                value = phone,
                onValueChange = { phone = it }
            )

            Spacer(Modifier.height(12.dp))
            Button(
                onClick = {
                    onSave(
                        ProfileUiState(
                            firstName = firstName,
                            lastName = lastName,
                            address = address,
                            phone = phone,
                            photo = photo
                        )
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF48B2E7),
                    contentColor = Color.White
                )
            ) {
                Text(
                    text = "Сохранить",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.SemiBold
                )
            }

            Spacer(Modifier.height(30.dp))

            BuyButton2()
        }
    }
}

// СОЗДАНИЕ ПОЛЕЙ, Артем Щедрин, 18.02.25
@Composable
fun ProfileField2(
    label: String,
    value: String,
    onValueChange: (String) -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = Color.Gray
        )
        Spacer(Modifier.height(4.dp))

        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            singleLine = true,
            shape = RoundedCornerShape(16.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = Color(0xFFF5F6FA),
                unfocusedContainerColor = Color(0xFFF5F6FA),
                disabledContainerColor = Color(0xFFF5F6FA),
                focusedBorderColor = Color.Transparent,
                unfocusedBorderColor = Color.Transparent,
                disabledBorderColor = Color.Transparent,
                cursorColor = Color.Black,
                focusedTextColor = Color.Black,
                unfocusedTextColor = Color.Black
            )
        )
    }
}


// СОЗДАНИЕ КНОПКИ ПОКУПКИ, Артем Щедрин, 18.02.25
@Composable
fun BuyButton2() {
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
fun BottomBar2(
    selected: BottomItem,
    onItemClick: (BottomItem) -> Unit,
    onCenterClick: () -> Unit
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
            ) { onItemClick(BottomItem.Favorite) }

            BottomIcon(
                icon = R.drawable.ic_bell,
                selected = selected == BottomItem.Notifications
            ) { onItemClick(BottomItem.Notifications) }

            BottomIcon(
                icon = R.drawable.ic_user,
                selected = selected == BottomItem.Profile
            ) { onItemClick(BottomItem.Profile) }
        }
    }
}

enum class BottomItem2 { Home, Favorite, Notifications, Profile }

@Composable
fun BottomIcon2(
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