package org.example.project.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.paint
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.domain.entities.news.Article
import kotlinx.coroutines.launch
import newsprojectkmp.composeapp.generated.resources.Res
import newsprojectkmp.composeapp.generated.resources.default_bg
import newsprojectkmp.composeapp.generated.resources.ic_category
import newsprojectkmp.composeapp.generated.resources.ic_setting
import newsprojectkmp.composeapp.generated.resources.ic_side_menu
import org.example.project.theme.green
import org.example.project.ui.setting.SettingsScreen
import org.example.project.ui.sourcesandnews.NewsScreen
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen() {

    val navController = rememberNavController()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(modifier = Modifier.fillMaxWidth(.8f)) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(120.dp)
                        .background(Color(0xFF43A047)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "News",
                        color = Color.White,
                        style = MaterialTheme.typography.titleLarge
                    )
                }
                Column(modifier = Modifier.padding(16.dp)) {
                    Spacer(modifier = Modifier.height(16.dp))
                    DrawerItem(Res.drawable.ic_category, "Categories") {
                        scope.launch { drawerState.close() }
                        navController.navigate(CategoriesRoute) {
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                    DrawerItem(Res.drawable.ic_setting, "Settings") {
                        scope.launch { drawerState.close() }
                        navController.navigate(SettingsRoute) {
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                }
            }
        }
    ) {
        Scaffold(
            topBar = {
                val isRootScreen = currentDestination?.hasRoute<CategoriesRoute>() == true ||
                        currentDestination?.hasRoute<SettingsRoute>() == true
                CenterAlignedTopAppBar(
                    title = { Text("News") },
                    navigationIcon = {
                        if (isRootScreen) {
                            // أيقونة المنيو
                            IconButton(onClick = { scope.launch { drawerState.open() } }) {
                                Icon(
                                    painter = painterResource(Res.drawable.ic_side_menu),
                                    contentDescription = "Menu",
                                    tint = Color.White
                                )
                            }
                        } else {
                            IconButton(onClick = { navController.popBackStack() }) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                    contentDescription = "Back",
                                    tint = Color.White
                                )
                            }
                        }
                    },
                    colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                        containerColor = green,
                        titleContentColor = Color.White
                    ),
                    modifier = Modifier.clip(
                        RoundedCornerShape(bottomStart = 16.dp, bottomEnd = 16.dp)
                    )
                )
            }
        ) { paddingValues ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .paint(
                        painterResource(Res.drawable.default_bg),
                        contentScale = ContentScale.FillBounds
                    )
                    .padding(paddingValues)
            ) {

                NavHost(
                    navController = navController,
                    startDestination = CategoriesRoute
                ) {
                    composable<CategoriesRoute> { CategoriesScreen(navController) }

                    composable<SettingsRoute> { SettingsScreen() }

                    composable<NewsRoute> { backStackEntry ->
                        val args: NewsRoute = backStackEntry.toRoute()
                        NewsScreen(category = args.category, onArticleClick = { article ->
                            navController.navigate(
                                DetailsRoute(
                                    title = article.title ?: "",
                                    description = article.description,
                                    urlToImage = article.urlToImage,
                                    content = article.content,
                                    publishedAt = article.publishedAt,
                                    author = article.author,
                                    url = article.url
                                )
                            )
                        })
                    }

                    composable<DetailsRoute> { backStackEntry ->
                        val arg: DetailsRoute = backStackEntry.toRoute()
                        DetailsScreen(
                            article = Article(
                                title = arg.title,
                                author = arg.author,
                                content = arg.content,
                                description = arg.description,
                                publishedAt = arg.publishedAt,
                                url = arg.url,
                                urlToImage = arg.urlToImage,
                                source = null
                            )
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun DrawerItem(icon: DrawableResource, text: String, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(painter = painterResource(icon), contentDescription = text, tint = Color.Black)
        Spacer(modifier = Modifier.width(16.dp))
        Text(text = text, color = Color.Black, style = MaterialTheme.typography.bodyLarge)
    }
}

