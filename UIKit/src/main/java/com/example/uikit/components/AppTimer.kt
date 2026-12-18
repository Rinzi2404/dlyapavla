package com.example.uikit.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.uikit.theme.Accent
import com.example.uikit.theme.Black
import com.example.uikit.theme.InputBackground
import com.example.uikit.theme.TextRegular
import com.example.uikit.theme.Title1ExtraBold
import com.example.uikit.theme.White
import kotlinx.coroutines.delay
import okhttp3.internal.format

@Composable
fun AppTimer(
    seconds: Int,
    modifier: Modifier = Modifier,
    isAccent: Boolean = true,
    onFinish: () -> Unit = {}
){
    var remaining by remember { mutableStateOf(seconds) }

    LaunchedEffect(Unit) {
        while ( remaining > 0) {
            delay (1000)
            remaining--
        }
        onFinish()
    }

    val bgColor = if (isAccent) MaterialTheme.colorScheme.primary else InputBackground
    val txtColor = if (isAccent) White else Black

    Surface(
        modifier = modifier.fillMaxWidth().height(80.dp),
        shape = RoundedCornerShape(12.dp),
        color = bgColor
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(
                text = "%02d:%02d".format(remaining / 60, remaining % 60),
                style = Title1ExtraBold,
                color = txtColor
            )
        }
    }
}