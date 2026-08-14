package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.TrackChanges
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.model.OrderEntity
import com.example.data.model.OrderStatus
import com.example.data.model.ShopInfo
import com.example.ui.theme.BrandBlueDark
import com.example.ui.theme.BrandBluePrimary
import com.example.ui.theme.BrandGoldTertiary
import com.example.ui.theme.BrandTealSecondary
import com.example.ui.theme.StatusCompleted
import com.example.ui.theme.StatusPending
import com.example.ui.theme.StatusProcessing
import com.example.ui.theme.WhatsAppGreen
import com.example.ui.viewmodel.MainViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun OrderHistoryScreen(
    viewModel: MainViewModel,
    onNavigateToNewOrder: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val orders by viewModel.allOrders.collectAsStateWithLifecycle()
    val searchQuery by viewModel.orderSearchQuery.collectAsStateWithLifecycle()
    val selectedFilter by viewModel.selectedOrderTagFilter.collectAsStateWithLifecycle()

    var selectedOrderForReceipt by remember { mutableStateOf<OrderEntity?>(null) }
    var orderToDelete by remember { mutableStateOf<OrderEntity?>(null) }

    val filteredOrders = remember(orders, selectedFilter, searchQuery) {
        orders.filter { order ->
            val matchesFilter = when (selectedFilter) {
                "PENDING" -> order.status == OrderStatus.PENDING
                "PROCESSING" -> order.status == OrderStatus.PROCESSING
                "READY" -> order.status == OrderStatus.READY
                "COMPLETED" -> order.status == OrderStatus.COMPLETED
                "URGENT" -> order.isUrgent
                else -> true
            }

            val query = searchQuery.trim()
            val matchesSearch = if (query.isBlank()) {
                true
            } else {
                order.tokenNumber.contains(query, ignoreCase = true) ||
                        order.customerName.contains(query, ignoreCase = true) ||
                        order.customerPhone.contains(query, ignoreCase = true) ||
                        order.serviceNameBn.contains(query, ignoreCase = true) ||
                        order.serviceNameEn.contains(query, ignoreCase = true) ||
                        order.details.contains(query, ignoreCase = true) ||
                        order.status.titleBn.contains(query, ignoreCase = true)
            }

            matchesFilter && matchesSearch
        }
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Header
        item {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = BrandBluePrimary),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = CircleShape,
                        color = Color.White.copy(alpha = 0.2f),
                        modifier = Modifier.size(44.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Default.History,
                                contentDescription = "History",
                                tint = Color.White,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = "বুকিং ও অর্ডার ট্র্যাকিং",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Text(
                            text = "মোট বুকিং: ${orders.size}টি • সায়ন অনলাইন সেন্টার (বাহুতালী)",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White.copy(alpha = 0.9f)
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(14.dp))
        }

        // Search Bar for Booking / Order lookup
        item {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { viewModel.setOrderSearchQuery(it) },
                placeholder = {
                    Text(
                        text = "টোকেন নম্বর, নাম, ফোন বা কাজের নাম দিয়ে খুঁজুন...",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.8f)
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Search Bookings",
                        tint = BrandBluePrimary
                    )
                },
                trailingIcon = {
                    if (searchQuery.isNotBlank()) {
                        IconButton(onClick = { viewModel.setOrderSearchQuery("") }) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "Clear Search",
                                tint = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = BrandBluePrimary,
                    unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant,
                    focusedContainerColor = MaterialTheme.colorScheme.surface,
                    unfocusedContainerColor = MaterialTheme.colorScheme.surface
                ),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(12.dp))
        }

        // Status & Quick Filter Chips
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                val pendingCount = orders.count { it.status == OrderStatus.PENDING }
                val procCount = orders.count { it.status == OrderStatus.PROCESSING }
                val readyCount = orders.count { it.status == OrderStatus.READY }
                val urgentCount = orders.count { it.isUrgent }

                val filters = listOf(
                    "ALL" to "সব বুকিং (${orders.size})",
                    "PENDING" to "অপেক্ষমান ($pendingCount)",
                    "PROCESSING" to "চলছে ($procCount)",
                    "READY" to "প্রস্তুত ($readyCount)",
                    "URGENT" to "জরুরি কাজ ($urgentCount)",
                    "COMPLETED" to "সম্পন্ন"
                )
                filters.forEach { (key, label) ->
                    val isSelected = selectedFilter == key
                    FilterChip(
                        selected = isSelected,
                        onClick = { viewModel.setSelectedOrderTagFilter(key) },
                        label = { Text(label, fontSize = 12.sp, fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = if (key == "URGENT") BrandGoldTertiary else BrandBluePrimary,
                            selectedLabelColor = Color.White
                        ),
                        shape = RoundedCornerShape(10.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
        }

        // Search feedback badge if searching
        if (searchQuery.isNotBlank() || selectedFilter != "ALL") {
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 4.dp, vertical = 2.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "🔎 পাওয়া গেছে: ${filteredOrders.size}টি বুকিং",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = BrandBluePrimary
                    )

                    if (searchQuery.isNotBlank() || selectedFilter != "ALL") {
                        TextButton(
                            onClick = {
                                viewModel.setOrderSearchQuery("")
                                viewModel.setSelectedOrderTagFilter("ALL")
                            }
                        ) {
                            Text("ফিল্টার মুছুন", fontSize = 12.sp, color = Color.Red.copy(alpha = 0.8f))
                        }
                    }
                }
                Spacer(modifier = Modifier.height(6.dp))
            }
        }

        // Empty state
        if (filteredOrders.isEmpty()) {
            item {
                Spacer(modifier = Modifier.height(30.dp))
                Icon(
                    imageVector = if (searchQuery.isNotBlank()) Icons.Default.Search else Icons.Default.ReceiptLong,
                    contentDescription = null,
                    tint = Color.Gray.copy(alpha = 0.5f),
                    modifier = Modifier.size(64.dp)
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = if (searchQuery.isNotBlank()) "‘$searchQuery’ সম্পর্কিত কোনো বুকিং পাওয়া যায়নি" else "কোনো বুকিং অর্ডার পাওয়া যায়নি",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = if (searchQuery.isNotBlank()) "টোকেন নম্বর বা নাম সঠিক আছে কিনা যাচাই করুন" else "নতুন প্রিন্ট বা অনলাইন কাজের জন্য অর্ডার জমা দিন",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(16.dp))
                if (searchQuery.isNotBlank()) {
                    Button(
                        onClick = { viewModel.setOrderSearchQuery("") },
                        colors = ButtonDefaults.buttonColors(containerColor = BrandBluePrimary)
                    ) {
                        Text("সমস্ত বুকিং দেখুন")
                    }
                } else {
                    Button(
                        onClick = onNavigateToNewOrder,
                        colors = ButtonDefaults.buttonColors(containerColor = BrandBluePrimary)
                    ) {
                        Text("নতুন বুকিং / অর্ডার করুন")
                    }
                }
                Spacer(modifier = Modifier.height(40.dp))
            }
        } else {
            items(filteredOrders, key = { it.id }) { order ->
                OrderCardItem(
                    order = order,
                    onViewReceipt = { selectedOrderForReceipt = order },
                    onDelete = { orderToDelete = order },
                    onShareWhatsApp = {
                        val shareMsg = "🧾 *অর্ডার রসিদ (${ShopInfo.SHOP_NAME_BN})*\n" +
                                "━━━━━━━━━━━━━━━━━━━\n" +
                                "📌 টোকেন নম্বর: *${order.tokenNumber}*\n" +
                                "🛠️ কাজের নাম: *${order.serviceNameBn}*\n" +
                                "👤 গ্রাহক: ${order.customerName}\n" +
                                "📱 মোবাইল: ${order.customerPhone}\n" +
                                "📄 বিস্তারিত: ${order.details}\n" +
                                "💰 মূল্য: *₹${order.estimatedCost.toInt()}*\n" +
                                "📊 স্ট্যাটাস: *${order.status.titleBn}*\n" +
                                "📍 বাহুতালী বাজার, সুতি, মুর্শিদাবাদ"

                        viewModel.sendOrderViaWhatsApp(context, shareMsg)
                    },
                    onStatusChange = { newStatus ->
                        viewModel.updateOrderStatus(order.id, newStatus)
                    }
                )
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }

    // Receipt Dialog
    if (selectedOrderForReceipt != null) {
        val order = selectedOrderForReceipt!!
        val dateFormatted = SimpleDateFormat("dd/MM/yyyy hh:mm a", Locale.getDefault()).format(Date(order.orderTimestamp))

        AlertDialog(
            onDismissRequest = { selectedOrderForReceipt = null },
            title = {
                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = ShopInfo.SHOP_NAME_BN,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = BrandBluePrimary
                    )
                    Text(
                        text = "ডিজিটাল ক্যাশ মেমো / টোকেন স্লিপ",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            },
            text = {
                Column(modifier = Modifier.fillMaxWidth()) {
                    HorizontalDivider()
                    Spacer(modifier = Modifier.height(8.dp))

                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("টোকেন নং:", fontWeight = FontWeight.Bold)
                        Text(order.tokenNumber, fontWeight = FontWeight.Bold, color = BrandBluePrimary)
                    }
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("তারিখ:", style = MaterialTheme.typography.bodySmall)
                        Text(dateFormatted, style = MaterialTheme.typography.bodySmall)
                    }
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("গ্রাহকের নাম:", style = MaterialTheme.typography.bodySmall)
                        Text(order.customerName, style = MaterialTheme.typography.bodySmall)
                    }
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("কাজের নাম:", style = MaterialTheme.typography.bodySmall)
                        Text(order.serviceNameBn, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold)
                    }
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("পরিমাণ:", style = MaterialTheme.typography.bodySmall)
                        Text("${order.quantity}টি কপি / পেজ", style = MaterialTheme.typography.bodySmall)
                    }

                    Spacer(modifier = Modifier.height(6.dp))
                    Text("বিস্তারিত নির্দেশ: ${order.details}", style = MaterialTheme.typography.bodySmall, color = Color.Gray)

                    Spacer(modifier = Modifier.height(8.dp))
                    HorizontalDivider()
                    Spacer(modifier = Modifier.height(8.dp))

                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("মোট প্রদেয় মূল্য:", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text("₹${order.estimatedCost.toInt()}", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = BrandBlueDark)
                    }

                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "ঠিকানা: ${ShopInfo.FULL_ADDRESS_BN}\nমোবাইল: ${ShopInfo.CONTACT_PHONE}",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.Gray,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        val shareMsg = "🧾 *ডিজিটাল রসিদ (${ShopInfo.SHOP_NAME_BN})*\n" +
                                "টোকেন: ${order.tokenNumber}\n" +
                                "গ্রাহক: ${order.customerName}\n" +
                                "কাজ: ${order.serviceNameBn}\n" +
                                "মূল্য: ₹${order.estimatedCost.toInt()}\n" +
                                "স্ট্যাটাস: ${order.status.titleBn}"
                        viewModel.sendOrderViaWhatsApp(context, shareMsg)
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = WhatsAppGreen)
                ) {
                    Text("হোয়াটসঅ্যাপে শেয়ার")
                }
            },
            dismissButton = {
                TextButton(onClick = { selectedOrderForReceipt = null }) {
                    Text("বন্ধ করুন")
                }
            },
            shape = RoundedCornerShape(18.dp)
        )
    }

    // Delete Confirmation Dialog
    if (orderToDelete != null) {
        AlertDialog(
            onDismissRequest = { orderToDelete = null },
            title = { Text("অর্ডার মুছে ফেলবেন?") },
            text = { Text("টোকেন ${orderToDelete!!.tokenNumber} এর হিস্ট্রি মুছে ফেলা হবে।") },
            confirmButton = {
                Button(
                    onClick = {
                        viewModel.deleteOrder(orderToDelete!!)
                        orderToDelete = null
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Red)
                ) {
                    Text("মুছে ফেলুন")
                }
            },
            dismissButton = {
                TextButton(onClick = { orderToDelete = null }) {
                    Text("বাতিল")
                }
            }
        )
    }
}

