package com.example.ui.screens

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.TravelExplore
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.ShopInfo
import com.example.ui.theme.BrandBlueDark
import com.example.ui.theme.BrandBluePrimary
import com.example.ui.theme.BrandGoldTertiary
import com.example.ui.theme.BrandTealSecondary
import com.example.ui.theme.WhatsAppGreen
import com.example.ui.viewmodel.MainViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OrderServiceScreen(
    viewModel: MainViewModel,
    initialServiceId: String? = null,
    onNavigateToHistory: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    val initialService = remember(initialServiceId) {
        ShopInfo.SERVICES.find { it.id == initialServiceId } ?: ShopInfo.SERVICES[1] // Default: Document print
    }

    var selectedService by remember { mutableStateOf(initialService) }
    var serviceDropdownExpanded by remember { mutableStateOf(false) }
    var serviceSearchFilter by remember { mutableStateOf("") }

    var customerName by remember { mutableStateOf("") }
    var customerPhone by remember { mutableStateOf("") }
    var pageQuantity by remember { mutableIntStateOf(2) }
    var colorOption by remember { mutableStateOf("ব্ল্যাক অ্যান্ড হোয়াইট (B&W)") }
    var paperSize by remember { mutableStateOf("A4 (75 GSM)") }
    var notesAndDetails by remember { mutableStateOf("") }
    var isUrgent by remember { mutableStateOf(false) }

    var successToken by remember { mutableStateOf<String?>(null) }

    val filteredServicesList = remember(serviceSearchFilter) {
        if (serviceSearchFilter.isBlank()) {
            ShopInfo.SERVICES
        } else {
            val q = serviceSearchFilter.trim()
            ShopInfo.SERVICES.filter {
                it.titleBn.contains(q, ignoreCase = true) ||
                        it.titleEn.contains(q, ignoreCase = true) ||
                        it.descriptionBn.contains(q, ignoreCase = true) ||
                        it.priceRateBn.contains(q, ignoreCase = true) ||
                        it.keyFeatures.any { feat -> feat.contains(q, ignoreCase = true) }
            }
        }
    }

    // Cost estimation logic
    val estimatedCost = remember(selectedService, pageQuantity, colorOption, paperSize, isUrgent) {
        val baseRate = when (selectedService.id) {
            "print_anything" -> if (colorOption.contains("কালার")) 10.0 else 3.0
            "xerox_copier" -> if (colorOption.contains("কালার")) 8.0 else 2.0
            "aadhaar_service" -> if (paperSize.contains("PVC")) 50.0 else 20.0
            "pan_card" -> 130.0
            "lamination" -> if (paperSize.contains("ID")) 10.0 else 20.0
            "online_forms" -> 60.0
            "voter_ration_services" -> 50.0
            "land_porcha" -> 40.0
            "money_aeps" -> 10.0
            else -> selectedService.startingPrice
        }
        val cost = (baseRate * pageQuantity.coerceAtLeast(1))
        val urgentFee = if (isUrgent) 10.0 else 0.0
        cost + urgentFee
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Top Header
        item {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = BrandBluePrimary),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "অনলাইন কাজের অর্ডার ও বুকিং",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                            Text(
                                text = "${ShopInfo.SHOP_NAME_BN} • বাহুতালী বাজার",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.White.copy(alpha = 0.9f)
                            )
                        }

                        // Search existing booking button
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = Color.White.copy(alpha = 0.2f),
                            modifier = Modifier
                                .clickable { onNavigateToHistory() }
                                .padding(2.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Search,
                                    contentDescription = "Search Bookings",
                                    tint = Color.White,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = "বুকিং ট্র্যাকিং",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                            }
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(14.dp))
        }

        // Service Search & Selection Card
        item {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Text(
                        text = "১. সেবার ধরন নির্বাচন বা সার্চ করুন",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))

                    // Live Service Search Input Field
                    OutlinedTextField(
                        value = serviceSearchFilter,
                        onValueChange = {
                            serviceSearchFilter = it
                            if (it.isNotBlank()) {
                                serviceDropdownExpanded = true
                            }
                        },
                        placeholder = {
                            Text(
                                text = "সেবা খুঁজুন (যেমন: ফটো, জেরক্স, আধার, প্যান)...",
                                style = MaterialTheme.typography.bodySmall
                            )
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Search,
                                contentDescription = "Search Service",
                                tint = BrandBluePrimary
                            )
                        },
                        trailingIcon = {
                            if (serviceSearchFilter.isNotBlank()) {
                                IconButton(onClick = { serviceSearchFilter = "" }) {
                                    Icon(
                                        imageVector = Icons.Default.Close,
                                        contentDescription = "Clear",
                                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = BrandBluePrimary,
                            unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    // Popular Quick Chips
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        val popularServices = listOf(
                            "পাসপোর্ট ছবি" to "passport_photo",
                            "জেরক্স ও ফটোকপি" to "xerox_copier",
                            "আধার সেবা" to "aadhaar_service",
                            "প্যান কার্ড" to "pan_card",
                            "ল্যামিনেশন" to "lamination",
                            "অনলাইন ফর্ম" to "online_forms",
                            "জমির পরচা" to "land_porcha"
                        )
                        popularServices.forEach { (label, svcId) ->
                            val isSelected = selectedService.id == svcId
                            FilterChip(
                                selected = isSelected,
                                onClick = {
                                    ShopInfo.SERVICES.find { it.id == svcId }?.let {
                                        selectedService = it
                                        serviceSearchFilter = ""
                                        serviceDropdownExpanded = false
                                    }
                                },
                                label = { Text(label, fontSize = 11.sp) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = BrandBluePrimary,
                                    selectedLabelColor = Color.White
                                ),
                                shape = RoundedCornerShape(8.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Dropdown Selector with Filtered Results
                    ExposedDropdownMenuBox(
                        expanded = serviceDropdownExpanded,
                        onExpandedChange = { serviceDropdownExpanded = !serviceDropdownExpanded },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        OutlinedTextField(
                            value = selectedService.titleBn,
                            onValueChange = {},
                            readOnly = true,
                            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = serviceDropdownExpanded) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .menuAnchor(MenuAnchorType.PrimaryNotEditable),
                            shape = RoundedCornerShape(12.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = BrandBluePrimary,
                                unfocusedBorderColor = MaterialTheme.colorScheme.surfaceVariant
                            )
                        )

                        ExposedDropdownMenu(
                            expanded = serviceDropdownExpanded,
                            onDismissRequest = { serviceDropdownExpanded = false }
                        ) {
                            if (filteredServicesList.isEmpty()) {
                                DropdownMenuItem(
                                    text = {
                                        Text(
                                            text = "‘$serviceSearchFilter’ নামে কোনো সেবা মেলেনি",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = Color.Gray
                                        )
                                    },
                                    onClick = { serviceDropdownExpanded = false }
                                )
                            } else {
                                filteredServicesList.forEach { service ->
                                    DropdownMenuItem(
                                        text = {
                                            Column {
                                                Text(
                                                    text = service.titleBn,
                                                    fontWeight = FontWeight.Bold,
                                                    fontSize = 14.sp
                                                )
                                                Text(
                                                    text = "${service.priceRateBn} • ${service.category.titleBn}",
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = BrandBluePrimary
                                                )
                                            }
                                        },
                                        onClick = {
                                            selectedService = service
                                            serviceSearchFilter = ""
                                            serviceDropdownExpanded = false
                                        }
                                    )
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    // Selected service info badge
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = BrandBluePrimary.copy(alpha = 0.08f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Info,
                                contentDescription = "Info",
                                tint = BrandBluePrimary,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "${selectedService.descriptionBn} (${selectedService.priceRateBn})",
                                style = MaterialTheme.typography.labelSmall,
                                color = BrandBluePrimary,
                                maxLines = 2
                            )
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }

        // Customization Options (Quantity, Color, Paper)
        item {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Text(
                        text = "২. কাজের পরিমাপ ও অপশন",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    // Quantity Counter
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = "পৃষ্ঠা / কপি সংখ্যা (Quantity)",
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.SemiBold
                            )
                            Text(
                                text = "কতগুলো পৃষ্ঠা বা কপি লাগবে",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Surface(
                                shape = CircleShape,
                                color = MaterialTheme.colorScheme.surfaceVariant,
                                modifier = Modifier
                                    .size(36.dp)
                                    .clickable { if (pageQuantity > 1) pageQuantity-- }
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(imageVector = Icons.Default.Remove, contentDescription = "Minus")
                                }
                            }

                            Text(
                                text = "$pageQuantity",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 16.dp)
                            )

                            Surface(
                                shape = CircleShape,
                                color = BrandBluePrimary,
                                contentColor = Color.White,
                                modifier = Modifier
                                    .size(36.dp)
                                    .clickable { pageQuantity++ }
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(imageVector = Icons.Default.Add, contentDescription = "Add")
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // Color Choice
                    Text(
                        text = "প্রিন্টের রঙ (Print Mode):",
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        val colorOptions = listOf(
                            "ব্ল্যাক অ্যান্ড হোয়াইট (B&W)",
                            "কালার প্রিন্ট (Color)"
                        )
                        colorOptions.forEach { opt ->
                            val isSelected = colorOption == opt
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = if (isSelected) BrandBluePrimary.copy(alpha = 0.12f) else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f),
                                border = androidx.compose.foundation.BorderStroke(
                                    width = if (isSelected) 1.5.dp else 1.dp,
                                    color = if (isSelected) BrandBluePrimary else Color.Transparent
                                ),
                                modifier = Modifier
                                    .weight(1f)
                                    .clickable { colorOption = opt }
                            ) {
                                Text(
                                    text = opt,
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                    color = if (isSelected) BrandBluePrimary else MaterialTheme.colorScheme.onSurface,
                                    textAlign = TextAlign.Center,
                                    modifier = Modifier.padding(vertical = 10.dp, horizontal = 6.dp)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // Paper / Media Size
                    Text(
                        text = "কাগজ বা কার্ডের ধরন (Paper / Media):",
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        val papers = listOf("A4 (75 GSM)", "Legal সাইজ", "PVC প্লাস্টিক কার্ড", "গ্লসি ফটো পেপার")
                        papers.forEach { paper ->
                            val isSelected = paperSize == paper
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = if (isSelected) BrandTealSecondary.copy(alpha = 0.15f) else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f),
                                border = androidx.compose.foundation.BorderStroke(
                                    width = if (isSelected) 1.5.dp else 1.dp,
                                    color = if (isSelected) BrandTealSecondary else Color.Transparent
                                ),
                                modifier = Modifier
                                    .weight(1f)
                                    .clickable { paperSize = paper }
                            ) {
                                Text(
                                    text = paper,
                                    fontSize = 11.sp,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                    color = if (isSelected) BrandTealSecondary else MaterialTheme.colorScheme.onSurface,
                                    textAlign = TextAlign.Center,
                                    modifier = Modifier.padding(vertical = 8.dp, horizontal = 2.dp)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Urgent Checkbox
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { isUrgent = !isUrgent }
                    ) {
                        Checkbox(
                            checked = isUrgent,
                            onCheckedChange = { isUrgent = it },
                            colors = CheckboxDefaults.colors(checkedColor = BrandGoldTertiary)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Column {
                            Text(
                                text = "জরুরি ডেলিভারি (Urgent 15-Min Delivery)",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = if (isUrgent) BrandGoldTertiary else MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "দোকানে পৌঁছানোর সাথে সাথেই অগ্রাধিকার ভিত্তিতে কাজ হবে (+₹১০)",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }

        // Customer Details & Notes
        item {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Text(
                        text = "৩. গ্রাহকের যোগাযোগের তথ্য ও নির্দেশ",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedTextField(
                        value = customerName,
                        onValueChange = { customerName = it },
                        label = { Text("আপনার নাম (Customer Name)") },
                        placeholder = { Text("যেমন: রবিউল ইসলাম") },
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    OutlinedTextField(
                        value = customerPhone,
                        onValueChange = { customerPhone = it },
                        label = { Text("মোবাইল / WhatsApp নম্বর") },
                        placeholder = { Text("যেমন: 9876543210") },
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    OutlinedTextField(
                        value = notesAndDetails,
                        onValueChange = { notesAndDetails = it },
                        label = { Text("কাজের বিস্তারিত / কোনো বিশেষ নির্দেশ (Notes)") },
                        placeholder = { Text("যেমন: আধার কার্ডের ফ্রন্ট ও ব্যাক একসাথে প্রিন্ট করে লেমিনেশন করে দেবেন।") },
                        minLines = 2,
                        maxLines = 4,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }

        // Price Summary & Order Actions
        item {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = BrandBlueDark
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = "আনুমানিক মোট মূল্য:",
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color.White.copy(alpha = 0.85f)
                            )
                            Text(
                                text = "₹${estimatedCost.toInt()}",
                                style = MaterialTheme.typography.headlineLarge,
                                fontWeight = FontWeight.Bold,
                                color = BrandGoldTertiary
                            )
                        }

                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = Color.White.copy(alpha = 0.15f)
                        ) {
                            Text(
                                text = "${pageQuantity}টি কপি",
                                style = MaterialTheme.typography.labelMedium,
                                color = Color.White,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // Primary WhatsApp Submit Button
                    Button(
                        onClick = {
                            val name = customerName.ifBlank { "সম্মানীয় গ্রাহক" }
                            val phone = customerPhone.ifBlank { "Not provided" }
                            val notes = notesAndDetails.ifBlank { "কোনো বিশেষ নির্দেশ নেই" }

                            viewModel.createOrder(
                                customerName = name,
                                customerPhone = phone,
                                serviceNameBn = selectedService.titleBn,
                                serviceNameEn = selectedService.titleEn,
                                details = "কপি: $pageQuantity, মোড: $colorOption, পেপার: $paperSize, নোট: $notes",
                                quantity = pageQuantity,
                                estimatedCost = estimatedCost,
                                isUrgent = isUrgent,
                                colorOption = colorOption,
                                paperSize = paperSize,
                                onSuccess = { _, token ->
                                    successToken = token

                                    // Construct Rich WhatsApp Message for Sayon Saikh
                                    val orderMsg = "🖨️ *নতুন কাজের অর্ডার (${ShopInfo.SHOP_NAME_BN})*\n" +
                                            "━━━━━━━━━━━━━━━━━━━\n" +
                                            "📌 টোকেন নম্বর: *$token*\n" +
                                            "🛠️ কাজের ধরন: *${selectedService.titleBn}*\n" +
                                            "👤 গ্রাহকের নাম: *$name*\n" +
                                            "📱 ফোন: $phone\n" +
                                            "📄 পৃষ্ঠা/কপি: $pageQuantity টি\n" +
                                            "🎨 মোড: $colorOption\n" +
                                            "📑 কাগজ/কার্ড: $paperSize\n" +
                                            "⚡ জরুরি: ${if (isUrgent) "হ্যাঁ (Urgent)" else "স্বাভাবিক"}\n" +
                                            "📝 নির্দেশ: $notes\n" +
                                            "💰 আনুমানিক মূল্য: *₹${estimatedCost.toInt()}*\n" +
                                            "━━━━━━━━━━━━━━━━━━━\n" +
                                            "দোকানের ঠিকানা: বাহুতালী বাজার (সুতি ব্লক), মুর্শিদাবাদ\n" +
                                            "সায়ন দা, আমি অ্যাপ থেকে এই অর্ডারটি পাঠাচ্ছি। ফাইল থাকলে নিচে এটাচ করছি।"

                                    viewModel.sendOrderViaWhatsApp(context, orderMsg)
                                }
                            )
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = WhatsAppGreen,
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Send,
                            contentDescription = "Send",
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "সরাসরি হোয়াটসঅ্যাপে অর্ডার পাঠান",
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(30.dp))
        }
    }

    // Success Dialog
    if (successToken != null) {
        AlertDialog(
            onDismissRequest = { successToken = null },
            icon = {
                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = "Success",
                    tint = BrandTealSecondary,
                    modifier = Modifier.size(44.dp)
                )
            },
            title = {
                Text(
                    text = "অর্ডার সফলভাবে জমা হয়েছে!",
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
            },
            text = {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "আপনার টোকেন নম্বর:",
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Text(
                        text = successToken!!,
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = BrandBluePrimary,
                        modifier = Modifier.padding(vertical = 4.dp)
                    )
                    Text(
                        text = "সায়ন সেখ (বাহুতালী) আপনার অর্ডারের কাজ প্রস্তুত করে রাখবেন। দোকানে এসে টোকেন দেখালেই আপনার প্রিন্ট পেয়ে যাবেন।",
                        style = MaterialTheme.typography.bodySmall,
                        textAlign = TextAlign.Center,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        successToken = null
                        onNavigateToHistory()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = BrandBluePrimary)
                ) {
                    Text("অর্ডার হিস্ট্রি দেখুন")
                }
            },
            dismissButton = {
                TextButton(onClick = { successToken = null }) {
                    Text("বন্ধ করুন")
                }
            },
            shape = RoundedCornerShape(18.dp)
        )
    }
}
