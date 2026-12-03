package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Chat
import androidx.compose.material.icons.rounded.Calculate
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Phone
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.model.BlockProduct
import com.example.model.BusinessCatalog
import com.example.model.QuantityUnit
import com.example.ui.theme.CharcoalBlack
import com.example.ui.theme.ConstructionAmberSoft
import com.example.ui.theme.CrimsonRed
import com.example.ui.theme.CrimsonRedDark
import com.example.ui.theme.CrimsonRedLight
import com.example.ui.theme.DarkGrey
import com.example.ui.theme.LightGreyBorder
import com.example.ui.theme.MediumGrey
import com.example.ui.theme.OffWhiteBackground
import com.example.ui.theme.PureWhite
import com.example.ui.theme.WhatsAppGreen
import com.example.viewmodel.BusinessUiState
import java.text.NumberFormat
import java.util.Locale

@Composable
fun CalculatorEnquirySection(
  uiState: BusinessUiState,
  onNameChange: (String) -> Unit,
  onMobileChange: (String) -> Unit,
  onProductSelect: (BlockProduct) -> Unit,
  onQuantityChange: (String) -> Unit,
  onUnitChange: (QuantityUnit) -> Unit,
  onLocationChange: (String) -> Unit,
  onSubmitWhatsApp: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Column(
    modifier =
      modifier
        .fillMaxWidth()
        .background(OffWhiteBackground)
        .padding(horizontal = 16.dp, vertical = 28.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
  ) {
    Column(modifier = Modifier.fillMaxWidth().widthIn(max = 840.dp)) {
      SectionHeader(
        eyebrow = "PRICE CALCULATOR & ENQUIRY",
        titleMarathi = "दर अंदाज व चौकशी फॉर्म",
        subtitle = "तुम्हाला लागणारे क्षेत्रफळ (Sq.Ft) किंवा नग (Pieces) भरा आणि थेट WhatsApp वर अचूक कोटेशन मिळवा.",
      )

      Spacer(modifier = Modifier.height(16.dp))

      AnimatedVisibility(visible = uiState.prefillNotice != null) {
        Surface(
          color = CrimsonRedLight,
          border = BorderStroke(1.dp, CrimsonRed),
          shape = RoundedCornerShape(12.dp),
          modifier = Modifier.fillMaxWidth().padding(bottom = 14.dp),
        ) {
          Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Icon(
              imageVector = Icons.Rounded.CheckCircle,
              contentDescription = null,
              tint = CrimsonRed,
              modifier = Modifier.size(20.dp),
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
              text = "${uiState.prefillNotice ?: ""} — खाली तुमचे नाव व प्रमाण भरा.",
              style = MaterialTheme.typography.labelLarge,
              color = CrimsonRedDark,
            )
          }
        }
      }

      ElevatedCard(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.elevatedCardColors(containerColor = PureWhite),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 4.dp),
        modifier = Modifier.fillMaxWidth(),
      ) {
        Column(modifier = Modifier.padding(18.dp)) {
          // Product Selector Chips
          Text(
            text = "१. कोणता ब्लॉक हवा आहे? (Select Block)",
            style = MaterialTheme.typography.titleMedium,
            color = CharcoalBlack,
            fontWeight = FontWeight.Bold,
          )
          Spacer(modifier = Modifier.height(8.dp))

          Row(
            modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            BusinessCatalog.products.forEach { product ->
              val selected = product.id == uiState.selectedProduct.id
              FilterChip(
                selected = selected,
                onClick = { onProductSelect(product) },
                label = {
                  Text(
                    text = product.titleMarathi,
                    style = MaterialTheme.typography.labelLarge,
                  )
                },
                colors =
                  FilterChipDefaults.filterChipColors(
                    selectedContainerColor = CrimsonRed,
                    selectedLabelColor = PureWhite,
                    containerColor = OffWhiteBackground,
                    labelColor = DarkGrey,
                  ),
                modifier = Modifier.heightIn(min = 44.dp).testTag("calc_product_${product.id}"),
              )
            }
          }

          Spacer(modifier = Modifier.height(16.dp))

          // Quantity & Unit Toggle
          Text(
            text = "२. प्रमाण भरा (Quantity)",
            style = MaterialTheme.typography.titleMedium,
            color = CharcoalBlack,
            fontWeight = FontWeight.Bold,
          )
          Spacer(modifier = Modifier.height(8.dp))

          SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
            QuantityUnit.entries.forEachIndexed { index, unit ->
              SegmentedButton(
                selected = uiState.quantityUnit == unit,
                onClick = { onUnitChange(unit) },
                shape =
                  SegmentedButtonDefaults.itemShape(
                    index = index,
                    count = QuantityUnit.entries.size,
                  ),
                colors =
                  SegmentedButtonDefaults.colors(
                    activeContainerColor = CharcoalBlack,
                    activeContentColor = PureWhite,
                    inactiveContainerColor = PureWhite,
                    inactiveContentColor = DarkGrey,
                  ),
                modifier = Modifier.heightIn(min = 48.dp).testTag("unit_${unit.name.lowercase()}"),
              ) {
                Text(
                  text = unit.label,
                  style = MaterialTheme.typography.labelLarge,
                )
              }
            }
          }

          Spacer(modifier = Modifier.height(10.dp))

          val fieldColors =
            OutlinedTextFieldDefaults.colors(
              focusedBorderColor = CrimsonRed,
              unfocusedBorderColor = LightGreyBorder,
              focusedLabelColor = CrimsonRed,
              cursorColor = CrimsonRed,
            )

          OutlinedTextField(
            value = uiState.quantityInput,
            onValueChange = onQuantityChange,
            label = { Text("प्रमाण (${uiState.quantityUnit.shortLabel})") },
            placeholder = { Text("उदा. 500") },
            leadingIcon = {
              Icon(
                imageVector = Icons.Rounded.Calculate,
                contentDescription = null,
                tint = CrimsonRed,
              )
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            isError = uiState.quantityError != null,
            supportingText = uiState.quantityError?.let { err -> { Text(err) } },
            colors = fieldColors,
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth().testTag("quantity_input"),
          )

          // Live Estimate Box
          val estimate = uiState.estimate
          if (estimate != null) {
            val inrFormat = NumberFormat.getNumberInstance(Locale("en", "IN"))
            Surface(
              color = ConstructionAmberSoft,
              border = BorderStroke(1.dp, LightGreyBorder),
              shape = RoundedCornerShape(14.dp),
              modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp).testTag("estimate_box"),
            ) {
              Column(modifier = Modifier.padding(14.dp)) {
                Text(
                  text = "अंदाजे आवश्यकता (Estimated Requirement)",
                  style = MaterialTheme.typography.labelLarge,
                  color = CharcoalBlack,
                )
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                  Column {
                    Text(
                      text = "एकूण क्षेत्रफळ",
                      style = MaterialTheme.typography.bodyMedium,
                      color = MediumGrey,
                    )
                    Text(
                      text = "~${inrFormat.format(estimate.estimatedSqFt)} Sq.Ft",
                      style = MaterialTheme.typography.titleMedium,
                      color = CharcoalBlack,
                      fontWeight = FontWeight.ExtraBold,
                    )
                  }
                  Column {
                    Text(
                      text = "एकूण ब्लॉक्स",
                      style = MaterialTheme.typography.bodyMedium,
                      color = MediumGrey,
                    )
                    Text(
                      text = "~${inrFormat.format(estimate.estimatedPieces)} नग",
                      style = MaterialTheme.typography.titleMedium,
                      color = CharcoalBlack,
                      fontWeight = FontWeight.ExtraBold,
                    )
                  }
                  Column(horizontalAlignment = Alignment.End) {
                    Text(
                      text = "अंदाजे बजेट",
                      style = MaterialTheme.typography.bodyMedium,
                      color = MediumGrey,
                    )
                    Text(
                      text =
                        "₹${inrFormat.format(estimate.minBudgetInr)} - ₹${inrFormat.format(estimate.maxBudgetInr)}",
                      style = MaterialTheme.typography.titleMedium,
                      color = CrimsonRedDark,
                      fontWeight = FontWeight.ExtraBold,
                    )
                  }
                }
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                  text = "*टीप: अंतिम दर ब्लॉक जाडी (60/80mm) आणि डिलिव्हरी अंतरावर अवलंबून असतील.",
                  style = MaterialTheme.typography.labelMedium,
                  color = MediumGrey,
                )
              }
            }
          }

          HorizontalDivider(modifier = Modifier.padding(vertical = 14.dp), color = LightGreyBorder)

          Text(
            text = "३. तुमचा संपर्क तपशील (Your Details)",
            style = MaterialTheme.typography.titleMedium,
            color = CharcoalBlack,
            fontWeight = FontWeight.Bold,
          )
          Spacer(modifier = Modifier.height(10.dp))

          OutlinedTextField(
            value = uiState.customerName,
            onValueChange = onNameChange,
            label = { Text("तुमचे नाव (Name)") },
            placeholder = { Text("उदा. गणेश पाटील") },
            leadingIcon = {
              Icon(imageVector = Icons.Rounded.Person, contentDescription = null, tint = DarkGrey)
            },
            singleLine = true,
            isError = uiState.nameError != null,
            supportingText = uiState.nameError?.let { err -> { Text(err) } },
            colors = fieldColors,
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth().testTag("name_input"),
          )

          Spacer(modifier = Modifier.height(8.dp))

          OutlinedTextField(
            value = uiState.mobileNumber,
            onValueChange = onMobileChange,
            label = { Text("मोबाईल नंबर (10 अंकी Mobile Number)") },
            placeholder = { Text("उदा. 9876543210") },
            leadingIcon = {
              Icon(imageVector = Icons.Rounded.Phone, contentDescription = null, tint = DarkGrey)
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
            singleLine = true,
            isError = uiState.mobileError != null,
            supportingText = uiState.mobileError?.let { err -> { Text(err) } },
            colors = fieldColors,
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth().testTag("mobile_input"),
          )

          Spacer(modifier = Modifier.height(8.dp))

          OutlinedTextField(
            value = uiState.location,
            onValueChange = onLocationChange,
            label = { Text("गाव / ठिकाण (Delivery Location)") },
            placeholder = { Text("उदा. पंढरपूर / सांगोला / मंगळवेढा") },
            leadingIcon = {
              Icon(
                imageVector = Icons.Rounded.LocationOn,
                contentDescription = null,
                tint = CrimsonRed,
              )
            },
            singleLine = true,
            isError = uiState.locationError != null,
            supportingText = uiState.locationError?.let { err -> { Text(err) } },
            colors = fieldColors,
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth().testTag("location_input"),
          )

          // Quick Location Chips for Rural Maharashtra
          Row(
            modifier =
              Modifier.fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(top = 4.dp, bottom = 14.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            BusinessCatalog.suggestedLocations.forEach { loc ->
              FilterChip(
                selected = uiState.location.trim() == loc,
                onClick = { onLocationChange(loc) },
                label = { Text(loc, style = MaterialTheme.typography.labelMedium) },
                colors =
                  FilterChipDefaults.filterChipColors(
                    selectedContainerColor = CharcoalBlack,
                    selectedLabelColor = PureWhite,
                  ),
                modifier = Modifier.heightIn(min = 40.dp),
              )
            }
          }

          Button(
            onClick = onSubmitWhatsApp,
            colors =
              ButtonDefaults.buttonColors(
                containerColor = WhatsAppGreen,
                contentColor = PureWhite,
              ),
            shape = RoundedCornerShape(14.dp),
            contentPadding = PaddingValues(vertical = 16.dp, horizontal = 20.dp),
            modifier =
              Modifier.fillMaxWidth()
                .heightIn(min = 54.dp)
                .testTag("submit_whatsapp_button"),
          ) {
            Icon(
              imageVector = Icons.AutoMirrored.Rounded.Chat,
              contentDescription = null,
              modifier = Modifier.size(22.dp),
            )
            Spacer(modifier = Modifier.width(10.dp))
            Text(
              text = "WhatsApp वर कोटेशन मिळवा (Send Enquiry)",
              style = MaterialTheme.typography.titleMedium,
              fontWeight = FontWeight.ExtraBold,
            )
          }
        }
      }
    }
  }
}
