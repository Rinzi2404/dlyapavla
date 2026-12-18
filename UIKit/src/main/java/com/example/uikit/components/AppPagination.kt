package com.example.uikit.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.uikit.theme.Accent
import com.example.uikit.theme.InputStroke
import kotlinx.coroutines.selects.select

@Composable
fun AppPagination(
    count: Int,
    selected: Int,
    modifier: Modifier = Modifier
){
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        repeat(count){
            index ->
            Surface(
                modifier = Modifier
                    .padding(horizontal = 4.dp)
                    .size(if (index == selected) 10.dp else 8.dp),
                shape = CircleShape,
                color = if (index == selected) MaterialTheme.colorScheme.primary else InputStroke
            ) { }
        }
    }
}