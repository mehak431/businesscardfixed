package com.example.businesscardfixed

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.businesscardfixed.ui.theme.BusinessCardfixedTheme

private val AccentGreen = Color(0xFF3DDC84)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            BusinessCardfixedTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { padding ->
                    BusinessCardScreen(
                        fullName = stringResource(R.string.full_name),
                        roleTitle = stringResource(R.string.title),
                        phoneText = stringResource(R.string.phone),
                        shareText = stringResource(R.string.share),
                        emailText = stringResource(R.string.email),
                        modifier = Modifier.padding(padding)
                    )
                }
            }
        }
    }
}

@Composable
private fun BusinessCardScreen(
    fullName: String,
    roleTitle: String,
    phoneText: String,
    shareText: String,
    emailText: String,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        ProfileBlock(
            name = fullName,
            title = roleTitle,
            modifier = Modifier.align(Alignment.Center)
        )

        ContactBlock(
            phone = phoneText,
            share = shareText,
            email = emailText,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
        )
    }
}

@Composable
private fun ProfileBlock(
    name: String,
    title: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(R.drawable.android_logo),
            contentDescription = "Android logo",
            modifier = Modifier.size(100.dp)
        )

        Text(
            text = name,
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = title,
            fontSize = 16.sp,
            color = AccentGreen
        )
    }
}

@Composable
private fun ContactBlock(
    phone: String,
    share: String,
    email: String,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        InfoLine(icon = Icons.Filled.Phone, value = phone)
        InfoLine(icon = Icons.Filled.Share, value = share)
        InfoLine(icon = Icons.Filled.Email, value = email)
    }
}

@Composable
private fun InfoLine(
    icon: ImageVector,
    value: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,

    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = AccentGreen,
            modifier = Modifier.padding(end = 16.dp)
        )
        Text(text = value)
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewBusinessCard() {
    BusinessCardfixedTheme {

    }
}
