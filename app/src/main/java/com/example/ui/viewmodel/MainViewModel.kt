package com.example.ui.viewmodel

import android.app.Application
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.db.AppDatabase
import com.example.data.model.OrderEntity
import com.example.data.model.OrderStatus
import com.example.data.model.ServiceItem
import com.example.data.model.ShopInfo
import com.example.data.repository.OrderRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.random.Random

data class PassportPhotoConfig(
    val imageUri: Uri? = null,
    val selectedBgColor: Color = Color.White,
    val bgNameBn: String = "সাদা (White)",
    val brightness: Float = 1.0f,
    val contrast: Float = 1.0f,
    val hasBorder: Boolean = true,
    val sheetLayout: SheetLayout = SheetLayout.SHEET_8,
    val customerName: String = "",
    val customerPhone: String = ""
)

enum class SheetLayout(val titleBn: String, val titleEn: String, val count: Int, val price: Double) {
    SINGLE("১ কপি (Single)", "1 Copy", 1, 15.0),
    SHEET_4("৪ কপি (4x6 ইঞ্চি)", "4 Copies", 4, 30.0),
    SHEET_8("৮ কপি (স্ট্যান্ডার্ড ৪x৬)", "8 Copies (Standard)", 8, 50.0),
    SHEET_12("১২ কপি (বাল্ক প্যাক)", "12 Copies", 12, 70.0)
}

data class CalculatorState(
    val bwPrintPages: Int = 0,
    val colorPrintPages: Int = 0,
    val xeroxPages: Int = 0,
    val passportPhotoCopies: Int = 0,
    val laminationCount: Int = 0,
    val pvcCardsCount: Int = 0,
    val panCardsCount: Int = 0,
    val onlineFormsCount: Int = 0
) {
    val grandTotal: Double
        get() = (bwPrintPages * 3.0) +
                (colorPrintPages * 10.0) +
                (xeroxPages * 2.0) +
                (when (passportPhotoCopies) {
                    0 -> 0.0
                    1 -> 15.0
                    4 -> 30.0
                    8 -> 50.0
                    12 -> 70.0
                    else -> passportPhotoCopies * 6.0
                }) +
                (laminationCount * 20.0) +
                (pvcCardsCount * 50.0) +
                (panCardsCount * 130.0) +
                (onlineFormsCount * 60.0)
}

class MainViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: OrderRepository

    val allOrders: StateFlow<List<OrderEntity>>
    val activeCount: StateFlow<Int>

    private val _selectedCategory = MutableStateFlow<String>("ALL")
    val selectedCategory: StateFlow<String> = _selectedCategory.asStateFlow()

    private val _passportConfig = MutableStateFlow(PassportPhotoConfig())
    val passportConfig: StateFlow<PassportPhotoConfig> = _passportConfig.asStateFlow()

    private val _calcState = MutableStateFlow(CalculatorState(bwPrintPages = 2, colorPrintPages = 1, xeroxPages = 5))
    val calcState: StateFlow<CalculatorState> = _calcState.asStateFlow()

    private val _selectedServiceDetail = MutableStateFlow<ServiceItem?>(null)
    val selectedServiceDetail: StateFlow<ServiceItem?> = _selectedServiceDetail.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _orderSearchQuery = MutableStateFlow("")
    val orderSearchQuery: StateFlow<String> = _orderSearchQuery.asStateFlow()

    private val _selectedOrderTagFilter = MutableStateFlow("ALL")
    val selectedOrderTagFilter: StateFlow<String> = _selectedOrderTagFilter.asStateFlow()

    init {
        val database = AppDatabase.getDatabase(application)
        repository = OrderRepository(database.orderDao())
        allOrders = repository.allOrders.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
        activeCount = repository.activeCount.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = 0
        )
    }

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun setOrderSearchQuery(query: String) {
        _orderSearchQuery.value = query
    }

    fun setSelectedOrderTagFilter(filter: String) {
        _selectedOrderTagFilter.value = filter
    }

    fun setSelectedCategory(category: String) {
        _selectedCategory.value = category
    }

    fun selectServiceDetail(service: ServiceItem?) {
        _selectedServiceDetail.value = service
    }

    // Passport Studio methods
    fun updatePassportImage(uri: Uri?) {
        _passportConfig.value = _passportConfig.value.copy(imageUri = uri)
    }

    fun updatePassportBgColor(color: Color, nameBn: String) {
        _passportConfig.value = _passportConfig.value.copy(selectedBgColor = color, bgNameBn = nameBn)
    }

    fun updatePassportBrightness(brightness: Float) {
        _passportConfig.value = _passportConfig.value.copy(brightness = brightness)
    }

    fun updatePassportContrast(contrast: Float) {
        _passportConfig.value = _passportConfig.value.copy(contrast = contrast)
    }

    fun togglePassportBorder(hasBorder: Boolean) {
        _passportConfig.value = _passportConfig.value.copy(hasBorder = hasBorder)
    }

    fun setSheetLayout(layout: SheetLayout) {
        _passportConfig.value = _passportConfig.value.copy(sheetLayout = layout)
    }

    fun updateCustomerPassportDetails(name: String, phone: String) {
        _passportConfig.value = _passportConfig.value.copy(customerName = name, customerPhone = phone)
    }

    // Calculator methods
    fun updateCalculator(
        bwPrint: Int = _calcState.value.bwPrintPages,
        colorPrint: Int = _calcState.value.colorPrintPages,
        xerox: Int = _calcState.value.xeroxPages,
        passport: Int = _calcState.value.passportPhotoCopies,
        lamination: Int = _calcState.value.laminationCount,
        pvc: Int = _calcState.value.pvcCardsCount,
        pan: Int = _calcState.value.panCardsCount,
        forms: Int = _calcState.value.onlineFormsCount
    ) {
        _calcState.value = CalculatorState(
            bwPrintPages = bwPrint.coerceAtLeast(0),
            colorPrintPages = colorPrint.coerceAtLeast(0),
            xeroxPages = xerox.coerceAtLeast(0),
            passportPhotoCopies = passport.coerceAtLeast(0),
            laminationCount = lamination.coerceAtLeast(0),
            pvcCardsCount = pvc.coerceAtLeast(0),
            panCardsCount = pan.coerceAtLeast(0),
            onlineFormsCount = forms.coerceAtLeast(0)
        )
    }

    fun resetCalculator() {
        _calcState.value = CalculatorState()
    }

    // Submit Order
    fun createOrder(
        customerName: String,
        customerPhone: String,
        serviceNameBn: String,
        serviceNameEn: String,
        details: String,
        quantity: Int,
        estimatedCost: Double,
        isUrgent: Boolean,
        colorOption: String,
        paperSize: String,
        photoCopies: Int = 0,
        onSuccess: (Long, String) -> Unit
    ) {
        viewModelScope.launch {
            val tokenNum = "SOC-" + SimpleDateFormat("ddMM", Locale.getDefault()).format(Date()) + "-" + Random.nextInt(100, 999)
            val order = OrderEntity(
                tokenNumber = tokenNum,
                customerName = customerName.ifBlank { "গ্রাহক (Customer)" },
                customerPhone = customerPhone.ifBlank { ShopInfo.CONTACT_PHONE },
                serviceNameBn = serviceNameBn,
                serviceNameEn = serviceNameEn,
                details = details,
                quantity = quantity,
                estimatedCost = estimatedCost,
                status = OrderStatus.PENDING,
                isUrgent = isUrgent,
                photoCopies = photoCopies,
                colorOption = colorOption,
                paperSize = paperSize
            )
            val id = repository.insertOrder(order)
            onSuccess(id, tokenNum)
        }
    }

    fun updateOrderStatus(orderId: Long, newStatus: OrderStatus) {
        viewModelScope.launch {
            repository.updateOrderStatus(orderId, newStatus)
        }
    }

    fun deleteOrder(order: OrderEntity) {
        viewModelScope.launch {
            repository.deleteOrder(order)
        }
    }

    // WhatsApp Direct Launcher
    fun sendOrderViaWhatsApp(context: Context, orderMessage: String) {
        try {
            val url = "https://api.whatsapp.com/send?phone=${ShopInfo.WHATSAPP_NUMBER}&text=" + Uri.encode(orderMessage)
            val intent = Intent(Intent.ACTION_VIEW).apply {
                data = Uri.parse(url)
                flags = Intent.FLAG_ACTIVITY_NEW_TASK
            }
            context.startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(context, "হোয়াটসঅ্যাপ ওপেন করা যায়নি। কল করুন: ${ShopInfo.CONTACT_PHONE}", Toast.LENGTH_LONG).show()
        }
    }

    // Call Shop Launcher
    fun callShop(context: Context) {
        try {
            val intent = Intent(Intent.ACTION_DIAL).apply {
                data = Uri.parse("tel:${ShopInfo.CONTACT_PHONE}")
                flags = Intent.FLAG_ACTIVITY_NEW_TASK
            }
            context.startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(context, "ফোন ডায়াল করা যায়নি: ${ShopInfo.CONTACT_PHONE}", Toast.LENGTH_SHORT).show()
        }
    }

    // Map Directions Launcher
    fun openShopLocation(context: Context) {
        try {
            val geoUri = Uri.parse("geo:0,0?q=Bahutali,Suti,Murshidabad,West+Bengal")
            val intent = Intent(Intent.ACTION_VIEW, geoUri).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK
            }
            context.startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(context, "ঠিকানা: ${ShopInfo.FULL_ADDRESS_BN}", Toast.LENGTH_LONG).show()
        }
    }
}
