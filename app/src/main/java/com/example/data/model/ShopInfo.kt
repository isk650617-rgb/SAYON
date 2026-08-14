package com.example.data.model

object ShopInfo {
    const val SHOP_NAME_BN = "সায়ন অনলাইন সেন্টার"
    const val SHOP_NAME_EN = "Sayon Online Center"
    const val OWNER_NAME_BN = "সায়ন সেখ"
    const val OWNER_NAME_EN = "Sayon Saikh"
    const val VILLAGE_BN = "বাহুতালী"
    const val POLICE_STATION_BN = "সুতি"
    const val DISTRICT_BN = "মুর্শিদাবাদ"
    const val STATE_BN = "পশ্চিমবঙ্গ"
    const val FULL_ADDRESS_BN = "বাহুতালী বাজার (সুতি ব্লক), মুর্শিদাবাদ, পশ্চিমবঙ্গ, ভারত"
    const val FULL_ADDRESS_EN = "Bahutali Bazar, Suti, Murshidabad, West Bengal, India - 742224"
    
    const val CONTACT_PHONE = "+919732789123"
    const val WHATSAPP_NUMBER = "919732789123"
    const val SHOP_HOURS_BN = "প্রতিদিন সকাল ৮:০০ - রাত ৯:০০"
    const val SHOP_HOURS_EN = "Daily 8:00 AM - 9:00 PM"
    
