package org.example.project

import androidx.compose.runtime.staticCompositionLocalOf

interface Strings {
    val app_name: String
    val settings: String
    val chan_lan: String
    val chan_mode: String
}

object EnStrings : Strings {
    override val app_name = "News App"
    override val settings = "Settings"
    override val chan_lan = "Change Language"
    override val chan_mode = "Change Mode"
}

object ArStrings : Strings {
    override val app_name = "تطبيق الأخبار"
    override val settings = "الإعدادات"
    override val chan_lan = "تغيير اللغة"
    override val chan_mode = "تغيير الوضع"

}

// الـ Provider اللي هنستخدمه في التطبيق
val LocalStrings = staticCompositionLocalOf<Strings> { EnStrings }