package org.example.project

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.LayoutDirection
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import coil3.ImageLoader
import coil3.annotation.ExperimentalCoilApi
import coil3.compose.setSingletonImageLoaderFactory
import coil3.network.ktor.KtorNetworkFetcherFactory
import org.example.project.di.allModules
import org.example.project.ui.*
import org.koin.compose.KoinApplication

// متغيرات الحالة العامة
var appLanguage by mutableStateOf("en")
var isDarkMode by mutableStateOf(false)

@OptIn(ExperimentalCoilApi::class)
@Composable
@Preview
fun App() {
    // 1. تحديد لوحة الألوان بناءً على الوضع (Dark/Light)
    val colors = if (isDarkMode) darkColorScheme() else lightColorScheme()

    // 2. اختيار كائن النصوص والاتجاه
    val strings = if (appLanguage == "ar") ArStrings else EnStrings
    val layoutDirection = if (appLanguage == "ar") LayoutDirection.Rtl else LayoutDirection.Ltr

    // إعداد Coil لتحميل الصور
    setSingletonImageLoaderFactory { context ->
        ImageLoader.Builder(context)
            .components {
                add(KtorNetworkFetcherFactory())
            }
            .build()
    }

    // 3. توفير البيانات لجميع الشاشات عبر الـ Providers
    CompositionLocalProvider(
        LocalStrings provides strings,
        LocalLayoutDirection provides layoutDirection
    ) {
        KoinApplication(application = {
            modules(allModules)
        }) {
            // 4. تمرير الـ colors المختارة للـ MaterialTheme
            MaterialTheme(colorScheme = colors) {
                // 5. استخدام Surface لضمان تغير لون خلفية الشاشة بالكامل تلقائياً
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()

                    NavHost(navController = navController, startDestination = "splash_screen") {
                        composable("splash_screen") {
                            SplashScreen(onTimeOut = {
                                navController.navigate("main_screen") {
                                    popUpTo("splash_screen") {
                                        inclusive = true
                                    }
                                }
                            })
                        }
                        composable("main_screen") {
                            MainScreen()
                        }
                    }
                }
            }
        }
    }
}