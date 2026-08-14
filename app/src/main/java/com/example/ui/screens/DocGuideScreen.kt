package com.example.ui.screens

import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AssignmentTurnedIn
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Description
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.ShopInfo
import com.example.ui.theme.BrandBlueDark
import com.example.ui.theme.BrandBluePrimary
import com.example.ui.theme.BrandTealSecondary
import com.example.ui.theme.WhatsAppGreen
import com.example.ui.viewmodel.MainViewModel

data class DocumentGuideItem(
    val titleBn: String,
    val subtitleEn: String,
    val descriptionBn: String,
    val documents: List<String>,
    val tipsBn: String
)

@Composable
fun DocGuideScreen(
    viewModel: MainViewModel,
    onNavigateToOrder: (String) -> Unit = {},
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    val guides = listOf(
        DocumentGuideItem(
            titleBn = "নতুন প্যান কার্ড আবেদন (PAN Card Apply)",
            subtitleEn = "New PAN & Minor PAN",
            descriptionBn = "UTI / NSDL-এর মাধ্যমে নতুন প্যান কার্ড তৈরি করতে নিচের ডকুমেন্টস লাগবে:",
            documents = listOf(
                "আধার কার্ডের জেরক্স বা অরিজিনাল",
                "২ কপি পাসপোর্ট সাইজ রঙিন ছবি (সাদা ব্যাকগ্রাউন্ড)",
                "আধার লিঙ্কড মোবাইল নম্বর (OTP এর জন্য) বা বায়োমেট্রিক",
                "মাইনর (১৮ বছরের নিচে) হলে অভিভাবকের আধার কার্ড"
            ),
            tipsBn = "প্যান কার্ড ৩-৪ দিনের মধ্যে মোবাইলে ই-প্যান চলে আসে এবং ১৫ দিনে বাড়িতে কার্ড পৌঁছায়।"
        ),
        DocumentGuideItem(
            titleBn = "সরকারি চাকরির ফর্ম ফিলাপ (WBP, SSC, Railway)",
            subtitleEn = "Online Job Applications",
            descriptionBn = "যেকোনো চাকরির অনলাইন পরীক্ষার আবেদন নির্ভুলভাবে করার জন্য প্রস্তুত রাখুন:",
            documents = listOf(
                "মাধ্যমিক ও উচ্চমাধ্যমিক অ্যাডমিট কার্ড এবং মার্কশিট",
                "আধার কার্ড বা ভোটার আইডি কার্ড",
                "১ কপি ক্লিয়ার পাসপোর্ট সাইজ ছবি ও সাদা কাগজে সই",
                "জাতিগত প্রশংসাপত্র (OBC / SC / ST / EWS সার্টিফিকেট)",
                "একটি সচল মোবাইল নম্বর এবং ইমেল আইডি"
            ),
            tipsBn = "সায়ন অনলাইন সেন্টারে ছবি ও সই অফিশিয়াল সাইজ অনুযায়ী রিসাইজ করে নির্ভুল ফর্ম ফিলাপ করা হয়।"
        ),
        DocumentGuideItem(
            titleBn = "নতুন ভোটার কার্ড ও সংশোধন (Voter ID Form 6/8)",
            subtitleEn = "Voter Card Apply / Correction",
            descriptionBn = "ভোটার তালিকায় নাম তোলা বা ঠিকানার জন্য যা লাগবে:",
            documents = listOf(
                "বয়সের প্রমাণপত্র (মাধ্যমিক অ্যাডমিট বা জন্ম সার্টিফিকেট)",
                "ঠিকানার প্রমাণপত্র (আধার কার্ড বা পরিবারের রেশন কার্ড)",
                "১ কপি পাসপোর্ট সাইজ ফটো",
                "পরিবারের কোনো সদস্যের ভোটার কার্ড নম্বর (Epic No)"
            ),
            tipsBn = "১৮ বছর বয়স পূর্ণ হলেই ফর্ম ৬ ফিলাপ করে ভোটার তালিকায় নাম তোলা যায়।"
        ),
        DocumentGuideItem(
            titleBn = "ডিজিটাল রেশন কার্ড সেবা (Ration Card Online)",
            subtitleEn = "Digital Ration Card Modification",
            descriptionBn = "রেশন কার্ডের সদস্য যোগ, সংশোধন বা স্থানান্তর করতে:",
            documents = listOf(
                "পরিবারের সকল সদস্যের আধার কার্ড",
                "হেড অফ ফ্যামিলির রেশন কার্ড নম্বর",
                "নতুন শিশুর ক্ষেত্রে জন্ম সার্টিফিকেট",
                "আধার লিঙ্কড মোবাইল নম্বর"
            ),
            tipsBn = "e-Ration কার্ড অনলাইন থেকেই ডাউনলোড করে রঙিন ল্যামিনেশন করে নিতে পারেন।"
        ),
        DocumentGuideItem(
            titleBn = "বাংলারভূমি জমির পরচা ও খতিয়ান (Land Porcha)",
            subtitleEn = "Banglarbhumi Khatian & Plot Porcha",
            descriptionBn = "জমির রেকর্ড ও খতিয়ানের তথ্য পেতে প্রয়োজন:",
            documents = listOf(
                "মৌজার নাম ও জেএল (JL) নম্বর",
                "খতিয়ান নম্বর বা দাগ নম্বর",
                "আবেদনকারীর মোবাইল নম্বর ও নাম"
            ),
            tipsBn = "তাত্ক্ষণিক RoR পরচা ভিউ ও সার্টিফাইড কপির আবেদন আমাদের সেন্টারে করা হয়।"
        ),
        DocumentGuideItem(
            titleBn = "কাস্ট সার্টিফিকেট (SC / ST / OBC Certificate)",
            subtitleEn = "Caste Certificate Application",
            descriptionBn = "অনলাইনে জাতিগত শংসাপত্র আবেদনের জন্য প্রস্তুত রাখুন:",
            documents = listOf(
                "আবেদনকারীর আধার কার্ড ও ডিজিটাল রেশন কার্ড",
                "রক্তের সম্পর্কের কারো কাস্ট সার্টিফিকেট (বংশলতিকা সহ)",
                "গ্রাম পঞ্চায়েত বা মিউনিসিপ্যালিটির ইনকাম ও রেসিডেন্সিয়াল সার্টিফিকেট",
                "পাসপোর্ট সাইজ রঙিন ফটো"
            ),
            tipsBn = "অনলাইন স্লিপ পাওয়ার পর বিডিও (BDO) অফিসে গিয়ে নথি ভেরিফাই করাতে হয়।"
        )
    )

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
                colors = CardDefaults.cardColors(containerColor = Color.Transparent),
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.horizontalGradient(
                                listOf(BrandTealSecondary, BrandBlueDark)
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
                                    imageVector = Icons.Default.AssignmentTurnedIn,
                                    contentDescription = "Docs",
                                    tint = Color.White,
                                    modifier = Modifier.size(28.dp)
                                )
                            }
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = "প্রয়োজনীয় নথিপত্র গাইড",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                            Text(
                                text = "দোকানে আসার আগে কাগজপত্র জেনে নিন",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.White.copy(alpha = 0.9f)
                            )
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }

        // Guides list
        items(guides) { guide ->
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Text(
                        text = guide.titleBn,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = BrandBluePrimary
                    )
                    Text(
                        text = guide.subtitleEn,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = guide.descriptionBn,
                        style = MaterialTheme.typography.bodyMedium
                    )

                    Spacer(modifier = Modifier.height(8.dp))
                    guide.documents.forEach { doc ->
                        Row(
                            verticalAlignment = Alignment.Top,
                            modifier = Modifier.padding(vertical = 2.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.CheckCircle,
                                contentDescription = "Check",
                                tint = BrandTealSecondary,
                                modifier = Modifier
                                    .size(16.dp)
                                    .padding(top = 2.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = doc,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "💡 টিপস: ${guide.tipsBn}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(8.dp)
                        )
                    }
                }
            }
        }

        // Bottom Help Callout
        item {
            Spacer(modifier = Modifier.height(14.dp))
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = BrandBlueDark),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "কোনো কাজ নিয়ে দ্বিধাদ্বন্দ্ব আছে?",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Text(
                        text = "সরাসরি সায়ন দা (${ShopInfo.OWNER_NAME_BN})-এর সাথে কথা বলুন",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White.copy(alpha = 0.85f)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Button(
                        onClick = {
                            viewModel.sendOrderViaWhatsApp(
                                context,
                                "নমস্কার সায়ন দা! আমার কিছু কাগজপত্র তৈরির ব্যাপারে পরামর্শ প্রয়োজন ছিল।"
                            )
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = WhatsAppGreen,
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Text(
                            text = "💬 হোয়াটসঅ্যাপে সাহায্য নিন",
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(30.dp))
        }
    }
}
