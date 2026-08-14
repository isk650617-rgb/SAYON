package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.model.ShopInfo
import com.example.ui.theme.BrandBlueDark
import com.example.ui.theme.BrandBluePrimary
import com.example.ui.theme.BrandGoldTertiary
import com.example.ui.theme.BrandTealSecondary
import com.example.ui.theme.WhatsAppGreen
import com.example.ui.viewmodel.MainViewModel

@Composable
fun PriceCalculatorScreen(
    viewModel: MainViewModel,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val calc by viewModel.calcState.collectAsStateWithLifecycle()

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Screen Header
        item {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.Transparent),
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.horizontalGradient(
                                listOf(BrandBlueDark, BrandBluePrimary)
                            )
                        )
                        .padding(18.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = Color.White.copy(alpha = 0.2f),
                            modifier = Modifier.size(48.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Default.Calculate,
                                    contentDescription = "Calculator",
                                    tint = Color.White,
                                    modifier = Modifier.size(28.dp)
                                )
                            }
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = "মূল্য তালিকা ও রেট ক্যালকুলেটর",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                            Text(
                                text = "সঠিক ও সাশ্রয়ী দামের স্বচ্ছ হিসাব",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.White.copy(alpha = 0.9f)
                            )
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }

        // Live Total Floating Card
        item {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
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
                        Column {
                            Text(
                                text = "মোট আনুমানিক খরচ (Grand Total):",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = "₹${calc.grandTotal.toInt()}",
                                style = MaterialTheme.typography.headlineLarge,
                                fontWeight = FontWeight.Bold,
                                color = BrandBluePrimary
                            )
                        }

                        OutlinedButton(
                            onClick = { viewModel.resetCalculator() },
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Refresh,
                                contentDescription = "Reset",
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("রিসেট", fontSize = 12.sp)
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // WhatsApp Instant Share Breakdown Button
                    Button(
                        onClick = {
                            val breakdownMsg = "📊 *কাজের খরচ হিসাব ও অর্ডার (${ShopInfo.SHOP_NAME_BN})*\n" +
                                    "━━━━━━━━━━━━━━━━━━━\n" +
                                    (if (calc.bwPrintPages > 0) "• B&W প্রিন্ট: ${calc.bwPrintPages} পেজ = ₹${calc.bwPrintPages * 3}\n" else "") +
                                    (if (calc.colorPrintPages > 0) "• কালার প্রিন্ট: ${calc.colorPrintPages} পেজ = ₹${calc.colorPrintPages * 10}\n" else "") +
                                    (if (calc.xeroxPages > 0) "• জেরক্স: ${calc.xeroxPages} পেজ = ₹${calc.xeroxPages * 2}\n" else "") +
                                    (if (calc.passportPhotoCopies > 0) "• পাসপোর্ট ফটো: ${calc.passportPhotoCopies} কপি = ₹${if (calc.passportPhotoCopies == 8) 50 else calc.passportPhotoCopies * 6}\n" else "") +
                                    (if (calc.laminationCount > 0) "• লেমিনেশন: ${calc.laminationCount}টি = ₹${calc.laminationCount * 20}\n" else "") +
                                    (if (calc.pvcCardsCount > 0) "• PVC স্মার্ট কার্ড: ${calc.pvcCardsCount}টি = ₹${calc.pvcCardsCount * 50}\n" else "") +
                                    (if (calc.panCardsCount > 0) "• প্যান কার্ড: ${calc.panCardsCount}টি = ₹${calc.panCardsCount * 130}\n" else "") +
                                    (if (calc.onlineFormsCount > 0) "• অনলাইন ফর্ম: ${calc.onlineFormsCount}টি = ₹${calc.onlineFormsCount * 60}\n" else "") +
                                    "━━━━━━━━━━━━━━━━━━━\n" +
                                    "💰 *সর্বমোট: ₹${calc.grandTotal.toInt()}*\n" +
                                    "📍 দোকান: বাহুতালী, সুতি, মুর্শিদাবাদ\n" +
                                    "সায়ন দা, এই কাজের হিসাব অনুযায়ী আমি কাজ করাতে চাই।"

                            viewModel.sendOrderViaWhatsApp(context, breakdownMsg)
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = WhatsAppGreen,
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "💬 এই হিসাবটি হোয়াটসঅ্যাপে পাঠান",
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }

        // Section Title: Item Breakdown
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "আইটেম ও সার্ভিস তালিকা:",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "দর / রেট",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
        }

        // 1. B&W Print
        item {
            CalculatorItemRow(
                titleBn = "ব্ল্যাক অ্যান্ড হোয়াইট প্রিন্ট (B&W)",
                titleEn = "Laser B&W Print",
                rateDesc = "₹৩ / পৃষ্ঠা",
                count = calc.bwPrintPages,
                totalPrice = calc.bwPrintPages * 3.0,
                onMinus = { viewModel.updateCalculator(bwPrint = calc.bwPrintPages - 1) },
                onPlus = { viewModel.updateCalculator(bwPrint = calc.bwPrintPages + 1) }
            )
            Spacer(modifier = Modifier.height(8.dp))
        }

        // 2. Color Print
        item {
            CalculatorItemRow(
                titleBn = "কালার ডকুমেন্ট ও ফটো প্রিন্ট",
                titleEn = "Color Laser / Photo Print",
                rateDesc = "₹১০ / পৃষ্ঠা",
                count = calc.colorPrintPages,
                totalPrice = calc.colorPrintPages * 10.0,
                onMinus = { viewModel.updateCalculator(colorPrint = calc.colorPrintPages - 1) },
                onPlus = { viewModel.updateCalculator(colorPrint = calc.colorPrintPages + 1) }
            )
            Spacer(modifier = Modifier.height(8.dp))
        }

        // 3. Xerox
        item {
            CalculatorItemRow(
                titleBn = "জেরক্স ও ফটোকপি (Xerox)",
                titleEn = "Photostat Copy",
                rateDesc = "₹২ / পৃষ্ঠা",
                count = calc.xeroxPages,
                totalPrice = calc.xeroxPages * 2.0,
                onMinus = { viewModel.updateCalculator(xerox = calc.xeroxPages - 1) },
                onPlus = { viewModel.updateCalculator(xerox = calc.xeroxPages + 1) }
            )
            Spacer(modifier = Modifier.height(8.dp))
        }

        // 4. Passport Photo
        item {
            CalculatorItemRow(
                titleBn = "পাসপোর্ট সাইজ ফটো (৮ কপি সেট)",
                titleEn = "Passport Photo Sheet",
                rateDesc = "₹৫০ / ৮ কপি",
                count = calc.passportPhotoCopies,
                totalPrice = if (calc.passportPhotoCopies == 8) 50.0 else calc.passportPhotoCopies * 6.0,
                onMinus = { viewModel.updateCalculator(passport = (calc.passportPhotoCopies - 4).coerceAtLeast(0)) },
                onPlus = { viewModel.updateCalculator(passport = if (calc.passportPhotoCopies == 0) 8 else calc.passportPhotoCopies + 4) }
            )
            Spacer(modifier = Modifier.height(8.dp))
        }

        // 5. Lamination
        item {
            CalculatorItemRow(
                titleBn = "লেমিনেশন (A4 সাইজ)",
                titleEn = "A4 Heavy Duty Lamination",
                rateDesc = "₹২০ / কপি",
                count = calc.laminationCount,
                totalPrice = calc.laminationCount * 20.0,
                onMinus = { viewModel.updateCalculator(lamination = calc.laminationCount - 1) },
                onPlus = { viewModel.updateCalculator(lamination = calc.laminationCount + 1) }
            )
            Spacer(modifier = Modifier.height(8.dp))
        }

        // 6. PVC Smart Card
        item {
            CalculatorItemRow(
                titleBn = "আধার / ভোটার PVC প্লাস্টিক কার্ড",
                titleEn = "PVC Smart Plastic Card",
                rateDesc = "₹৫০ / কার্ড",
                count = calc.pvcCardsCount,
                totalPrice = calc.pvcCardsCount * 50.0,
                onMinus = { viewModel.updateCalculator(pvc = calc.pvcCardsCount - 1) },
                onPlus = { viewModel.updateCalculator(pvc = calc.pvcCardsCount + 1) }
            )
            Spacer(modifier = Modifier.height(8.dp))
        }

        // 7. PAN Card Apply
        item {
            CalculatorItemRow(
                titleBn = "নতুন প্যান কার্ড আবেদন",
                titleEn = "PAN Card Application",
                rateDesc = "₹১৩০ / আবেদন",
                count = calc.panCardsCount,
                totalPrice = calc.panCardsCount * 130.0,
                onMinus = { viewModel.updateCalculator(pan = calc.panCardsCount - 1) },
                onPlus = { viewModel.updateCalculator(pan = calc.panCardsCount + 1) }
            )
            Spacer(modifier = Modifier.height(8.dp))
        }

        // 8. Online Job Form
        item {
            CalculatorItemRow(
                titleBn = "অনলাইন চাকরির ফর্ম ফিলাপ",
                titleEn = "Job Application Online",
                rateDesc = "₹৬০ / ফর্ম",
                count = calc.onlineFormsCount,
                totalPrice = calc.onlineFormsCount * 60.0,
                onMinus = { viewModel.updateCalculator(forms = calc.onlineFormsCount - 1) },
                onPlus = { viewModel.updateCalculator(forms = calc.onlineFormsCount + 1) }
            )
            Spacer(modifier = Modifier.height(30.dp))
        }
    }
}

@Composable
private fun CalculatorItemRow(
    titleBn: String,
    titleEn: String,
    rateDesc: String,
    count: Int,
    totalPrice: Double,
    onMinus: () -> Unit,
    onPlus: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.5.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = titleBn,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "$titleEn • $rateDesc",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                if (count > 0) {
                    Text(
                        text = "হিসাব: ₹${totalPrice.toInt()}",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = BrandBluePrimary
                    )
                }
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    shape = CircleShape,
                    color = if (count > 0) MaterialTheme.colorScheme.surfaceVariant else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
                    modifier = Modifier
                        .size(32.dp)
                        .clickable(enabled = count > 0) { onMinus() }
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.Remove,
                            contentDescription = "Minus",
                            tint = if (count > 0) MaterialTheme.colorScheme.onSurface else Color.Gray,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }

                Text(
                    text = "$count",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 12.dp)
                )

                Surface(
                    shape = CircleShape,
                    color = BrandBluePrimary,
                    contentColor = Color.White,
                    modifier = Modifier
                        .size(32.dp)
                        .clickable { onPlus() }
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = "Add",
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }
        }
    }
}
