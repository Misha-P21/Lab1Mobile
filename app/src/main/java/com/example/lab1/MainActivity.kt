package com.example.lab1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.lab1.ui.theme.Lab1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lab1Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = colorResource(id = R.color.soft_green_light)
                ) {
                    BusinessCard()
                }
            }
        }
    }
}

@Composable
fun BusinessCard() {
    // Включаем поддержку вертикальной прокрутки для адаптивности
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .safeDrawingPadding()
            .padding(dimensionResource(id = R.dimen.padding_standard)),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Блок профиля
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Image(
                painter = painterResource(id = R.drawable.my_photo),
                contentDescription = null,
                modifier = Modifier
                    .size(dimensionResource(id = R.dimen.logo_size))
                    .clip(CircleShape),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(dimensionResource(id = R.dimen.spacer_height)))

            Text(
                text = stringResource(id = R.string.full_name),
                fontSize = dimensionResource(id = R.dimen.font_name_size).value.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = stringResource(id = R.string.title),
                fontSize = dimensionResource(id = R.dimen.font_title_size).value.sp,
                color = colorResource(id = R.color.soft_green)
            )

            Text(
                text = stringResource(id = R.string.group),
                fontSize = dimensionResource(id = R.dimen.font_main_size).value.sp,
                color = colorResource(id = R.color.gray_text)
            )
        }

        // Отступ между блоками из dimens
        Spacer(modifier = Modifier.height(dimensionResource(id = R.dimen.section_spacing)))

        // Блок контактов
        Column(
            modifier = Modifier.width(IntrinsicSize.Max),
            verticalArrangement = Arrangement.spacedBy(dimensionResource(id = R.dimen.contact_spacing))
        ) {
            ContactRow(
                icon = Icons.Rounded.Email,
                text = stringResource(id = R.string.email)
            )
        }
    }
}

@Composable
fun ContactRow(icon: ImageVector, text: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = colorResource(id = R.color.soft_green),
            modifier = Modifier.size(dimensionResource(id = R.dimen.icon_size))
        )
        Spacer(modifier = Modifier.width(dimensionResource(id = R.dimen.padding_standard)))
        Text(
            text = text,
            fontSize = dimensionResource(id = R.dimen.font_main_size).value.sp
        )
    }
}