    val SERVICES = listOf(
        ServiceItem(
            id = "passport_photo",
            titleBn = "পাসপোর্ট সাইজ ফটো মেকার",
            titleEn = "Passport Size Photo Maker",
            descriptionBn = "স্টুডিও কোয়ালিটি ৩.৫ সেমি x ৪.৫ সেমি পাসপোর্ট ফটো। নিমেষেই ব্যাকগ্রাউন্ড পরিবর্তন (সাদা, নীল, লাল), ক্লিয়ার ফেস ফিনিশিং ও ৪x৬ সাইজের ৮ কপি/১২ কপি শীট প্রিন্ট।",
            priceRateBn = "₹৩০ থেকে শুরু (৮ কপি ₹৫০)",
            startingPrice = 30.0,
            category = ServiceCategory.PRINT_PHOTO,
            iconName = "photo_camera",
            highlightBadge = "জনপ্রিয় (Popular)",
            keyFeatures = listOf(
                "৩.৫ সেমি x ৪.৫ সেমি সঠিক মাপ",
                "সাদা / নীল / লাল ব্যাকগ্রাউন্ড কালার সুইচ",
                "৪x৬ ইঞ্চ শীট লেআউট ও হাই গ্লসি ফটো পেপার",
                "তাত্ক্ষণিক ৫ মিনিটে রেডি"
            ),
            requiredDocuments = listOf("মোবাইলের সেলফি বা গ্যালারির যেকোনো ক্লিয়ার ছবি")
        ),
        ServiceItem(
            id = "print_anything",
            titleBn = "ডকুমেন্ট ও কালার প্রিন্টিং",
            titleEn = "Document & Color Printout",
            descriptionBn = "যেকোনো ফাইল, PDF, ছবি, প্রোজেক্ট রিপোর্ট, সিভি/বায়োডাটা ও লিগ্যাল ডকুমেন্ট হাই-স্পিড লেজার প্রিন্টারে ব্ল্যাক & হোয়াইট বা ক্রিস্প কালারে প্রিন্ট।",
            priceRateBn = "₹৩ প্রতি পৃষ্ঠা (B&W) / ₹১০ (কালার)",
            startingPrice = 3.0,
            category = ServiceCategory.PRINT_PHOTO,
            iconName = "print",
            highlightBadge = "দ্রুত সেবা",
            keyFeatures = listOf(
                "A4 ও Legal সাইজ প্রিমিয়াম ৭০/৭৫ GSM পেপার",
                "হাই-রেজোলিউশন কালার ফটো প্রিন্ট",
                "হোয়াটসঅ্যাপ বা ইমেল থেকে ডাইরেক্ট প্রিন্ট",
                "ডাবল সাইড ও সিঙ্গেল সাইড অপশন"
            ),
            requiredDocuments = listOf("PDF, Word, JPG বা যেকোনো ডিজিটাল ফাইল")
        ),
        ServiceItem(
            id = "aadhaar_service",
            titleBn = "আধার কার্ড ডাউনলোড ও PVC প্রিন্ট",
            titleEn = "Aadhaar Card Download & PVC Print",
            descriptionBn = "অফিসিয়াল ই-আধার কার্ড ডাউনলোড, ফুল সাইজ প্রিন্ট ও ওয়াটারপ্রুফ এটিএম স্টাইল হাই-কোয়ালিটি পিভিসি স্মার্ট কার্ড মেকিং।",
            priceRateBn = "₹২০ (ডাউনলোড ও প্রিন্ট) / ₹৫০ (PVC স্মার্ট কার্ড)",
            startingPrice = 20.0,
            category = ServiceCategory.CARD_SERVICES,
            iconName = "badge",
            highlightBadge = "জরুরি সেবা",
            keyFeatures = listOf(
                "অরিজিনাল কালার ই-আধার প্রিন্ট",
                "টেকসই ও ওয়াটারপ্রুফ PVC প্লাস্টিক কার্ড",
                "QR কোড ও নিরাপত্তা হলোগ্রাম স্পষ্টতা",
                "লেমিনেশন সহ ফোল্ডিং কার্ড"
            ),
            requiredDocuments = listOf("আধার নম্বর / এনরোলমেন্ট স্লিপ", "আধার লিঙ্কড মোবাইল নম্বর (OTP-র জন্য)")
        ),
        ServiceItem(
            id = "pan_card",
            titleBn = "নতুন প্যান কার্ড আবেদন ও সংশোধন",
            titleEn = "PAN Card Apply & Correction",
            descriptionBn = "UTI ও NSDL মাধ্যমে নতুন ডিজিটাল ও ফিজিক্যাল প্যান কার্ড আবেদন, ভুল নাম/জন্মতারিখ/ছবি সংশোধন ও মাইনর প্যান কার্ড সার্ভিস।",
            priceRateBn = "₹১৩০ (নতুন আবেদন) / ₹১৫০ (সংশোধন)",
            startingPrice = 130.0,
            category = ServiceCategory.CARD_SERVICES,
            iconName = "credit_card",
            highlightBadge = "গ্যারান্টি সার্ভিস",
            keyFeatures = listOf(
                "৩-৪ দিনে ই-প্যান ও ১৫ দিনে বাড়িতে অরিজিনাল কার্ড",
                "আধার কার্ডের সাথে সরাসরি বায়োমেট্রিক/OTP ভেরিফিকেশন",
                "প্যান ও আধার লিঙ্ক সহায়তা",
                "অনলাইন ট্র্যাকিং স্লিপ প্রদান"
            ),
            requiredDocuments = listOf("আধার কার্ড", "২ কপি পাসপোর্ট ফটো", "মোবাইল নম্বর")
        ),
        ServiceItem(
            id = "xerox_copier",
            titleBn = "জেরক্স ও ফটোকপি",
            titleEn = "Xerox & Photostat",
            descriptionBn = "সাশ্রয়ী মূল্যে ব্ল্যাক অ্যান্ড হোয়াইট ও কালার জেরক্স। বই, খাতা, অফিশিয়াল সার্টিফিকেট ও আইডি কার্ডের স্পষ্ট কপি।",
            priceRateBn = "₹২ প্রতি পৃষ্ঠা (B&W) / ₹৮ (কালার)",
            startingPrice = 2.0,
            category = ServiceCategory.PRINT_PHOTO,
            iconName = "file_copy",
            keyFeatures = listOf(
                "ক্লিয়ার ডার্কনেস ও নো স্মাজ প্রিন্ট",
                "ID কার্ড ফ্রন্ট ও ব্যাক একসাথে একই পেজে",
                "বাল্ক কপি ও স্টুডেন্টদের জন্য বিশেষ ছাড়",
                "A4 ও Legal সাইজ পেপার"
            ),
            requiredDocuments = listOf("মূল নথি বা জেরক্স কপি")
        ),
        ServiceItem(
            id = "lamination",
            titleBn = "প্রিমিয়াম লেমিনেশন সার্ভিস",
            titleEn = "Lamination Services",
            descriptionBn = "আধার, প্যান, ভোটার, সার্টিফিকেট ও গুরুত্বপূর্ণ কাগজের সুরক্ষায় প্রিমিয়াম হেভি-ডিউটি পাউচ লেমিনেশন।",
            priceRateBn = "₹১০ (ID সাইজ) / ₹২০ (A4 সাইজ)",
            startingPrice = 10.0,
            category = ServiceCategory.PRINT_PHOTO,
            iconName = "security",
            keyFeatures = listOf(
                "ওয়াটারপ্রুফ ও ডাস্টপ্রুফ সুরক্ষা",
                "বাবল-ফ্রি ক্রিস্টাল ক্লিয়ার ফিনিশ",
                "নথির স্থায়িত্ব বহুগুণ বৃদ্ধি",
                "ID কার্ড, সার্টিফিকেট ও মার্কশিট সাইজ উপলব্ধ"
            ),
            requiredDocuments = listOf("যে নথিটি লেমিনেশন করাতে চান")
        ),
        ServiceItem(
            id = "online_forms",
            titleBn = "সমস্ত অনলাইন ফর্ম ফিলাপ ও চাকরির আবেদন",
            titleEn = "Online Job Application & Form Fill-up",
            descriptionBn = "পশ্চিমবঙ্গ পুলিশ, SSC, রেলওয়ে, প্রাইমারি টেট, নার্সিং, কলেজ এডমিশন ও সমস্ত সরকারি/বেসরকারি চাকরির নিখুঁত অনলাইন ফর্ম ফিলাপ।",
            priceRateBn = "₹৫০ থেকে ₹১০০ (ফর্ম ভেদে)",
            startingPrice = 50.0,
            category = ServiceCategory.ONLINE_FORMS,
            iconName = "assignment",
            highlightBadge = "নির্ভুল ও বিশ্বস্ত",
            keyFeatures = listOf(
                "১০০% নির্ভুল তথ্য এন্ট্রি ও প্রিভিউ যাচাই",
                "ছবি ও সই সঠিক সাইজে রিসাইজ ও আপলোড",
                "অনলাইন ফি পেমেন্ট ও কনফার্মেশন প্রিন্টআউট",
                "ভবিষ্যতের জন্য অ্যাপ্লিকেশন স্লিপ সেভ"
            ),
            requiredDocuments = listOf("মাধ্যমিক/উচ্চমাধ্যমিক মার্কশিট ও অ্যাডমিট", "আধার কার্ড", "কাস্ট সার্টিফিকেট (যদি থাকে)", "পাসপোর্ট ফটো ও সই")
        ),
        ServiceItem(
            id = "voter_ration_services",
            titleBn = "ভোটার কার্ড ও ডিজিটাল রেশন কার্ড",
            titleEn = "Voter Card & Ration Card Services",
            descriptionBn = "নতুন ভোটার তালিকায় নাম তোলা (Form 6), সংশোধন (Form 8), রেশন কার্ডে নতুন সদস্য যোগ, ট্রান্সফার ও e-Ration ডাউনলোড।",
            priceRateBn = "₹৪০ - ₹৮০",
            startingPrice = 40.0,
            category = ServiceCategory.ONLINE_FORMS,
            iconName = "how_to_vote",
            keyFeatures = listOf(
                "ভোটার কার্ড নতুন আবেদন ও শিফটিং",
                "ভোটার স্লিপ ও এপিক (EPIC) ডাউনলোড",
                "ডিজিটাল রেশন কার্ড সারেন্ডার / নাম সংশোধন",
                "রেশন কার্ডের সাথে আধার লিঙ্ক স্ট্যাটাস"
            ),
            requiredDocuments = listOf("আধার কার্ড", "পাসপোর্ট সাইজ ফটো", "পরিবারের পুরনো রেশন কার্ড নম্বর")
        ),
        ServiceItem(
            id = "land_porcha",
            titleBn = "বাংলারভূমি জমির পরচা ও খতিয়ান",
            titleEn = "Banglarbhumi Khatian & Porcha Online",
            descriptionBn = "অনলাইনে জমির খতিয়ান ও দাগের তথ্য বের করা, সার্টিফাইড পরচা আবেদন, মিউটেশন স্ট্যাটাস ও মৌজা ম্যাপ ডাউনলোড।",
            priceRateBn = "₹৩০ - ₹১০০",
            startingPrice = 30.0,
            category = ServiceCategory.ONLINE_FORMS,
            iconName = "landscape",
            keyFeatures = listOf(
                "খতিয়ান ও দাগের তথ্য যাচাই",
                "অনলাইন আরওআর (RoR) পরচা প্রিন্ট",
                "জমির রেজিস্ট্রি ও মিউটেশন সংক্রান্ত তথ্য",
                "ওয়ারিশান সংক্রান্ত সার্টিফিকেট সহায়তা"
            ),
            requiredDocuments = listOf("মৌজা নাম / জেএল নম্বর", "খতিয়ান নম্বর বা দাগ নম্বর")
        ),
        ServiceItem(
            id = "money_aeps",
            titleBn = "টাকা তোলা ও পাঠানো (AEPS & Money Transfer)",
            titleEn = "Cash Withdrawal & Money Transfer",
            descriptionBn = "আধার কার্ডের আঙুলের ছাপ (Biometric) দিয়ে যেকোনো ব্যাঙ্কের অ্যাকাউন্ট থেকে টাকা তোলা এবং যেকোনো ব্যাঙ্ক অ্যাকাউন্টে তাৎক্ষণিক টাকা ট্রান্সফার।",
            priceRateBn = "ন্যূনতম চার্জ",
            startingPrice = 10.0,
            category = ServiceCategory.BANKING_UTILITY,
            iconName = "payments",
            highlightBadge = "দ্রুত ক্যাশ",
            keyFeatures = listOf(
                "আধার এনাবেল্ড পেমেন্ট সিস্টেম (AEPS)",
                "যেকোনো ব্যাংকে তাৎক্ষণিক মানি ট্রান্সফার",
                "ব্যালেন্স ইনকোয়ারি ও মিনি স্টেটমেন্ট প্রিন্ট",
                "বিদ্যুৎ বিল পেমেন্ট ও মোবাইল রিচার্জ"
            ),
            requiredDocuments = listOf("আধার কার্ড", "ব্যাংক অ্যাকাউন্ট ও আধার লিংকড ফিঙ্গারপ্রিন্ট")
        )
    )
}
