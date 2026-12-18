package com.example.uikit.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.uikit.theme.Black
import com.example.uikit.theme.CaptionRegular
import com.example.uikit.theme.CardStroke
import com.example.uikit.theme.Description
import com.example.uikit.theme.Title3SemiBold
import com.example.uikit.theme.White


@Composable
fun AppCard(
    imageURL: String?,
    title: String,
    subtitle: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
){
    Card(
        modifier = modifier.fillMaxSize(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = White),
        border = BorderStroke(1.dp, CardStroke),
        onClick = onClick
    ) {
        Column(modifier= Modifier.padding(12.dp)) {
            if (!imageURL.isNullOrBlank()) {
                AsyncImage(
                    model = imageURL,
                    contentDescription = null,
                    modifier = Modifier.fillMaxWidth().height(120.dp).clip(RoundedCornerShape(12.dp)),
                    contentScale = ContentScale.Crop
                )
                Spacer(Modifier.height((8.dp)))
            }
            Text(text = title, style = Title3SemiBold, color = Black)
            Text(text = subtitle, style = CaptionRegular, color = Description)
        }
    }
}