package com.example.tweetsDemo.core.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.Gray
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewLightDark
import com.example.tweetsDemo.ui.theme.defaultDimensions

@Composable
fun DotIndicator(
    modifier: Modifier = Modifier,
    pageSize: Int,
    currentPage: Int,
    selectedColor : Color = MaterialTheme.colorScheme.primary,
    unselectedColor : Color = Gray
    ){

    Row(modifier = modifier, horizontalArrangement = Arrangement.SpaceBetween) {
        repeat(pageSize){page->
            Box(modifier = Modifier.size(defaultDimensions.indicatorSize).clip(CircleShape)
                .background(if (page == currentPage) selectedColor else unselectedColor)
            )
        }
    }
}

@PreviewLightDark
@Preview(showSystemUi = true)
@Composable
fun IndicatorPreview() {
    DotIndicator(
        pageSize = 3,
        currentPage = 0
    )
}
