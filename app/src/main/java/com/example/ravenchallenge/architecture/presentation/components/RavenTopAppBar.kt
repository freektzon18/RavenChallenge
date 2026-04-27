package com.example.ravenchallenge.architecture.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ravenchallenge.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RavenTopAppBar(
    title: String,
    isVisibleIcon: Boolean = false,
    onNavClick: () -> Unit = {}
) {
    val isDark = isSystemInDarkTheme()

    Column {
        CenterAlignedTopAppBar(
            title = {
                Text(
                    text = title.uppercase(),
                    fontSize = 18.sp,
                    maxLines = 1,
                    fontWeight = FontWeight.Black,
                    letterSpacing = 2.sp,
                    color = MaterialTheme.colorScheme.secondary
                )
            },
            navigationIcon = {if (isVisibleIcon){
                    IconButton(onClick = onNavClick) {
                        Icon(
                            imageVector = Icons.Default.ArrowBackIosNew,
                            contentDescription = "Menu",
                            tint = MaterialTheme.colorScheme.secondary
                        )
                    }
            } else {null} },
            colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                containerColor = MaterialTheme.colorScheme.background
            )
        )

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
                .background(
                    brush = Brush.horizontalGradient(
                        colors = if (isDark) {
                            listOf(
                                Color.Transparent,
                                MaterialTheme.colorScheme.primary.copy(alpha = 0.6f),
                                Color.Transparent
                            )
                        } else {
                            listOf(
                                Color.Transparent,
                                Color.LightGray,
                                Color.Transparent
                            )
                        }
                    )
                )
        )
    }
}

@Preview
@Composable
fun previewToolbar(){
    RavenTopAppBar(title = stringResource(R.string.hacker_new_title_list_news))
}