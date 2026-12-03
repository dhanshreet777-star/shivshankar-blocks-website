package com.example.viewmodel

import androidx.lifecycle.ViewModel
import com.example.model.BlockProduct
import com.example.model.BusinessCatalog
import com.example.model.GalleryPhoto
import com.example.model.QuantityUnit
import kotlin.math.ceil
import kotlin.math.roundToInt
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class EstimateResult(
  val estimatedPieces: Int,
  val estimatedSqFt: Int,
  val minBudgetInr: Int,
  val maxBudgetInr: Int,
)

data class BusinessUiState(
  val customerName: String = "",
  val mobileNumber: String = "",
  val selectedProduct: BlockProduct = BusinessCatalog.products.first(),
  val quantityInput: String = "500",
  val quantityUnit: QuantityUnit = QuantityUnit.SQ_FT,
  val location: String = "पंढरपूर",
  val nameError: String? = null,
  val mobileError: String? = null,
  val quantityError: String? = null,
  val locationError: String? = null,
  val selectedGalleryPhoto: GalleryPhoto? = null,
  val prefillNotice: String? = null,
) {
  val estimate: EstimateResult?
    get() {
      val qty = quantityInput.trim().toDoubleOrNull() ?: return null
      if (qty <= 0) return null
      return when (quantityUnit) {
        QuantityUnit.SQ_FT -> {
          val pieces = ceil(qty * selectedProduct.piecesPerSqFt).toInt()
          val minCost = (qty * selectedProduct.minRatePerSqFt).roundToInt()
          val maxCost = (qty * selectedProduct.maxRatePerSqFt).roundToInt()
          EstimateResult(
            estimatedPieces = pieces,
            estimatedSqFt = qty.roundToInt(),
            minBudgetInr = minCost,
            maxBudgetInr = maxCost,
          )
        }
        QuantityUnit.PIECES -> {
          val sqFt = (qty / selectedProduct.piecesPerSqFt).roundToInt().coerceAtLeast(1)
          val minCost = (qty * selectedProduct.minRatePerPiece).roundToInt()
          val maxCost = (qty * selectedProduct.maxRatePerPiece).roundToInt()
          EstimateResult(
            estimatedPieces = qty.roundToInt(),
            estimatedSqFt = sqFt,
            minBudgetInr = minCost,
            maxBudgetInr = maxCost,
          )
        }
      }
    }
}

class BusinessViewModel : ViewModel() {
  private val _uiState = MutableStateFlow(BusinessUiState())
  val uiState: StateFlow<BusinessUiState> = _uiState.asStateFlow()

  fun onNameChange(value: String) {
    _uiState.update { it.copy(customerName = value, nameError = null) }
  }

  fun onMobileChange(value: String) {
    val digitsOnly = value.filter { it.isDigit() }.take(10)
    _uiState.update { it.copy(mobileNumber = digitsOnly, mobileError = null) }
  }

  fun onProductSelected(product: BlockProduct, fromEnquireButton: Boolean = false) {
    _uiState.update {
      it.copy(
        selectedProduct = product,
        prefillNotice = if (fromEnquireButton) "${product.titleMarathi} निवडले आहे" else null,
      )
    }
  }

  fun clearPrefillNotice() {
    _uiState.update { it.copy(prefillNotice = null) }
  }

  fun onQuantityChange(value: String) {
    val clean = value.filter { it.isDigit() }.take(7)
    _uiState.update { it.copy(quantityInput = clean, quantityError = null) }
  }

  fun onUnitChange(unit: QuantityUnit) {
    _uiState.update { it.copy(quantityUnit = unit) }
  }

  fun onLocationChange(value: String) {
    _uiState.update { it.copy(location = value, locationError = null) }
  }

  fun openGalleryPhoto(photo: GalleryPhoto) {
    _uiState.update { it.copy(selectedGalleryPhoto = photo) }
  }

  fun closeGalleryPhoto() {
    _uiState.update { it.copy(selectedGalleryPhoto = null) }
  }

  fun validateAndBuildWhatsAppMessage(): String? {
    val state = _uiState.value
    val nameErr = if (state.customerName.isBlank()) "कृपया तुमचे नाव टाका" else null
    val mobileErr =
      if (state.mobileNumber.length != 10) "कृपया १० अंकी मोबाईल नंबर टाका" else null
    val qtyVal = state.quantityInput.toIntOrNull()
    val qtyErr = if (qtyVal == null || qtyVal <= 0) "कृपया योग्य प्रमाण (Quantity) टाका" else null
    val locErr = if (state.location.isBlank()) "कृपया गाव / ठिकाण टाका" else null

    if (nameErr != null || mobileErr != null || qtyErr != null || locErr != null) {
      _uiState.update {
        it.copy(
          nameError = nameErr,
          mobileError = mobileErr,
          quantityError = qtyErr,
          locationError = locErr,
        )
      }
      return null
    }

    val est = state.estimate
    val estimateLine =
      if (est != null) {
        "\nअंदाजे तपशील: ~${est.estimatedSqFt} Sq.Ft / ~${est.estimatedPieces} नग"
      } else {
        ""
      }

    return buildString {
      append("नमस्कार श्री शिवशंकर पेव्हिंग ब्लॉक & AAC ब्लॉक,\n")
      append("मला खालील मटेरियलचे कोटेशन हवे आहे:\n\n")
      append("नाव: ${state.customerName.trim()}\n")
      append("मोबाईल: ${state.mobileNumber}\n")
      append(
        "ब्लॉक प्रकार: ${state.selectedProduct.titleMarathi} (${state.selectedProduct.subtitleEnglish})\n"
      )
      append("प्रमाण: ${state.quantityInput} ${state.quantityUnit.label}")
      append(estimateLine)
      append("\nठिकाण: ${state.location.trim()}\n\n")
      append("कृपया योग्य दर आणि डिलिव्हरी माहिती कळवावी.")
    }
  }
}
