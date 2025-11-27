package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                app()
            }
        }
    }
}

@Composable
fun app() {
    var name by remember { mutableStateOf(TextFieldValue("Jasleen Kaur")) }
    var registrationNo by remember { mutableStateOf(TextFieldValue("12303880")) }
    var mealPlanType by remember { mutableStateOf(TextFieldValue("Daily/Weekly/Monthly")) }
    var amt by remember { mutableStateOf(TextFieldValue("")) }
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier.fillMaxHeight().fillMaxWidth()
    ) {

        Image(
            painterResource(R.drawable.profilepicture),
            "Profile Picture",
            modifier = Modifier
                .height(140.dp)
                .width(140.dp)
                .clip(shape = CircleShape),
            contentScale = ContentScale.Crop
        )
        Spacer(
            modifier = Modifier.padding(top = 20.dp)
        )
        Text(
            "Name",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(vertical = 10.dp)
        )
        Spacer(
            modifier = Modifier.padding(top = 10.dp)
        )
        OutlinedTextField(
            value = name,
            onValueChange = {}
        )
        Spacer(
            modifier = Modifier.padding(top = 10.dp)
        )
        Text(
            "Registration No. ",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(vertical = 10.dp)
        )
        Spacer(
            modifier = Modifier.padding(top = 10.dp)
        )
        OutlinedTextField(
            value = registrationNo,
            onValueChange = {}
        )
        Spacer(
            modifier = Modifier.padding(top = 10.dp)
        )
        Text(
            "Meal Plan Type",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(vertical = 10.dp)
        )
        Spacer(
            modifier = Modifier.padding(top = 10.dp)
        )
        OutlinedTextField(
            value = mealPlanType,
            onValueChange = {}
        )
        Spacer(
            modifier = Modifier.padding(top = 10.dp)
        )
        Text(
            "Amount",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(vertical = 10.dp)
        )
        Spacer(
            modifier = Modifier.padding(top = 10.dp)
        )
        OutlinedTextField(
            value = amt,
            onValueChange = {amt = it}
        )
        Spacer(
            modifier = Modifier.padding(top = 10.dp)
        )
        Button(
            onClick = { println(amt.text) },
            modifier = Modifier.width(300.dp).height(40.dp)
        ) {
            Text("Get Meal Pass")
        }
    }
}

@Preview(name = "Mess Planner Preview", showBackground = true)
@Composable
fun MessPlanPreview() {
    MyApplicationTheme {
        app()
    }
}