package com.example.lemonade

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.lemonade.ui.theme.LemonadeTheme
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LemonadeTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    LemonadeApp()
                }
            }
        }
    }
}

@Composable
fun LemonadeApp() {

    var step by remember { mutableIntStateOf(1) }
    var squeezeCount by remember { mutableIntStateOf(0) }
    var squeezeRequired by remember { mutableIntStateOf(0) }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        when (step) {

            1 -> {
                LemonImageAndText(
                    image = R.drawable.lemon_tree,
                    contentDescription = R.string.lemon_tree_content_description,
                    text = R.string.lemon_tree_label
                ) {
                    step = 2
                    squeezeRequired = Random.nextInt(2, 5)
                    squeezeCount = 0
                }
            }

            2 -> {
                LemonImageAndText(
                    image = R.drawable.lemon_squeeze,
                    contentDescription = R.string.lemon_content_description,
                    text = R.string.lemon_squeeze_label
                ) {
                    squeezeCount++
                    if (squeezeCount >= squeezeRequired) {
                        step = 3
                    }
                }
            }

            3 -> {
                LemonImageAndText(
                    image = R.drawable.lemon_drink,
                    contentDescription = R.string.lemonade_content_description,
                    text = R.string.lemonade_label
                ) {
                    step = 4
                }
            }

            4 -> {
                LemonImageAndText(
                    image = R.drawable.lemon_restart,
                    contentDescription = R.string.empty_glass_content_description,
                    text = R.string.empty_glass_label
                ) {
                    step = 1
                }
            }
        }
    }
}

@Composable
fun LemonImageAndText(
    image: Int,
    contentDescription: Int,
    text: Int,
    onClick: () -> Unit
) {
    Image(
        painter = painterResource(image),
        contentDescription = stringResource(contentDescription),
        modifier = Modifier
            .wrapContentSize()
            .clickable { onClick() }
    )

    Spacer(modifier = Modifier.height(16.dp))

    Text(text = stringResource(text))
}