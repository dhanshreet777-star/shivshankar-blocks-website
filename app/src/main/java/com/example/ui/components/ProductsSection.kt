package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Category
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.model.BlockProduct
import com.example.model.BusinessCatalog
import com.example.ui.theme.CharcoalBlack
import com.example.ui.theme.CrimsonRed
import com.example.ui.theme.CrimsonRedLight
import com.example.ui.theme.DarkGrey
import com.example.ui.theme.LightGreyBorder
import com.example.ui.theme.MediumGrey
import com.example.ui.theme.PureWhite

@Composable
fun SectionHeader(
  eyebrow: String,
  titleMarathi: String,
  subtitle: String,
  modifier: Modifier = Modifier,
) {
  Column(modifier = modifier.fillMaxWidth()) {
    Row(verticalAlignment = Alignment.CenterVertically) {
      Box(
        modifier =
          Modifier.width(28.dp)
            .height(4.dp)
            .background(CrimsonRed, RoundedCornerShape(2.dp))
      )
      Spacer(modifier = Modifier.width(8.dp))
      Text(
        text = eyebrow,
        style = MaterialTheme.typography.labelLarge,
        color = CrimsonRed,
      )
    }
    Spacer(modifier = Modifier.height(6.dp))
    Text(
      text = titleMarathi,
      style = MaterialTheme.typography.headlineMedium,
      color = CharcoalBlack,
      fontWeight = FontWeight.ExtraBold,
    )
    Spacer(modifier = Modifier.height(4.dp))
    Text(
      text = subtitle,
      style = MaterialTheme.typography.bodyMedium,
      color = MediumGrey,
    )
  }
}

@Composable
fun ProductsSection(
  isWideScreen: Boolean,
  onEnquireProduct: (BlockProduct) -> Unit,
  modifier: Modifier = Modifier,
) {
  Column(
    modifier =
      modifier
        .fillMaxWidth()
        .padding(horizontal = 16.dp, vertical = 24.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
  ) {
    Column(modifier = Modifier.fillMaxWidth().widthIn(max = 960.dp)) {
      SectionHeader(
        eyebrow = "OUR PRODUCTS",
        titleMarathi = "आमची प्रमुख उत्पादने",
        subtitle = "प्रत्येक प्रकारच्या बांधकाम, रस्ते आणि पार्किंगसाठी उच्च दर्जाचे मजबूत ब्लॉक्स.",
      )

      Spacer(modifier = Modifier.height(18.dp))

      val products = BusinessCatalog.products
      if (isWideScreen) {
        val rows = products.chunked(2)
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
          rows.forEach { rowItems ->
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(16.dp),
            ) {
              rowItems.forEach { product ->
                ProductCard(
                  product = product,
                  onEnquire = { onEnquireProduct(product) },
                  modifier = Modifier.weight(1f),
                )
              }
              if (rowItems.size == 1) {
                Spacer(modifier = Modifier.weight(1f))
              }
            }
          }
        }
      } else {
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
          products.forEach { product ->
            ProductCard(
              product = product,
              onEnquire = { onEnquireProduct(product) },
              modifier = Modifier.fillMaxWidth(),
            )
          }
        }
      }
    }
  }
}

@Composable
fun ProductCard(
  product: BlockProduct,
  onEnquire: () -> Unit,
  modifier: Modifier = Modifier,
) {
  ElevatedCard(
    shape = RoundedCornerShape(18.dp),
    colors = CardDefaults.elevatedCardColors(containerColor = PureWhite),
    elevation = CardDefaults.elevatedCardElevation(defaultElevation = 4.dp),
    modifier = modifier.testTag("product_card_${product.id}"),
  ) {
    Column {
      Box(modifier = Modifier.fillMaxWidth().aspectRatio(4f / 3f)) {
        Image(
          painter = painterResource(id = product.imageRes),
          contentDescription = "${product.titleMarathi} - ${product.subtitleEnglish}",
          contentScale = ContentScale.Crop,
          modifier = Modifier.fillMaxWidth().aspectRatio(4f / 3f),
        )
        Surface(
          color = CrimsonRed,
          contentColor = PureWhite,
          shape = RoundedCornerShape(8.dp),
          modifier = Modifier.align(Alignment.TopStart).padding(12.dp),
        ) {
          Text(
            text = product.badgeText,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
          )
        }
      }

      Column(modifier = Modifier.padding(16.dp)) {
        Text(
          text = product.titleMarathi,
          style = MaterialTheme.typography.titleLarge,
          color = CharcoalBlack,
          fontWeight = FontWeight.ExtraBold,
        )
        Text(
          text = product.subtitleEnglish,
          style = MaterialTheme.typography.labelLarge,
          color = CrimsonRed,
        )

        Spacer(modifier = Modifier.height(8.dp))

        Surface(
          color = CrimsonRedLight.copy(alpha = 0.55f),
          border = BorderStroke(1.dp, LightGreyBorder),
          shape = RoundedCornerShape(8.dp),
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Icon(
              imageVector = Icons.Rounded.Category,
              contentDescription = null,
              tint = DarkGrey,
              modifier = Modifier.size(15.dp),
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
              text = product.specChip,
              style = MaterialTheme.typography.labelMedium,
              color = DarkGrey,
            )
          }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Text(
          text = product.description,
          style = MaterialTheme.typography.bodyMedium,
          color = MediumGrey,
        )

        Spacer(modifier = Modifier.height(14.dp))

        Button(
          onClick = onEnquire,
          colors =
            ButtonDefaults.buttonColors(
              containerColor = CharcoalBlack,
              contentColor = PureWhite,
            ),
          shape = RoundedCornerShape(12.dp),
          contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
          modifier =
            Modifier.fillMaxWidth()
              .heightIn(min = 48.dp)
              .testTag("enquire_btn_${product.id}"),
        ) {
          Text(
            text = "Enquire Now • दर विचारा",
            style = MaterialTheme.typography.labelLarge,
          )
          Spacer(modifier = Modifier.width(8.dp))
          Icon(
            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
            contentDescription = null,
            modifier = Modifier.size(18.dp),
          )
        }
      }
    }
  }
}
