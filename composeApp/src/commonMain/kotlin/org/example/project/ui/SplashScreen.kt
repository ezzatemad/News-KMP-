package org.example.project.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.paint
import androidx.compose.ui.draw.scale
import androidx.compose.ui.layout.ContentScale
import kotlinx.coroutines.delay
import newsprojectkmp.composeapp.generated.resources.Res
import newsprojectkmp.composeapp.generated.resources.default_bg
import newsprojectkmp.composeapp.generated.resources.logo
import org.jetbrains.compose.resources.painterResource


@Composable
fun SplashScreen(onTimeOut: () -> Unit) {

    LaunchedEffect(Unit) {
        delay(2000)
        onTimeOut()
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .paint(painterResource(Res.drawable.default_bg), contentScale = ContentScale.FillBounds),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Image(
            painter = painterResource(Res.drawable.logo),
            contentDescription = "logo",
            modifier = Modifier.fillMaxWidth(.25f).fillMaxHeight(.4f),
            contentScale = ContentScale.Fit
        )
    }
}