package com.example.ui.screens

import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddPhotoAlternate
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PhotoCamera
import androidx.compose.material.icons.filled.RestartAlt
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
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
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.ColorMatrix
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.example.data.model.ShopInfo
import com.example.ui.theme.BrandBlueDark
import com.example.ui.theme.BrandBluePrimary
import com.example.ui.theme.BrandGoldTertiary
import com.example.ui.theme.BrandTealSecondary
import com.example.ui.theme.WhatsAppGreen
import com.example.ui.viewmodel.MainViewModel
import com.example.ui.viewmodel.SheetLayout

@Composable
fun PassportPhotoScreen(
    viewModel: MainViewModel,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val config by viewModel.passportConfig.collectAsStateWithLifecycle()

    var showOrderDialog by remember { mutableStateOf(false) }
    var orderSuccessToken by remember { mutableStateOf<String?>(null) }
    var customerNameInput by remember { mutableStateOf("") }
    var customerPhoneInput by remember { mutableStateOf("") }

    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        if (uri != null) {
            viewModel.updatePassportImage(uri)
        }
    }

    // Color Matrix for Brightness and Contrast
    val colorMatrix = remember(config.brightness, config.contrast) {
        val b = (config.brightness - 1.0f) * 100f
        val c = config.contrast
        ColorMatrix(
            floatArrayOf(
                c, 0f, 0f, 0f, b,
                0f, c, 0f, 0f, b,
                0f, 0f, c, 0f, b,
                0f, 0f, 0f, 1f, 0f
            )
        )
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Studio Header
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
                        modifier = Modifier.size(48.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Default.PhotoCamera,
                                contentDescription = "Camera",
                                tint = Color.White,
                                modifier = Modifier.size(28.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = "পাসপোর্ট ফটো স্টুডিও",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Text(
                            text = "স্ট্যান্ডার্ড ৩.৫ সেমি x ৪.৫ সেমি • তাত্ক্ষণিক প্রিন্ট",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White.copy(alpha = 0.9f)
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }

        // Live Passport Frame Preview
        item {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "ফটো প্রিভিউ (Standard 3.5cm x 4.5cm)",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    // Passport Frame (Aspect Ratio 3.5:4.5 = 7:9)
                    Box(
                        modifier = Modifier
                            .width(175.dp)
                            .aspectRatio(7f / 9f)
                            .clip(RoundedCornerShape(4.dp))
                            .background(config.selectedBgColor)
                            .then(
                                if (config.hasBorder) Modifier.border(1.5.dp, Color.Black)
                                else Modifier.border(1.dp, Color.LightGray)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        if (config.imageUri != null) {
                            AsyncImage(
                                model = config.imageUri,
                                contentDescription = "Passport Photo",
                                modifier = Modifier.fillMaxSize(),
                                contentScale = ContentScale.Crop,
                                colorFilter = ColorFilter.colorMatrix(colorMatrix)
                            )
                        } else {
                            // Default Studio Silhouette
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Person,
                                    contentDescription = "Avatar Silhouette",
                                    tint = BrandBlueDark.copy(alpha = 0.6f),
                                    modifier = Modifier.size(90.dp)
                                )
                                Text(
                                    text = "ছবি সিলেক্ট করুন",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = BrandBlueDark.copy(alpha = 0.7f),
                                    fontWeight = FontWeight.Medium
                                )
                            }
                        }

                        // Corner Watermark / Dimension Marker
                        Surface(
                            shape = RoundedCornerShape(bottomStart = 4.dp),
                            color = Color.Black.copy(alpha = 0.5f),
                            modifier = Modifier.align(Alignment.TopEnd)
                        ) {
                            Text(
                                text = "3.5x4.5 cm",
                                color = Color.White,
                                fontSize = 9.sp,
                                modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // Pick / Change Photo Button
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Button(
                            onClick = { photoPickerLauncher.launch("image/*") },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = BrandBluePrimary,
                                contentColor = Color.White
                            ),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.AddPhotoAlternate,
                                contentDescription = "Pick Photo",
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = if (config.imageUri == null) "গ্যালারি থেকে ছবি নিন" else "ছবি পরিবর্তন করুন",
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp
                            )
                        }

                        if (config.imageUri != null) {
                            OutlinedButton(
                                onClick = {
                                    viewModel.updatePassportImage(null)
                                    viewModel.updatePassportBrightness(1.0f)
                                    viewModel.updatePassportContrast(1.0f)
                                },
                                shape = RoundedCornerShape(10.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.RestartAlt,
                                    contentDescription = "Reset",
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }

        // Background Color Selector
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
                        text = "১. ব্যাকগ্রাউন্ড কালার নির্বাচন করুন",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "বর্তমান ব্যাকগ্রাউন্ড: ${config.bgNameBn}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceAround
                    ) {
                        val bgOptions = listOf(
                            Triple(Color.White, "সাদা (White)", "অফিসিয়াল"),
                            Triple(Color(0xFF81D4FA), "আকাশি নীল (Cyan)", "চাকরি/ফর্ম"),
                            Triple(Color(0xFFFFCDD2), "হালকা লাল (Pink)", "এডমিশন"),
                            Triple(Color(0xFFE0E0E0), "গ্রে (Studio Gray)", "ক্ল্যাসিক"),
                            Triple(Color.Transparent, "অরিজিনাল (Natural)", "আসল")
                        )

                        bgOptions.forEach { (color, name, label) ->
                            val isSelected = config.selectedBgColor == color
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                modifier = Modifier.clickable {
                                    viewModel.updatePassportBgColor(color, name)
                                }
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(42.dp)
                                        .clip(CircleShape)
                                        .background(if (color == Color.Transparent) Color.LightGray else color)
                                        .border(
                                            width = if (isSelected) 3.dp else 1.dp,
                                            color = if (isSelected) BrandBluePrimary else Color.Gray.copy(alpha = 0.4f),
                                            shape = CircleShape
                                        ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    if (isSelected) {
                                        Icon(
                                            imageVector = Icons.Default.Check,
                                            contentDescription = "Selected",
                                            tint = if (color == Color.White || color == Color(0xFF81D4FA) || color == Color(0xFFFFCDD2)) BrandBlueDark else Color.White,
                                            modifier = Modifier.size(20.dp)
                                        )
                                    }
                                }
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = label,
                                    style = MaterialTheme.typography.labelSmall,
                                    fontSize = 10.sp,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                    color = if (isSelected) BrandBluePrimary else MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }

        // Adjustments & Border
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
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "২. আলো ও ফ্রেম অ্যাডজাস্টমেন্ট",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Icon(
                            imageVector = Icons.Default.Tune,
                            contentDescription = "Adjust",
                            tint = BrandTealSecondary
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Brightness
                    Text(
                        text = "উজ্জ্বলতা (Brightness): ${(config.brightness * 100).toInt()}%",
                        style = MaterialTheme.typography.bodySmall
                    )
                    Slider(
                        value = config.brightness,
                        onValueChange = { viewModel.updatePassportBrightness(it) },
                        valueRange = 0.5f..1.5f,
                        colors = SliderDefaults.colors(
                            thumbColor = BrandBluePrimary,
                            activeTrackColor = BrandBluePrimary
                        )
                    )

                    // Contrast
                    Text(
                        text = "কনট্রাস্ট (Contrast): ${(config.contrast * 100).toInt()}%",
                        style = MaterialTheme.typography.bodySmall
                    )
                    Slider(
                        value = config.contrast,
                        onValueChange = { viewModel.updatePassportContrast(it) },
                        valueRange = 0.6f..1.4f,
                        colors = SliderDefaults.colors(
                            thumbColor = BrandTealSecondary,
                            activeTrackColor = BrandTealSecondary
                        )
                    )

                    // Border switch
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = "ফটো বর্ডার (Thin Cut Border)",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.SemiBold
                            )
                            Text(
                                text = "কাটার সুবিধার জন্য চারধারে সরু কালো বর্ডার",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Switch(
                            checked = config.hasBorder,
                            onCheckedChange = { viewModel.togglePassportBorder(it) },
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = Color.White,
                                checkedTrackColor = BrandBluePrimary
                            )
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }

        // Layout & Sheet Selection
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
                        text = "৩. ফটোর কপি ও শীট লেআউট নির্বাচন",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    val layouts = SheetLayout.values()
                    layouts.forEach { layout ->
                        val isSelected = config.sheetLayout == layout
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = if (isSelected) BrandBluePrimary.copy(alpha = 0.1f) else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f),
                            border = if (isSelected) BorderStroke(1.5.dp, BrandBluePrimary) else BorderStroke(1.dp, MaterialTheme.colorScheme.surfaceVariant),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                                .clickable { viewModel.setSheetLayout(layout) }
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Box(
                                        modifier = Modifier
                                            .size(22.dp)
                                            .clip(CircleShape)
                                            .background(if (isSelected) BrandBluePrimary else Color.Transparent)
                                            .border(1.5.dp, if (isSelected) BrandBluePrimary else Color.Gray, CircleShape),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        if (isSelected) {
                                            Icon(
                                                imageVector = Icons.Default.Check,
                                                contentDescription = "Selected",
                                                tint = Color.White,
                                                modifier = Modifier.size(14.dp)
                                            )
                                        }
                                    }
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Column {
                                        Text(
                                            text = layout.titleBn,
                                            style = MaterialTheme.typography.labelLarge,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                        Text(
                                            text = "${layout.count}টি ফটো কপি • হাই গ্লসি পেপার",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }

                                Text(
                                    text = "₹${layout.price.toInt()}",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = BrandBluePrimary
                                )
                            }
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }

        // 4x6 Studio Sheet Visual Preview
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
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "প্রিন্ট শীট প্রিভিউ (${config.sheetLayout.count} Copies)",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(10.dp))

                    // Sheet Grid
                    Surface(
                        color = Color.White,
                        shape = RoundedCornerShape(6.dp),
                        border = BorderStroke(1.dp, Color.LightGray),
                        shadowElevation = 3.dp,
                        modifier = Modifier
                            .fillMaxWidth(0.9f)
                            .padding(8.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(8.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            val count = config.sheetLayout.count
                            val columns = if (count <= 4) 2 else 4
                            
                            val rows = (count + columns - 1) / columns
                            for (r in 0 until rows) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 3.dp),
                                    horizontalArrangement = Arrangement.SpaceEvenly
                                ) {
                                    for (c in 0 until columns) {
                                        val idx = r * columns + c
                                        if (idx < count) {
                                            Box(
                                                modifier = Modifier
                                                    .width(48.dp)
                                                    .aspectRatio(7f / 9f)
                                                    .background(config.selectedBgColor)
                                                    .border(
                                                        width = if (config.hasBorder) 1.dp else 0.5.dp,
                                                        color = if (config.hasBorder) Color.Black else Color.LightGray
                                                    ),
                                                contentAlignment = Alignment.Center
                                            ) {
                                                if (config.imageUri != null) {
                                                    AsyncImage(
                                                        model = config.imageUri,
                                                        contentDescription = null,
                                                        modifier = Modifier.fillMaxSize(),
                                                        contentScale = ContentScale.Crop,
                                                        colorFilter = ColorFilter.colorMatrix(colorMatrix)
                                                    )
                                                } else {
                                                    Icon(
                                                        imageVector = Icons.Default.Person,
                                                        contentDescription = null,
                                                        tint = Color.Gray,
                                                        modifier = Modifier.size(24.dp)
                                                    )
                                                }
                                            }
                                        } else {
                                            Spacer(modifier = Modifier.width(48.dp))
                                        }
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = "সায়ন অনলাইন সেন্টার • বাহুতালী, সুতি",
                                style = MaterialTheme.typography.labelSmall,
                                fontSize = 8.sp,
                                color = Color.Gray
                            )
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(20.dp))
        }

        // Action Buttons: Send to Shop via WhatsApp / Save Order
        item {
            Column(modifier = Modifier.fillMaxWidth()) {
                Button(
                    onClick = { showOrderDialog = true },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = WhatsAppGreen,
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp)
                ) {
                    Text(
                        text = "💬 সায়ন সেন্টারে প্রিন্ট অর্ডার পাঠান (₹${config.sheetLayout.price.toInt()})",
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedButton(
                    onClick = {
                        Toast.makeText(context, "পাসপোর্ট ফটো কনফিগারেশন সেভ হয়েছে! আপনি দোকানে এসে সরাসরি এটি প্রিন্ট নিতে পারেন।", Toast.LENGTH_LONG).show()
                    },
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(
                        imageVector = Icons.Default.Download,
                        contentDescription = "Save",
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "ডিভাইসে কনফিগারেশন রাখুন",
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
            Spacer(modifier = Modifier.height(30.dp))
        }
    }

    // Order Submission Dialog
    if (showOrderDialog) {
        AlertDialog(
            onDismissRequest = { showOrderDialog = false },
            title = {
                Text(
                    text = "পাসপোর্ট ফটো অর্ডার কনফার্মেশন",
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                Column {
                    Text(
                        text = "দোকান: ${ShopInfo.SHOP_NAME_BN} (বাহুতালী, সুতি)",
                        style = MaterialTheme.typography.bodySmall,
                        color = BrandBluePrimary,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "কপি: ${config.sheetLayout.titleBn} (${config.sheetLayout.count}টি ফটো)",
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Text(
                        text = "ব্যাকগ্রাউন্ড: ${config.bgNameBn}",
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Text(
                        text = "মোট আনুমানিক মূল্য: ₹${config.sheetLayout.price.toInt()}",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = BrandBluePrimary
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedTextField(
                        value = customerNameInput,
                        onValueChange = { customerNameInput = it },
                        label = { Text("আপনার নাম (Your Name)") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = customerPhoneInput,
                        onValueChange = { customerPhoneInput = it },
                        label = { Text("মোবাইল / WhatsApp নম্বর") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        val name = customerNameInput.ifBlank { "সম্মানীয় গ্রাহক" }
                        val phone = customerPhoneInput.ifBlank { "Not provided" }

                        viewModel.createOrder(
                            customerName = name,
                            customerPhone = phone,
                            serviceNameBn = "পাসপোর্ট সাইজ ফটো মেকার",
                            serviceNameEn = "Passport Size Photo",
                            details = "কপি সংখ্যা: ${config.sheetLayout.count} কপি (${config.sheetLayout.titleBn}), ব্যাকগ্রাউন্ড: ${config.bgNameBn}, বর্ডার: ${if (config.hasBorder) "হ্যাঁ" else "না"}",
                            quantity = config.sheetLayout.count,
                            estimatedCost = config.sheetLayout.price,
                            isUrgent = true,
                            colorOption = "কালার (Color Studio Print)",
                            paperSize = "4x6 Photo Sheet",
                            photoCopies = config.sheetLayout.count,
                            onSuccess = { _, token ->
                                orderSuccessToken = token
                                showOrderDialog = false

                                // Construct WhatsApp Message
                                val msg = "📸 *নতুন পাসপোর্ট ফটো অর্ডার (${ShopInfo.SHOP_NAME_BN})*\n" +
                                        "━━━━━━━━━━━━━━━━━━━\n" +
                                        "📌 টোকেন নম্বর: *$token*\n" +
                                        "👤 গ্রাহকের নাম: *$name*\n" +
                                        "📱 ফোন নম্বর: $phone\n" +
                                        "🖼️ ফটো সংখ্যা: ${config.sheetLayout.count}টি (${config.sheetLayout.titleBn})\n" +
                                        "🎨 ব্যাকগ্রাউন্ড: ${config.bgNameBn}\n" +
                                        "🔲 বর্ডার: ${if (config.hasBorder) "হ্যাঁ" else "না"}\n" +
                                        "💰 মোট মূল্য: *₹${config.sheetLayout.price.toInt()}*\n" +
                                        "📍 দোকান: বাহুতালী, সুতি, মুর্শিদাবাদ\n" +
                                        "━━━━━━━━━━━━━━━━━━━\n" +
                                        "সায়ন দা, আমি অ্যাপ থেকে এই পাসপোর্ট ফটোটি প্রিন্ট করার জন্য অর্ডার পাঠাচ্ছি। ছবি হোয়াটসঅ্যাপে পাঠাচ্ছি।"

                                viewModel.sendOrderViaWhatsApp(context, msg)
                            }
                        )
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = WhatsAppGreen,
                        contentColor = Color.White
                    )
                ) {
                    Text("হোয়াটসঅ্যাপে অর্ডার পাঠান", fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showOrderDialog = false }) {
                    Text("বাতিল")
                }
            },
            shape = RoundedCornerShape(18.dp)
        )
    }

    // Success Confirmation Dialog
    if (orderSuccessToken != null) {
        AlertDialog(
            onDismissRequest = { orderSuccessToken = null },
            icon = {
                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = "Success",
                    tint = BrandTealSecondary,
                    modifier = Modifier.size(48.dp)
                )
            },
            title = {
                Text(
                    text = "অর্ডার সফলভাবে তৈরি হয়েছে!",
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
            },
            text = {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "আপনার অর্ডার টোকেন নম্বর:",
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Text(
                        text = orderSuccessToken!!,
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = BrandBluePrimary,
                        modifier = Modifier.padding(vertical = 6.dp)
                    )
                    Text(
                        text = "অর্ডারটি সায়ন সেখ (বাহুতালী) এর কাছে সফলভাবে সাবমিট হয়েছে। আপনি 'অর্ডার হিস্ট্রি' ট্যাবে এর স্ট্যাটাস দেখতে পারেন।",
                        style = MaterialTheme.typography.bodySmall,
                        textAlign = TextAlign.Center,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = { orderSuccessToken = null },
                    colors = ButtonDefaults.buttonColors(containerColor = BrandBluePrimary)
                ) {
                    Text("ঠিক আছে")
                }
            },
            shape = RoundedCornerShape(18.dp)
        )
    }
}
