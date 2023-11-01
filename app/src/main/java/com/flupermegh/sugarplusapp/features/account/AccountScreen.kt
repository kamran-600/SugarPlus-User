package com.flupermegh.sugarplusapp.features.account

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.Box
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment.Companion.Center
import androidx.compose.ui.Modifier

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun AccountRoute() {
    Box {
        Text(text = "This is Account Page", modifier = Modifier.align(Center))
    }
}