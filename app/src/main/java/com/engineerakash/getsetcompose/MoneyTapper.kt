package com.engineerakash.getsetcompose

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat.getString
import com.engineerakash.getsetcompose.MoneyTapper.MoneyTapper
import com.engineerakash.getsetcompose.ui.theme.GetSetComposeTheme
import kotlin.math.roundToInt

object MoneyTapper {

    @Composable
    fun MoneyScreen() {
        var existingMoney by rememberSaveable { mutableIntStateOf(0) }

        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            MoneyTapper(modifier = Modifier.padding(innerPadding), existingMoney, onTap = {
                existingMoney++
            })
        }
    }

    @Composable
    fun MoneyTapper(modifier: Modifier = Modifier, existingMoney: Int, onTap: () -> Unit = {}) {

        Column(
            modifier = modifier
                .fillMaxSize()
                .background(Color(0xFF568F87)),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "$${existingMoney}",
                modifier = Modifier.padding(16.dp),
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 22.sp
            )

            Spacer(modifier = Modifier.padding(30.dp))

            Box(
                modifier = Modifier
                    .shadow(10.dp, shape = CircleShape)
                    .size(120.dp)
                    .clip(CircleShape)
                    .background(Color.White)
                    .clickable(enabled = true, onClick = onTap),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = getString(LocalContext.current, R.string.tap),
                    color = Color(0xFF223936),
                    fontWeight = FontWeight.Medium,
                    fontSize = 20.sp
                )
            }
        }
    }
}

@Preview
@Composable
fun DefaultPreview() {
    GetSetComposeTheme {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            MoneyTapper(modifier = Modifier.padding(innerPadding), 0)
        }
    }
}
