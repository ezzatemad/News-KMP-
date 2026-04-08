package org.example.project.ui

import androidx.compose.runtime.Composable
import com.example.domain.entities.news.Article
import io.github.aakira.napier.Napier

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import io.ktor.client.HttpClient
import org.example.project.theme.green
import org.example.project.ui.sourcesandnews.loadNetworkImage

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailsScreen(article: Article) {

    Napier.d(tag = "Ezzat", message = "${article.title}")
    Napier.d(tag = "Ezzat", message = "${article.description}")
    Napier.d(tag = "Ezzat", message = "${article.content}")
    var isExpanded by remember { mutableStateOf(false) }

    val client = remember { HttpClient() }

    val imageBitmap by produceState<ImageBitmap?>(null, article.urlToImage) {
        value = article.urlToImage?.let { loadNetworkImage(it, client) }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(12.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Column(modifier = Modifier.background(Color.White)) {
            if (imageBitmap != null) {
                Image(
                    bitmap = imageBitmap!!,
                    contentDescription = "News Image",
                    modifier = Modifier.fillMaxWidth().height(250.dp),
                    contentScale = ContentScale.FillBounds
                )
            } else {
                Box(
                    modifier = Modifier.fillMaxWidth().height(250.dp).background(Color.LightGray),
                    contentAlignment = Alignment.Center
                ) {
                    if (article.urlToImage == null) {
                        Text("No Image Available")
                    } else {
                        CircularProgressIndicator()
                    }
                }
            }
        }

        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = article.title ?: "",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                lineHeight = 28.sp
            )

            Text(
                text = "Published at: ${article.publishedAt?.take(10) ?: "Unknown"}",
                fontSize = 12.sp,
                color = Color.Gray,
                modifier = Modifier.padding(vertical = 8.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .animateContentSize()
            ) {
                Column {
                    Text(
                        text = article.description ?: "No content available",
                        fontSize = 16.sp,
                        color = Color.DarkGray,
                        lineHeight = 24.sp,
                        maxLines = if (isExpanded) Int.MAX_VALUE else 1,
                        overflow = TextOverflow.Ellipsis
                    )

                    IconButton(
                        onClick = { isExpanded = !isExpanded },
                        modifier = Modifier.align(Alignment.CenterHorizontally)
                    ) {
                        Icon(
                            imageVector = if (isExpanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                            contentDescription = if (isExpanded) "Show Less" else "Show More",
                            tint = green,
                            modifier = Modifier.size(32.dp)
                        )
                    }
                }
            }
        }
    }
}