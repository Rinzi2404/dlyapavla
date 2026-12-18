package com.example.uikit.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.uikit.theme.Accent
import com.example.uikit.theme.Caption2Regular
import com.example.uikit.theme.Placeholder
import com.example.uikit.theme.White

@Composable
fun AppBottomBar(
    selectedIndex: Int,
    onItemClick: (Int) -> Unit,
    modifier: Modifier = Modifier
){
    val icons = listOf(
        Icons.Default.BarChart,
        Icons.Default.LocationOn,
        Icons.Default.Add,
        Icons.Default.Chat,
        Icons.Default.Person,
    )
    val labels = listOf("Statistics", "Discover", "", "Chat", "Profile")

    Surface(color = White, modifier = modifier.fillMaxWidth().height(80.dp)) {
        Row(
            modifier = Modifier.fillMaxSize(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            icons.forEachIndexed { index, icon ->
                if (index == 2) {
                    Surface(
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(56.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = icon,
                                contentDescription = "добавить",
                                tint = White,
                                modifier = Modifier.size(28.dp)
                            )
                        }
                    }
                } else {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        IconButton(onClick = {onItemClick(index) }) {
                            Icon(
                                imageVector = icon,
                                contentDescription = labels[index],
                                tint = if (selectedIndex == index) MaterialTheme.colorScheme.primary else Placeholder
                            )
                        }
                        Text(
                            text = labels[index],
                            style = Caption2Regular,
                            color = if (selectedIndex == index) MaterialTheme.colorScheme.primary else Placeholder
                        )
                    }
                }
            }
        }
    }
}