@Composable
private fun OrderCardItem(
    order: OrderEntity,
    onViewReceipt: () -> Unit,
    onDelete: () -> Unit,
    onShareWhatsApp: () -> Unit,
    onStatusChange: (OrderStatus) -> Unit
) {
    val dateFormatted = SimpleDateFormat("dd MMM, hh:mm a", Locale.getDefault()).format(Date(order.orderTimestamp))

    val statusColor = when (order.status) {
        OrderStatus.PENDING -> StatusPending
        OrderStatus.PROCESSING -> StatusProcessing
        OrderStatus.READY -> BrandTealSecondary
        OrderStatus.COMPLETED -> StatusCompleted
        OrderStatus.CANCELLED -> Color.Gray
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp)
        ) {
            // Header Row: Token + Status
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = order.tokenNumber,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = BrandBluePrimary
                    )
                    if (order.isUrgent) {
                        Spacer(modifier = Modifier.width(6.dp))
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = BrandGoldTertiary.copy(alpha = 0.2f)
                        ) {
                            Text(
                                text = "জরুরি",
                                style = MaterialTheme.typography.labelSmall,
                                color = BrandGoldTertiary,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp)
                            )
                        }
                    }
                }

                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = statusColor.copy(alpha = 0.15f)
                ) {
                    Text(
                        text = order.status.titleBn,
                        style = MaterialTheme.typography.labelSmall,
                        color = statusColor,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Service Title & Details
            Text(
                text = order.serviceNameBn,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = order.details,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Date & Amount
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "সময়: $dateFormatted",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = "₹${order.estimatedCost.toInt()}",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = BrandBlueDark
                )
            }

            Spacer(modifier = Modifier.height(10.dp))
            HorizontalDivider()
            Spacer(modifier = Modifier.height(6.dp))

            // Actions Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    TextButton(onClick = onViewReceipt) {
                        Text("রসিদ দেখুন", fontSize = 12.sp)
                    }
                    TextButton(onClick = onShareWhatsApp) {
                        Icon(imageVector = Icons.Default.Share, contentDescription = null, modifier = Modifier.size(14.dp))
                        Spacer(modifier = Modifier.width(3.dp))
                        Text("শেয়ার", fontSize = 12.sp)
                    }
                }

                IconButton(onClick = onDelete, modifier = Modifier.size(28.dp)) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = "Delete",
                        tint = Color.Gray,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}
