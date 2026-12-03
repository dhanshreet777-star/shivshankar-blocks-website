package com.example

import com.example.model.BusinessCatalog
import com.example.model.QuantityUnit
import com.example.viewmodel.BusinessViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class BusinessViewModelTest {
  @Test
  fun calculatorComputesEstimateForSqFtAndPieces() {
    val viewModel = BusinessViewModel()
    viewModel.onProductSelected(BusinessCatalog.products[1]) // Designer (4.0 pieces/sqft)
    viewModel.onUnitChange(QuantityUnit.SQ_FT)
    viewModel.onQuantityChange("100")

    val sqFtEstimate = viewModel.uiState.value.estimate
    assertNotNull(sqFtEstimate)
    assertEquals(100, sqFtEstimate?.estimatedSqFt)
    assertEquals(400, sqFtEstimate?.estimatedPieces)

    viewModel.onUnitChange(QuantityUnit.PIECES)
    viewModel.onQuantityChange("400")
    val pieceEstimate = viewModel.uiState.value.estimate
    assertNotNull(pieceEstimate)
    assertEquals(100, pieceEstimate?.estimatedSqFt)
    assertEquals(400, pieceEstimate?.estimatedPieces)
  }

  @Test
  fun formValidationRequiresValidNameAndTenDigitMobile() {
    val viewModel = BusinessViewModel()
    viewModel.onNameChange("")
    viewModel.onMobileChange("94045")
    assertNull(viewModel.validateAndBuildWhatsAppMessage())
    assertNotNull(viewModel.uiState.value.nameError)
    assertNotNull(viewModel.uiState.value.mobileError)

    viewModel.onNameChange("गणेश पाटील")
    viewModel.onMobileChange("9876543210")
    viewModel.onLocationChange("पंढरपूर")
    val message = viewModel.validateAndBuildWhatsAppMessage()
    assertNotNull(message)
    assertTrue(message!!.contains("गणेश पाटील"))
    assertTrue(message.contains("9876543210"))
    assertTrue(message.contains("पंढरपूर"))
  }
}
