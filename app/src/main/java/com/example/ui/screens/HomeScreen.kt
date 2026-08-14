package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Print
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.model.ServiceCategory
import com.example.data.model.ServiceItem
import com.example.data.model.ShopInfo
import com.example.ui.components.ServiceCard
import com.example.ui.components.ShopHeader
import com.example.ui.theme.BrandBlueDark
import com.example.ui.theme.BrandBluePrimary
import com.example.ui.theme.BrandGoldTertiary
import com.example.ui.theme.BrandTealSecondary
import com.example.ui.theme.WhatsAppGreen
import com.example.ui.viewmodel.MainViewModel

@Composable
fun HomeScreen(
    viewModel: MainViewModel,
    onNavigateToPassportMaker: () -> Unit,
    onNavigateToOrder: (String) -> Unit,
    onNavigateToCalculator: () -> Unit,
    onNavigateToDocGuide: () -> Unit,
    onNavigateToShopInfo: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()
    val selectedCategory by viewModel.selectedCategory.collectAsStateWithLifecycle()
    val selectedDetail by viewModel.selectedServiceDetail.collectAsStateWithLifecycle()

    val filteredServices = remember(searchQuery, selectedCategory) {
        ShopInfo.SERVICES.filter { item ->
            val matchesCategory = when (selectedCategory) {
                "PRINT_PHOTO" -> item.category == ServiceCategory.PRINT_PHOTO
                "CARD_SERVICES" -> item.category == ServiceCategory.CARD_SERVICES
                "ONLINE_FORMS" -> item.category == ServiceCategory.ONLINE_FORMS
                "BANKING_UTILITY" -> item.category == ServiceCategory.BANKING_UTILITY
                else -> true
            }
            val matchesSearch = searchQuery.isBlank() ||
                    item.titleBn.contains(searchQuery, ignoreCase = true) ||
                    item.titleEn.contains(searchQuery, ignoreCase = true) ||
                    item.descriptionBn.contains(searchQuery, ignoreCase = true)
            matchesCategory && matchesSearch
        }
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(bottom = 24.dp)
    ) {
        // Shop Hero Header
        item {
            ShopHeader(
                viewModel = viewModel,
                onNavigateToShopInfo = onNavigateToShopInfo
            )
        }

        // Quick Feature Launcher Row (4 Quick tiles)
        item {
            Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                Text(
                    text = "দ্রুত সেবা ও টুলস (Quick Tools)",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    QuickToolTile(
                        titleBn = "পাসপোর্ট ফটো",
                        titleEn = "Photo Studio",
                        icon = Icons.Default.CameraAlt,
                        bgGradient = listOf(BrandBluePrimary, BrandBlueDark),
                        modifier = Modifier.weight(1f),
                        onClick = onNavigateToPassportMaker
                    )

                    QuickToolTile(
                        titleBn = "প্রিন্ট অর্ডার",
                        titleEn = "Send Print",
                        icon = Icons.Default.Print,
                        bgGradient = listOf(BrandTealSecondary, Color(0xFF004D40)),
                        modifier = Modifier.weight(1f),
                        onClick = { onNavigateToOrder("print_anything") }
                    )

                    QuickToolTile(
                        titleBn = "মূল্য চার্ট",
                        titleEn = "Calculator",
                        icon = Icons.Default.Calculate,
                        bgGradient = listOf(BrandGoldTertiary, Color(0xFFE65100)),
                        modifier = Modifier.weight(1f),
                        onClick = onNavigateToCalculator
                    )

                    QuickToolTile(
                        titleBn = "নথি গাইড",
                        titleEn = "Doc Guide",
                        icon = Icons.Default.Description,
                        bgGradient = listOf(Color(0xFF6A1B9A), Color(0xFF4A148C)),
                        modifier = Modifier.weight(1f),
                        onClick = onNavigateToDocGuide
                    )
                }
            }
        }

        // Search Bar
        item {
            Spacer(modifier = Modifier.height(16.dp))
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { viewModel.setSearchQuery(it) },
                placeholder = {
                    Text(
                        text = "সেবা খুঁজুন (যেমন: ফটো, আধার, প্যান, জেরক্স)...",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Search",
                        tint = BrandBluePrimary
                    )
                },
                trailingIcon = {
                    if (searchQuery.isNotEmpty()) {
                        IconButton(onClick = { viewModel.setSearchQuery("") }) {
                            Icon(imageVector = Icons.Default.Close, contentDescription = "Clear")
                        }
                    }
                },
                shape = RoundedCornerShape(14.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = BrandBluePrimary,
                    unfocusedBorderColor = MaterialTheme.colorScheme.surfaceVariant,
                    focusedContainerColor = MaterialTheme.colorScheme.surface,
                    unfocusedContainerColor = MaterialTheme.colorScheme.surface
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                singleLine = true
            )
        }

        // Category Filter Chips
        item {
            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                val categories = listOf(
                    "ALL" to "সব সেবা (All)",
                    "PRINT_PHOTO" to "প্রিন্ট ও ফটো",
                    "CARD_SERVICES" to "আধার ও প্যান",
                    "ONLINE_FORMS" to "অনলাইন ফর্ম ও কাজ",
                    "BANKING_UTILITY" to "টাকা লেনদেন"
                )

                categories.forEach { (catKey, catLabel) ->
                    val isSelected = selectedCategory == catKey
                    FilterChip(
                        selected = isSelected,
                        onClick = { viewModel.setSelectedCategory(catKey) },
                        label = {
                            Text(
                                text = catLabel,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                fontSize = 13.sp
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = BrandBluePrimary,
                            selectedLabelColor = Color.White,
                            containerColor = MaterialTheme.colorScheme.surface
                        ),
                        shape = RoundedCornerShape(20.dp)
                    )
                }
            }
        }

        // Section Title: Available Services
        item {
            Spacer(modifier = Modifier.height(16.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "উপলব্ধ সমস্ত সেবা (${filteredServices.size}টি)",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "বাহুতালী, সুতি",
                    style = MaterialTheme.typography.labelMedium,
                    color = BrandTealSecondary,
                    fontWeight = FontWeight.SemiBold
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
        }

        // Services List
        items(filteredServices, key = { it.id }) { service ->
            Box(modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)) {
                ServiceCard(
                    service = service,
                    onClick = {
                        if (service.id == "passport_photo") {
                            onNavigateToPassportMaker()
                        } else {
                            viewModel.selectServiceDetail(service)
                        }
                    },
                    onOrderClick = {
                        if (service.id == "passport_photo") {
                            onNavigateToPassportMaker()
                        } else {
                            onNavigateToOrder(service.id)
                        }
                    }
                )
            }
        }

        // Bottom WhatsApp Callout Card
        item {
            Spacer(modifier = Modifier.height(16.dp))
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = WhatsAppGreen.copy(alpha = 0.1f)
                ),
                border = androidx.compose.foundation.BorderStroke(1.dp, WhatsAppGreen.copy(alpha = 0.4f))
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Text(
                        text = "📱 ঘরে বসেই প্রিন্ট ও অনলাইন কাজের ফাইল পাঠান",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "আপনার যেকোনো ডকুমেন্ট, অ্যাডমিট কার্ড বা ছবি আমাদের হোয়াটসঅ্যাপে পাঠান। সায়ন দা প্রিন্ট রেডি করে রাখবেন, দোকানে এসে নিমেষেই নিয়ে যান!",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Button(
                        onClick = {
                            viewModel.sendOrderViaWhatsApp(
                                context,
                                "নমস্কার সায়ন দা! আমি ${ShopInfo.SHOP_NAME_BN} এর কাস্টমার। আমি প্রিন্ট করার জন্য ফাইল পাঠাচ্ছি।"
                            )
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = WhatsAppGreen,
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "হোয়াটসঅ্যাপে ফাইল পাঠান (${ShopInfo.CONTACT_PHONE})",
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }

    // Service Detail Modal Dialog
    if (selectedDetail != null) {
        val service = selectedDetail!!
        AlertDialog(
            onDismissRequest = { viewModel.selectServiceDetail(null) },
            confirmButton = {
                Button(
                    onClick = {
                        val id = service.id
                        viewModel.selectServiceDetail(null)
                        onNavigateToOrder(id)
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = BrandBluePrimary,
                        contentColor = Color.White
                    )
                ) {
                    Text("অনলাইন অর্ডার দিন", fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { viewModel.selectServiceDetail(null) }) {
                    Text("বন্ধ করুন")
                }
            },
            title = {
                Column {
                    Text(
                        text = service.titleBn,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = service.titleEn,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            },
            text = {
                Column {
                    Text(
                        text = service.descriptionBn,
                        style = MaterialTheme.typography.bodyMedium,
                        lineHeight = 20.sp
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "মূল্য: ${service.priceRateBn}",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = BrandBluePrimary
                    )
                    if (service.keyFeatures.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = "প্রধান বৈশিষ্ট্য:",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold
                        )
                        service.keyFeatures.forEach { feature ->
                            Text(
                                text = "• $feature",
                                style = MaterialTheme.typography.bodySmall,
                                modifier = Modifier.padding(vertical = 2.dp)
                            )
                        }
                    }
                    if (service.requiredDocuments.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = "প্রয়োজনীয় নথিপত্র:",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold,
                            color = BrandTealSecondary
                        )
                        service.requiredDocuments.forEach { doc ->
                            Text(
                                text = "✓ $doc",
                                style = MaterialTheme.typography.bodySmall,
                                modifier = Modifier.padding(vertical = 2.dp)
                            )
                        }
                    }
                }
            },
            shape = RoundedCornerShape(20.dp)
        )
    }
}

@Composable
private fun QuickToolTile(
    titleBn: String,
    titleEn: String,
    icon: ImageVector,
    bgGradient: List<Color>,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .clickable { onClick() },
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Brush.verticalGradient(bgGradient))
                .padding(vertical = 12.dp, horizontal = 8.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Surface(
                    shape = CircleShape,
                    color = Color.White.copy(alpha = 0.25f),
                    modifier = Modifier.size(36.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = icon,
                            contentDescription = titleBn,
                            tint = Color.White,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = titleBn,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    maxLines = 1
                )
                Text(
                    text = titleEn,
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.White.copy(alpha = 0.8f),
                    fontSize = 9.sp,
                    maxLines = 1
                )
            }
        }
    }
}
