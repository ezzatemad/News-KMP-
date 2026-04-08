package org.example.project.ui.setting

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.example.project.appLanguage
import org.example.project.isDarkMode
import org.example.project.theme.green
import org.example.project.LocalStrings

@Composable
fun SettingsScreen() {
    var isLanguageExpanded by remember { mutableStateOf(false) }

    // ربط الحالة بالمتغير العام appLanguage
    val selectedLanguage = if (appLanguage == "ar") "Arabic" else "English"
    val languages = listOf("English", "Arabic")

    var isThemeExpanded by remember { mutableStateOf(false) }

    // ربط الحالة بالمتغير العام isDarkMode
    val selectedTheme = if (isDarkMode) "Dark" else "Light"
    val themes = listOf("Light", "Dark")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        Text(
            text = LocalStrings.current.settings,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            // استخدام لون الـ onBackground ليتغير تلقائياً بين الأبيض والأسود
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        // --- Dropdown للغة ---
        SettingDropDown(
            label = LocalStrings.current.chan_lan,
            options = languages,
            selectedOption = selectedLanguage,
            isExpanded = isLanguageExpanded,
            onExpandedChange = { isLanguageExpanded = it },
            onOptionSelected = {
                appLanguage = if (it == "Arabic") "ar" else "en"
                isLanguageExpanded = false
            }
        )

        // --- Dropdown للثيم ---
        SettingDropDown(
            label = LocalStrings.current.chan_mode,
            options = themes,
            selectedOption = selectedTheme,
            isExpanded = isThemeExpanded,
            onExpandedChange = { isThemeExpanded = it },
            onOptionSelected = {
                // تحديث المتغير العام للثيم فوراً
                isDarkMode = (it == "Dark")
                isThemeExpanded = false
            }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingDropDown(
    label: String,
    options: List<String>,
    selectedOption: String,
    isExpanded: Boolean,
    onExpandedChange: (Boolean) -> Unit,
    onOptionSelected: (String) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
            text = label,
            fontSize = 16.sp,
            color = MaterialTheme.colorScheme.secondary // لون هادئ يتناسب مع الوضعين
        )

        ExposedDropdownMenuBox(
            expanded = isExpanded,
            onExpandedChange = onExpandedChange,
            modifier = Modifier.fillMaxWidth()
        ) {
            OutlinedTextField(
                value = selectedOption,
                onValueChange = {},
                readOnly = true,
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = isExpanded) },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = green,
                    unfocusedBorderColor = MaterialTheme.colorScheme.outline,
                    focusedTextColor = MaterialTheme.colorScheme.onSurface,
                    unfocusedTextColor = MaterialTheme.colorScheme.onSurface
                ),
                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            )

            ExposedDropdownMenu(
                expanded = isExpanded,
                onDismissRequest = { onExpandedChange(false) },
                // خلفية المنيو تتغير مع الثيم
                modifier = Modifier.background(MaterialTheme.colorScheme.surface)
            ) {
                options.forEach { option ->
                    DropdownMenuItem(
                        text = {
                            Text(
                                text = option,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        },
                        onClick = { onOptionSelected(option) }
                    )
                }
            }
        }
    }
}