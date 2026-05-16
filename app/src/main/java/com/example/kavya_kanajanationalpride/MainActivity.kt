package com.example.kavya_kanajanationalpride

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.kavya_kanajanationalpride.audio.AudioPlayer
import com.example.kavya_kanajanationalpride.data.PoemRepository
import com.example.kavya_kanajanationalpride.ui.screens.*
import com.example.kavya_kanajanationalpride.ui.theme.DarkBrown
import com.example.kavya_kanajanationalpride.ui.theme.KavyaKanajaNationalPrideTheme
import kotlinx.coroutines.launch

enum class AppState {
    SPLASH, WELCOME, MAIN
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KavyaKanajaNationalPrideTheme {
                var appState by remember { mutableStateOf(AppState.SPLASH) }

                when (appState) {
                    AppState.SPLASH -> {
                        SplashScreen(onTimeout = { appState = AppState.WELCOME })
                    }
                    AppState.WELCOME -> {
                        WelcomeScreen(onGetStarted = { appState = AppState.MAIN })
                    }
                    AppState.MAIN -> {
                        MainApp()
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainApp() {
    val context = LocalContext.current
    val repository = remember { PoemRepository(context) }
    val audioPlayer = remember { AudioPlayer(context) }

    DisposableEffect(Unit) {
        onDispose {
            audioPlayer.onDestroy()
        }
    }

    val navController = rememberNavController()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    
    var currentRoute by remember { mutableStateOf("home") }
    val favoritePoemIds = remember { mutableStateListOf<Int>() }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(
                drawerContainerColor = MaterialTheme.colorScheme.background
            ) {
                Spacer(modifier = Modifier.height(24.dp))
                Text(
                    "Kavya-Kanaja",
                    modifier = Modifier.padding(16.dp),
                    style = MaterialTheme.typography.headlineSmall.copy(
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Bold,
                        color = DarkBrown
                    )
                )
                HorizontalDivider()
                NavigationDrawerItem(
                    label = { Text("Project Overview") },
                    selected = false,
                    onClick = {
                        scope.launch { drawerState.close() }
                        navController.navigate("project_overview")
                    },
                    icon = { Icon(Icons.Default.Info, contentDescription = null) },
                    modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding),
                    colors = NavigationDrawerItemDefaults.colors(
                        unselectedTextColor = DarkBrown,
                        unselectedIconColor = DarkBrown
                    )
                )
            }
        }
    ) {
        Scaffold(
            topBar = {
                CenterAlignedTopAppBar(
                    title = { 
                        Text(
                            "Kavya-Kanaja",
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontFamily = FontFamily.Serif,
                                fontWeight = FontWeight.Bold
                            )
                        ) 
                    },
                    navigationIcon = {
                        IconButton(onClick = { 
                            scope.launch { drawerState.open() }
                        }) {
                            Icon(Icons.Default.Menu, contentDescription = "Menu")
                        }
                    },
                    actions = {
                        IconButton(onClick = { /* Notifications */ }) {
                            Icon(Icons.Default.Notifications, contentDescription = "Notifications")
                        }
                    },
                    colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                        containerColor = MaterialTheme.colorScheme.background
                    )
                )
            },
            bottomBar = {
                NavigationBar(
                    containerColor = MaterialTheme.colorScheme.surface,
                    contentColor = MaterialTheme.colorScheme.primary
                ) {
                    NavigationBarItem(
                        icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
                        label = { Text("Home") },
                        selected = currentRoute == "home",
                        onClick = {
                            currentRoute = "home"
                            navController.navigate("home") {
                                popUpTo("home") { inclusive = true }
                            }
                        }
                    )
                    NavigationBarItem(
                        icon = { Icon(Icons.Default.MenuBook, contentDescription = "Poems") },
                        label = { Text("Poems") },
                        selected = currentRoute == "poems",
                        onClick = {
                            currentRoute = "poems"
                            navController.navigate("poems")
                        }
                    )
                    NavigationBarItem(
                        icon = { Icon(Icons.Default.Person, contentDescription = "Poets") },
                        label = { Text("Poets") },
                        selected = currentRoute == "poet_corner",
                        onClick = {
                            currentRoute = "poet_corner"
                            navController.navigate("poet_corner")
                        }
                    )
                    NavigationBarItem(
                        icon = { Icon(Icons.Default.HelpOutline, contentDescription = "Quiz") },
                        label = { Text("Quiz") },
                        selected = currentRoute == "quiz",
                        onClick = {
                            currentRoute = "quiz"
                            navController.navigate("quiz") {
                                popUpTo("home") { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                    NavigationBarItem(
                        icon = { Icon(Icons.Default.Favorite, contentDescription = "Favorites") },
                        label = { Text("Favorites") },
                        selected = currentRoute == "favorites",
                        onClick = {
                            currentRoute = "favorites"
                            navController.navigate("favorites")
                        }
                    )
                }
            }
        ) { innerPadding ->
            NavHost(
                navController = navController,
                startDestination = "home",
                modifier = Modifier.padding(innerPadding)
            ) {
                composable("home") {
                    val poem = repository.getPoemOfTheDay()
                    PoemOfTheDayScreen(
                        poem = poem, 
                        audioPlayer = audioPlayer, 
                        onReadFullPoem = { selectedPoem ->
                            navController.navigate("poem_detail/${selectedPoem.id}")
                        },
                        onCategoryClick = { category ->
                            if (category == "All") {
                                navController.navigate("poems")
                            } else {
                                navController.navigate("category_poems/$category")
                            }
                        }
                    )
                }
                composable("poems") {
                    val poems = repository.getAllPoems()
                    PoemsScreen(poems = poems, onPoemClick = { poem ->
                        navController.navigate("poem_detail/${poem.id}")
                    })
                }
                composable(
                    "category_poems/{category}",
                    arguments = listOf(navArgument("category") { type = NavType.StringType })
                ) { backStackEntry ->
                    val category = backStackEntry.arguments?.getString("category") ?: ""
                    val poems = repository.getAllPoems().filter { it.category == category }
                    PoemsScreen(
                        poems = poems, 
                        title = "$category Poems",
                        onPoemClick = { poem ->
                            navController.navigate("poem_detail/${poem.id}")
                        }
                    )
                }
                composable(
                    "poem_detail/{poemId}",
                    arguments = listOf(navArgument("poemId") { type = NavType.IntType })
                ) { backStackEntry ->
                    val poemId = backStackEntry.arguments?.getInt("poemId")
                    val poem = poemId?.let { repository.getPoemById(it) }
                    PoemDetailScreen(
                        poem = poem, 
                        audioPlayer = audioPlayer,
                        isFavorite = favoritePoemIds.contains(poemId),
                        onToggleFavorite = { id ->
                            if (favoritePoemIds.contains(id)) favoritePoemIds.remove(id)
                            else favoritePoemIds.add(id)
                        }
                    )
                }
                composable("poet_corner") {
                    val poets = repository.getPoets()
                    PoetCornerScreen(poets = poets, onViewPoems = { poet ->
                        navController.navigate("poems") 
                    })
                }
                composable("quiz") {
                    val questions = repository.getQuizzes()
                    QuizScreen(questions = questions)
                }
                composable("favorites") {
                    val favoritePoems = repository.getAllPoems().filter { favoritePoemIds.contains(it.id) }
                    FavoritesScreen(favoritePoems = favoritePoems, onPoemClick = { poem ->
                        navController.navigate("poem_detail/${poem.id}")
                    })
                }
                composable("project_overview") {
                    ProjectOverviewScreen(onBack = { navController.popBackStack() })
                }
            }
        }
    }
}
