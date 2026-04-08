package org.example.project.ui.sourcesandnews

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.paint
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.vector.VectorPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import coil3.compose.LocalPlatformContext
import coil3.request.ImageRequest
import coil3.request.crossfade
import com.example.domain.entities.news.Article
import com.example.domain.entities.sources.Source
import com.example.presentation.sources.sources.SourcesViewModel
import com.example.presentation.sources.sources.SourcesIntent
import com.example.presentation.sources.sources.SourcesState
import io.github.aakira.napier.Napier
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.client.statement.readBytes
import kotlinx.coroutines.delay
import newsprojectkmp.composeapp.generated.resources.Res
import newsprojectkmp.composeapp.generated.resources.compose_multiplatform
import newsprojectkmp.composeapp.generated.resources.default_bg
import newsprojectkmp.composeapp.generated.resources.ic_search
import newsprojectkmp.composeapp.generated.resources.logo
import org.example.project.theme.green
import org.jetbrains.compose.resources.decodeToImageBitmap
import org.jetbrains.compose.resources.painterResource
import org.koin.compose.koinInject
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun NewsScreen(
    category: String,
    viewModel: SourcesViewModel = koinViewModel(),
    onArticleClick: (Article) -> Unit,
    httpClient: HttpClient = koinInject(),
) {
    val state by viewModel.sourceState.collectAsStateWithLifecycle()

    var savedSources by remember { mutableStateOf<List<Source>>(emptyList()) }
    var selectedIndex by remember { mutableStateOf(0) }
    var searchQuery by remember { mutableStateOf("") }

    val scrollState = rememberLazyListState()

    // تحديث قائمة المصادر عند نجاح جلبها
    if (state is SourcesState.SourcesSuccess) {
        savedSources = (state as SourcesState.SourcesSuccess).sourcesList
    }

    // 1. جلب المصادر (Sources) بمجرد فتح الشاشة لأول مرة
    LaunchedEffect(Unit) {
        if (state is SourcesState.Idle) {
            viewModel.handelIntent(SourcesIntent.LoadSources(category))
        }
    }

    // 2. التعديل الجديد: جلب الأخبار لأول Tab تلقائياً بمجرد تحميل المصادر
    LaunchedEffect(savedSources) {
        // إذا كانت المصادر قد وصلت، ولم نقم بالبحث بعد، وقائمة الأخبار لم تُطلب
        if (savedSources.isNotEmpty() && searchQuery.isEmpty()) {
            val firstSource = savedSources[selectedIndex].name
            if (firstSource != null) {
                viewModel.handelIntent(SourcesIntent.LoadNews(firstSource))
            }
        }
    }

    // 3. مراقبة مسح البحث لإعادة جلب أخبار التوبيب الحالي
    LaunchedEffect(searchQuery) {
        if (searchQuery.isEmpty() && savedSources.isNotEmpty()) {
            val currentSource = savedSources[selectedIndex].name ?: ""
            viewModel.handelIntent(SourcesIntent.LoadNews(currentSource))
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .paint(
                painter = painterResource(Res.drawable.default_bg),
                contentScale = ContentScale.FillBounds
            ),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // --- Search Bar ---
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            placeholder = { Text("Search by title...") },
            leadingIcon = { Icon(painterResource(Res.drawable.ic_search), null, tint = green) },
            shape = RoundedCornerShape(12.dp),
            singleLine = true,
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                focusedIndicatorColor = green
            ),
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
            keyboardActions = KeyboardActions(onSearch = {
                if (searchQuery.isNotBlank()) {
                    viewModel.handelIntent(SourcesIntent.SearchNews(searchQuery))
                }
            })
        )

        // --- Tabs (Sources) ---
        if (savedSources.isNotEmpty()) {
            ScrollableTabRow(
                selectedTabIndex = selectedIndex,
                edgePadding = 16.dp,
                indicator = {},
                divider = {},
                containerColor = Color.Transparent,
                modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp)
            ) {
                savedSources.forEachIndexed { index, source ->
                    val isSelected = selectedIndex == index
                    Tab(
                        selected = isSelected,
                        onClick = {
                            selectedIndex = index
                            source.name?.let { viewModel.handelIntent(SourcesIntent.LoadNews(it)) }
                        },
                        modifier = Modifier
                            .padding(horizontal = 6.dp)
                            .background(
                                color = if (isSelected) green else Color.Transparent,
                                shape = RoundedCornerShape(16.dp)
                            )
                            .border(1.dp, green, RoundedCornerShape(16.dp)),
                        selectedContentColor = Color.White,
                        unselectedContentColor = green
                    ) {
                        Text(
                            text = source.name ?: "",
                            modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp),
                            fontSize = 14.sp
                        )
                    }
                }
            }
        }

        // --- Content Area ---
        Box(modifier = Modifier.fillMaxSize()) {
            when (val currentState = state) {
                is SourcesState.Loading -> {
                    // نظهر الـ Loading إذا لم تكن هناك أخبار معروضة بعد
                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.Center),
                        color = green
                    )
                }

                is SourcesState.NewsSuccess -> {
                    LazyColumn(
                        state = scrollState,
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(bottom = 16.dp)
                    ) {
                        items(currentState.newsList) { article ->
                            NewsCard(article, client = httpClient) {
                                onArticleClick(article)
                            }
                        }
                    }
                }

                is SourcesState.Error -> {
                    if (savedSources.isEmpty()) {
                        Text(
                            "Error: ${currentState.errorMessage}",
                            color = Color.Red,
                            modifier = Modifier.align(Alignment.Center)
                        )
                    }
                }
                else -> {}
            }
        }
    }
}

suspend fun loadNetworkImage(url: String, client: HttpClient): ImageBitmap? {
    return try {
        val response = client.get(url) {
            header("User-Agent", "Mozilla/5.0")
        }
        val bytes = response.readBytes()
        bytes.decodeToImageBitmap()
    } catch (e: Exception) {
        null
    }
}


@Composable
fun NewsCard(article: Article, client: HttpClient, onClick: () -> Unit) {
    val imageBitmap by produceState<ImageBitmap?>(null, article.urlToImage) {
        value = article.urlToImage?.let { loadNetworkImage(it, client) }
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 12.dp, start = 16.dp, end = 16.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
    ) {
        Column(modifier = Modifier.background(Color.White)) {
            Box(modifier = Modifier.fillMaxWidth().height(220.dp)) {
                if (imageBitmap != null) {
                    Image(
                        bitmap = imageBitmap!!,
                        contentDescription = "News Image",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                } else {
                    Box(
                        modifier = Modifier.fillMaxSize().background(Color(0xFFF0F0F0)),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(
                                painter = painterResource(Res.drawable.logo),
                                contentDescription = null,
                                tint = Color.LightGray,
                                modifier = Modifier.height(50.dp)
                            )
                            Text(
                                text = if (article.urlToImage == null) "No Image" else "Offline",
                                color = Color.Gray,
                                fontSize = 12.sp
                            )
                        }
                    }
                }
            }

            Column(modifier = Modifier.padding(12.dp)) {
                Text(
                    text = article.title ?: "",
                    maxLines = 2,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
                Text(
                    text = article.description ?: "",
                    fontSize = 13.sp,
                    color = Color.DarkGray,
                    maxLines = 2,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
        }
    }
}