package com.example.firstcomposeapp

import android.icu.lang.UCharacter.toUpperCase
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.firstcomposeapp.ui.theme.FirstComposeAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FirstComposeAppTheme {
                ContactWithPhoto()
            }
        }
    }
}

@Composable
fun Contact(contact: Contact) {
    var username by remember { mutableStateOf("${contact.name} ${contact.surname.orEmpty()}") }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(vertical = 48.dp),
        horizontalAlignment = Alignment.CenterHorizontally

    ) {
        if (contact.imageRes != null) {
            Image(
                painter = painterResource(id = contact.imageRes),
                contentDescription = null,
                modifier = Modifier.size(60.dp)
            )
        } else {
            Box(contentAlignment = Alignment.Center)
            {
                Icon(
                    painter = painterResource(id = R.drawable.circle),
                    contentDescription = null,
                    tint = Color.LightGray
                )
                Text(
                    text = initials(contact.name, contact.familyName)
                )
            }
        }
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(top = 20.dp)
        ) {
            Text(
                style = MaterialTheme.typography.titleMedium,
                text = username
            )
            Row {
                Text(
                    style = MaterialTheme.typography.titleLarge,
                    text = contact.familyName
                )
                if (contact.isFavorite) {
                    Image(
                        modifier = Modifier
                            .padding(start = 16.dp)
                            .align(Alignment.CenterVertically),
                        painter = painterResource(id = android.R.drawable.star_big_on),
                        contentDescription = null
                    )
                }
            }
        }
        Column {
            InfoRow(contact.phone, contact.address, contact.email)
        }
    }
}

@Composable
fun InfoRow(phone: String, address: String, email: String?) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(top = 20.dp)
    ) {
        Box(modifier = Modifier.weight(1F), contentAlignment = Alignment.CenterEnd) {
            Text(
                text = stringResource(R.string.phone),
                style = TextStyle(
                    fontSize = 16.sp,
                    fontStyle = FontStyle.Italic
                )
            )
        }
        Box(
            modifier = Modifier
                .weight(1F)
                .padding(start = 8.dp),
            contentAlignment = Alignment.CenterStart
        ) {
            Text(
                text = phone,
                style = TextStyle(
                    fontSize = 16.sp,
                    fontStyle = FontStyle.Italic
                )
            )
        }
    }

    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .padding(top = 20.dp)
    ) {
        Box(modifier = Modifier.weight(1F), contentAlignment = Alignment.CenterEnd) {
            Text(
                text = stringResource(R.string.address),
                style = TextStyle(
                    fontSize = 16.sp,
                    fontStyle = FontStyle.Italic
                )
            )
        }
        Box(
            modifier = Modifier
                .weight(1F)
                .padding(start = 8.dp),
            contentAlignment = Alignment.CenterStart
        ) {
            Text(
                text = address,
                style = TextStyle(
                    fontSize = 16.sp,
                    fontStyle = FontStyle.Italic
                )
            )
        }
    }
    if (email?.isNotEmpty() == true) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(top = 20.dp)
        ) {
            Box(modifier = Modifier.weight(1F), contentAlignment = Alignment.CenterEnd) {
                Text(
                    text = stringResource(R.string.email),
                    style = TextStyle(
                        fontSize = 16.sp,
                        fontStyle = FontStyle.Italic
                    )
                )
            }
            Box(
                modifier = Modifier
                    .weight(1F)
                    .padding(start = 8.dp),
                contentAlignment = Alignment.CenterStart
            ) {
                Text(
                    text = email,
                    style = TextStyle(
                        fontSize = 16.sp,
                        fontStyle = FontStyle.Italic
                    )
                )
            }
        }
    }
}

fun initials(name: String, familyName: String): String {
    return "${toUpperCase(name.take(1))}${toUpperCase(familyName.take(1))}"
}

@Composable
fun ContactWithPhoto() {
    Contact(
        contact = Contact(
            name = "Василий",
            familyName = "Кузякин",
            imageRes = R.drawable.ic_logo,
            phone = "---",
            address = "Ивановская область, дер. Крутово, д.4",
        )
    )
}

@Composable
fun ContactWithoutPhoto() {
    Contact(
        contact = Contact(
            name = "Евгений",
            surname = "Андреевич",
            familyName = "Лукашин",
            isFavorite = true,
            phone = "---",
            address = "г. Москва, 3-я улица Строителей, д. 25, кв. 12",
            email = "ELukashin@practicum.ru"
        )
    )
}

@Preview(
    name = "ProfileWithoutPhotoPreview", showSystemUi = true,
    device = "spec:parent=pixel,navigation=buttons", showBackground = false,
)

@Composable
fun ContactWithoutPhotoPreview() {
    ContactWithPhoto()
}

@Preview(
    name = "ProfileWithPhotoPreview", showSystemUi = true,
    device = "spec:parent=pixel,navigation=buttons", showBackground = false,
)

@Composable
fun ContactWithPhotoPreview() {
    ContactWithoutPhoto()
}