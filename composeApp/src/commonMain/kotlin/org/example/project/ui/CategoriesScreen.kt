package org.example.project.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CardDefaults.cardColors
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import newsprojectkmp.composeapp.generated.resources.Res
import newsprojectkmp.composeapp.generated.resources.bussines
import newsprojectkmp.composeapp.generated.resources.compose_multiplatform
import newsprojectkmp.composeapp.generated.resources.environment
import newsprojectkmp.composeapp.generated.resources.health
import newsprojectkmp.composeapp.generated.resources.politics
import newsprojectkmp.composeapp.generated.resources.science
import newsprojectkmp.composeapp.generated.resources.sports
import org.example.project.theme.baby_blue
import org.example.project.theme.blue
import org.example.project.theme.brown_orange
import org.example.project.theme.pink
import org.example.project.theme.red
import org.example.project.theme.teal_200
import org.example.project.theme.teal_700
import org.example.project.theme.yellow
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource


@Composable
fun CategoriesScreen(navController: NavController) {
    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        Text(
            text = "Pick Your Category Of Interset",
            modifier = Modifier.padding(12.dp),
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp
        )
        // Grid fills remaining space
        Box(modifier = Modifier.fillMaxSize()) {
            CategoriesGridList(navController)
        }
    }
}


@Composable
fun CategoriesGridList(navController: NavController) {

    val items = listOf(
        "sports",
        "technology",
        "health",
        "business",
        "entertainment",
        "general",
        "science"
    )

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = Modifier
            .fillMaxSize()
            .padding(8.dp),
        contentPadding = PaddingValues(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(items.size) { index ->
            CategoryCard(
                title = items[index],
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f),
                onClick = { navController.navigate(NewsRoute(items[index])) }

            )
        }
    }
}

@Composable
fun CategoryCard(
    title: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {

    Card(
        modifier = modifier.clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        colors = cardColors(
            containerColor = getCategoryColor(title)
        )
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Image(
                painter = painterResource(getCategoryImage(title)),
                contentDescription = title,
                modifier = Modifier
                    .fillMaxWidth()
                    .size(70.dp)
                    .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp)),
                contentScale = ContentScale.Inside
            )

            Text(
                text = title.replaceFirstChar { it.uppercase() },
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                modifier = Modifier.padding(8.dp)
            )
        }
    }
}

fun getCategoryImage(category: String): DrawableResource {
    return when (category.lowercase()) {
        "sports" -> Res.drawable.sports
        "technology" -> Res.drawable.bussines
        "health" -> Res.drawable.health
        "business" -> Res.drawable.bussines
        "entertainment" -> Res.drawable.environment
        "general" -> Res.drawable.politics
        "science" -> Res.drawable.science
        else -> Res.drawable.compose_multiplatform
    }
}

fun getCategoryColor(category: String): Color {
    return when (category.lowercase()) {
        "sports" -> red
        "technology" -> blue
        "health" -> pink
        "business" -> brown_orange
        "entertainment" -> baby_blue
        "general" -> yellow
        "science" -> teal_200
        else -> teal_700
    }
}
