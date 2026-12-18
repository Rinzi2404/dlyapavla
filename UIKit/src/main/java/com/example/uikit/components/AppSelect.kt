package com.example.uikit.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.Placeholder
import androidx.compose.ui.unit.dp
import com.example.uikit.theme.Black
import com.example.uikit.theme.HeadlineRegular
import com.example.uikit.theme.InputBackground
import com.example.uikit.theme.InputIcons
import com.example.uikit.theme.InputStroke
import com.example.uikit.theme.TextRegular
import com.example.uikit.theme.Title3SemiBold
import com.example.uikit.theme.White

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppSelect(
    value: String,
    options: List<String>,
    onSelected: (String) -> Unit,
    modifier: Modifier = Modifier,
    placeholder: String = "Select"
) {
    var sheetOpen by remember { mutableStateOf(false) }

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .height(56.dp)
            .clickable { sheetOpen = true },
        shape = RoundedCornerShape(12.dp),
        color = InputBackground,
        border = BorderStroke(1.dp, InputStroke)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = value.ifBlank { placeholder },
                style = TextRegular,
                color = White
            )
            Text(text = ">", style = HeadlineRegular, color = InputIcons)
        }
    }

    if (sheetOpen) {
        ModalBottomSheet(
            onDismissRequest = { sheetOpen = false },
            containerColor = White
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Выберите", style = Title3SemiBold, color = Black)
                Spacer(Modifier.height(8.dp))
                options.forEach { option ->
                    Text(
                        text = option,
                        style = TextRegular,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                onSelected(option)
                                sheetOpen = false
                            }
                            .padding(vertical = 14.dp),
                        color = Black
                    )
                    HorizontalDivider(color = InputStroke)
                }
            }
        }
    }
}