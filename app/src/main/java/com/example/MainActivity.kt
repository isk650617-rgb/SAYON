package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.PhotoCamera
import androidx.compose.material.icons.filled.Print
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Store
import androidx.compose.material.icons.outlined.Calculate
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.PhotoCamera
import androidx.compose.material.icons.outlined.Print
import androidx.compose.material.icons.outlined.Store
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.model.ShopInfo
import com.example.ui.screens.DocGuideScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.OrderHistoryScreen
import com.example.ui.screens.OrderServiceScreen
import com.example.ui.screens.PassportPhotoScreen
import com.example.ui.screens.PriceCalculatorScreen
import com.example.ui.screens.ShopInfoScreen
import com.example.ui.theme.BrandBlueDark
import com.example.ui.theme.BrandBluePrimary
import com.example.ui.theme.BrandGoldTertiary
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.viewmodel.MainViewModel

enum class MainDestination(
    val route: String,
    val titleBn: String,
    val titleEn: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
) {
    HOME("home", "হোম", "Home", Icons.Filled.Home, Icons.Outlined.Home),
    PASSPORT("passport", "পাসপোর্ট ফটো", "Photos", Icons.Filled.PhotoCamera, Icons.Outlined.PhotoCamera),
    ORDER("order", "অর্ডার দিন", "Order", Icons.Filled.Print, Icons.Outlined.Print),
    CALCULATOR("calculator", "মূল্য তালিকা", "Rates", Icons.Filled.Calculate, Icons.Outlined.Calculate),
    SHOP_INFO("shop", "দোকান", "Shop", Icons.Filled.Store, Icons.Outlined.Store)
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                MainApp()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainApp(viewModel: MainViewModel = viewModel()) {
    var currentTab by remember { mutableStateOf(MainDestination.HOME) }
    var selectedOrderServiceId by remember { mutableStateOf<String?>(null) }
    var isShowingDocGuide by remember { mutableStateOf(false) }
    var isShowingHistory by remember { mutableStateOf(false) }

    val activeOrderCount by viewModel.activeCount.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = if (isShowingDocGuide) "প্রয়োজনীয় নথিপত্র গাইড"
                        else if (isShowingHistory) "অর্ডার হিস্ট্রি ও ট্র্যাকিং"
                        else when (currentTab) {
                            MainDestination.HOME -> ShopInfo.SHOP_NAME_BN
                            MainDestination.PASSPORT -> "পাসপোর্ট সাইজ ফটো মেকার"
                            MainDestination.ORDER -> "অনলাইন কাজের অর্ডার ফর্ম"
                            MainDestination.CALCULATOR -> "মূল্য তালিকা ও হিসাব"
                            MainDestination.SHOP_INFO -> "দোকান ও যোগাযোগ"
                        },
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                },
                navigationIcon = {
                    if (isShowingDocGuide || isShowingHistory) {
                        IconButton(onClick = {
                            isShowingDocGuide = false
                            isShowingHistory = false
                        }) {
                            Text("←", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                },
                actions = {
                    // Quick Search & Tracking Action
                    IconButton(onClick = {
                        isShowingHistory = true
                        isShowingDocGuide = false
                    }) {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = "Search Bookings",
                            tint = Color.White
                        )
                    }

                    // Document Guide Shortcut
                    IconButton(onClick = {
                        isShowingDocGuide = true
                        isShowingHistory = false
                    }) {
                        Icon(
                            imageVector = Icons.Default.Description,
                            contentDescription = "Doc Guide",
                            tint = Color.White
                        )
                    }

                    // Order History Shortcut with Badge
                    IconButton(onClick = {
                        isShowingHistory = true
                        isShowingDocGuide = false
                    }) {
                        BadgedBox(
                            badge = {
                                if (activeOrderCount > 0) {
                                    Badge(
                                        containerColor = BrandGoldTertiary,
                                        contentColor = Color.Black
                                    ) {
                                        Text("$activeOrderCount")
                                    }
                                }
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Default.History,
                                contentDescription = "Order History",
                                tint = Color.White
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = BrandBluePrimary
                )
            )
        },
        bottomBar = {
            if (!isShowingDocGuide && !isShowingHistory) {
                NavigationBar(
                    containerColor = MaterialTheme.colorScheme.surface,
                    tonalElevation = 8.dp
                ) {
                    MainDestination.values().forEach { destination ->
                        val isSelected = currentTab == destination
                        NavigationBarItem(
                            selected = isSelected,
                            onClick = { currentTab = destination },
                            icon = {
                                Icon(
                                    imageVector = if (isSelected) destination.selectedIcon else destination.unselectedIcon,
                                    contentDescription = destination.titleBn,
                                    modifier = Modifier.size(22.dp)
                                )
                            },
                            label = {
                                Text(
                                    text = destination.titleBn,
                                    fontSize = 11.sp,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                                )
                            },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = BrandBluePrimary,
                                selectedTextColor = BrandBluePrimary,
                                unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                indicatorColor = BrandBluePrimary.copy(alpha = 0.12f)
                            )
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(MaterialTheme.colorScheme.background)
        ) {
            when {
                isShowingDocGuide -> {
                    DocGuideScreen(
                        viewModel = viewModel,
                        onNavigateToOrder = { serviceId ->
                            isShowingDocGuide = false
                            selectedOrderServiceId = serviceId
                            currentTab = MainDestination.ORDER
                        }
                    )
                }
                isShowingHistory -> {
                    OrderHistoryScreen(
                        viewModel = viewModel,
                        onNavigateToNewOrder = {
                            isShowingHistory = false
                            currentTab = MainDestination.ORDER
                        }
                    )
                }
                else -> {
                    when (currentTab) {
                        MainDestination.HOME -> {
                            HomeScreen(
                                viewModel = viewModel,
                                onNavigateToPassportMaker = { currentTab = MainDestination.PASSPORT },
                                onNavigateToOrder = { serviceId ->
                                    selectedOrderServiceId = serviceId
                                    currentTab = MainDestination.ORDER
                                },
                                onNavigateToCalculator = { currentTab = MainDestination.CALCULATOR },
                                onNavigateToDocGuide = { isShowingDocGuide = true },
                                onNavigateToShopInfo = { currentTab = MainDestination.SHOP_INFO }
                            )
                        }
                        MainDestination.PASSPORT -> {
                            PassportPhotoScreen(
                                viewModel = viewModel
                            )
                        }
                        MainDestination.ORDER -> {
                            OrderServiceScreen(
                                viewModel = viewModel,
                                initialServiceId = selectedOrderServiceId,
                                onNavigateToHistory = {
                                    isShowingHistory = true
                                }
                            )
                        }
                        MainDestination.CALCULATOR -> {
                            PriceCalculatorScreen(
                                viewModel = viewModel
                            )
                        }
                        MainDestination.SHOP_INFO -> {
                            ShopInfoScreen(
                                viewModel = viewModel
                            )
                        }
                    }
                }
            }
        }
    }
}
