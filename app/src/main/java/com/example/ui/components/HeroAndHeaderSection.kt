package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Chat
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.BusinessInfo
import com.example.model.PageSection
import com.example.ui.theme.CharcoalBlack
import com.example.ui.theme.ConstructionAmber
import com.example.ui.theme.CrimsonRed
import com.example.ui.theme.CrimsonRedDark
import com.example.ui.theme.DarkGrey
import com.example.ui.theme.PureWhite
import com.example.ui.theme.WhatsAppGreen

@Composable
fun BrandTopBar(
  activeSection: PageSection,
  onNavigateSection: (PageSection) -> Unit,
  onQuickCall: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Surface(
    color = CharcoalBlack,
    contentColor = PureWhite,
    shadowElevation = 6.dp,
    modifier = modifier.fillMaxWidth(),
  ) {
    Column(modifier = Modifier.windowInsetsPadding(WindowInsets.statusBars)) {
      // Top crimson accent strip
      Box(
        modifier =
          Modifier.fillMaxWidth()
            .height(4.dp)
            .background(
              Brush.horizontalGradient(listOf(CrimsonRedDark, CrimsonRed, ConstructionAmber))
            )
      )

      Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          modifier = Modifier.weight(1f).padding(end = 8.dp),
        ) {
          Image(
            painter = painterResource(id = R.drawable.img_app_icon_1796289075086),
            contentDescription = BusinessInfo.SHORT_NAME,
            modifier =
              Modifier.size(38.dp)
                .clip(RoundedCornerShape(10.dp)),
            contentScale = ContentScale.Crop,
          )
          Spacer(modifier = Modifier.width(10.dp))
          Column {
            Text(
              text = BusinessInfo.SHORT_NAME,
              style = MaterialTheme.typography.titleMedium,
              fontWeight = FontWeight.ExtraBold,
              color = PureWhite,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis,
            )
            Text(
              text = "पंढरपूर - सांगोला रोड • ${BusinessInfo.PRIMARY_WHATSAPP_DIGITS}",
              style = MaterialTheme.typography.labelMedium,
              color = PureWhite.copy(alpha = 0.78f),
              maxLines = 1,
              overflow = TextOverflow.Ellipsis,
            )
          }
        }

        Surface(
          onClick = onQuickCall,
          color = CrimsonRed,
          contentColor = PureWhite,
          shape = RoundedCornerShape(10.dp),
          modifier = Modifier.heightIn(min = 48.dp).testTag("topbar_call_button"),
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Icon(
              imageVector = Icons.Rounded.Call,
              contentDescription = "कॉल करा",
              modifier = Modifier.size(18.dp),
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
              text = "कॉल करा",
              style = MaterialTheme.typography.labelLarge,
            )
          }
        }
      }

      // Quick Jump Section Bar
      Row(
        modifier =
          Modifier.fillMaxWidth()
            .background(DarkGrey)
            .horizontalScroll(rememberScrollState())
            .padding(horizontal = 12.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        PageSection.entries.forEach { section ->
          val isSelected = section == activeSection
          Surface(
            onClick = { onNavigateSection(section) },
            color = if (isSelected) CrimsonRed else CharcoalBlack.copy(alpha = 0.6f),
            contentColor = PureWhite,
            shape = RoundedCornerShape(20.dp),
            border =
              if (isSelected) null
              else BorderStroke(1.dp, PureWhite.copy(alpha = 0.16f)),
            modifier = Modifier.heightIn(min = 38.dp).testTag("nav_chip_${section.name.lowercase()}"),
          ) {
            Box(
              modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
              contentAlignment = Alignment.Center,
            ) {
              Text(
                text = section.label,
                style = MaterialTheme.typography.labelLarge,
                color = PureWhite,
              )
            }
          }
        }
      }
    }
  }
}

@Composable
fun HeroBannerSection(
  onCallNow: () -> Unit,
  onWhatsAppClick: () -> Unit,
  onExploreProducts: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Box(
    modifier =
      modifier
        .fillMaxWidth()
        .heightIn(min = 430.dp)
        .background(CharcoalBlack)
  ) {
    Image(
      painter = painterResource(id = R.drawable.img_hero_paving_road_1796289077602),
      contentDescription = "रंगीत पेव्हिंग ब्लॉक रोड प्रदर्शन",
      contentScale = ContentScale.Crop,
      modifier = Modifier.matchParentSize(),
    )

    // Deep dramatic gradient overlay matching Red + Dark Grey construction banner style
    Box(
      modifier =
        Modifier.matchParentSize()
          .background(
            Brush.verticalGradient(
              colors =
                listOf(
                  CharcoalBlack.copy(alpha = 0.72f),
                  CharcoalBlack.copy(alpha = 0.80f),
                  CrimsonRedDark.copy(alpha = 0.90f),
                )
            )
          )
    )

    Column(
      modifier =
        Modifier.fillMaxWidth()
          .widthIn(max = 840.dp)
          .align(Alignment.Center)
          .padding(horizontal = 20.dp, vertical = 28.dp)
    ) {
      // Owner & Trust Pill
      Surface(
        color = PureWhite.copy(alpha = 0.14f),
        border = BorderStroke(1.dp, PureWhite.copy(alpha = 0.32f)),
        shape = CircleShape,
      ) {
        Row(
          modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp),
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Icon(
            imageVector = Icons.Rounded.Verified,
            contentDescription = null,
            tint = ConstructionAmber,
            modifier = Modifier.size(16.dp),
          )
          Spacer(modifier = Modifier.width(6.dp))
          Text(
            text = BusinessInfo.OWNER_NAME,
            style = MaterialTheme.typography.labelLarge,
            color = PureWhite,
          )
        }
      }

      Spacer(modifier = Modifier.height(16.dp))

      // Big Bold Marathi Title
      Text(
        text = BusinessInfo.BUSINESS_NAME,
        style = MaterialTheme.typography.displaySmall,
        color = PureWhite,
        fontWeight = FontWeight.ExtraBold,
      )

      Spacer(modifier = Modifier.height(10.dp))

      // Subtitle / Tagline
      Text(
        text = BusinessInfo.TAGLINE,
        style = MaterialTheme.typography.titleLarge,
        color = PureWhite.copy(alpha = 0.94f),
        fontWeight = FontWeight.SemiBold,
      )

      Spacer(modifier = Modifier.height(12.dp))

      // Location Highlight Strip
      Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier =
          Modifier.clip(RoundedCornerShape(10.dp))
            .background(CharcoalBlack.copy(alpha = 0.55f))
            .padding(horizontal = 12.dp, vertical = 8.dp),
      ) {
        Icon(
          imageVector = Icons.Rounded.LocationOn,
          contentDescription = "पत्ता",
          tint = ConstructionAmber,
          modifier = Modifier.size(18.dp),
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
          text = BusinessInfo.ADDRESS,
          style = MaterialTheme.typography.bodyMedium,
          color = PureWhite,
          fontWeight = FontWeight.Medium,
        )
      }

      Spacer(modifier = Modifier.height(22.dp))

      // Primary Hero CTA Buttons: Call Now & WhatsApp
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
      ) {
        Button(
          onClick = onCallNow,
          colors =
            ButtonDefaults.buttonColors(
              containerColor = PureWhite,
              contentColor = CrimsonRedDark,
            ),
          shape = RoundedCornerShape(12.dp),
          contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
          modifier = Modifier.weight(1f).heightIn(min = 52.dp).testTag("hero_call_button"),
        ) {
          Icon(
            imageVector = Icons.Rounded.Call,
            contentDescription = null,
            modifier = Modifier.size(20.dp),
          )
          Spacer(modifier = Modifier.width(8.dp))
          Text(
            text = "Call Now\nआत्ताच कॉल करा",
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.ExtraBold,
            maxLines = 2,
          )
        }

        Button(
          onClick = onWhatsAppClick,
          colors =
            ButtonDefaults.buttonColors(
              containerColor = WhatsAppGreen,
              contentColor = PureWhite,
            ),
          shape = RoundedCornerShape(12.dp),
          contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
          modifier = Modifier.weight(1f).heightIn(min = 52.dp).testTag("hero_whatsapp_button"),
        ) {
          Icon(
            imageVector = Icons.AutoMirrored.Rounded.Chat,
            contentDescription = null,
            modifier = Modifier.size(20.dp),
          )
          Spacer(modifier = Modifier.width(8.dp))
          Text(
            text = "WhatsApp\nदर विचारा",
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.ExtraBold,
            maxLines = 2,
          )
        }
      }

      Spacer(modifier = Modifier.height(14.dp))

      // Quick Secondary Strip
      Surface(
        onClick = onExploreProducts,
        color = PureWhite.copy(alpha = 0.14f),
        contentColor = PureWhite,
        shape = RoundedCornerShape(10.dp),
        border = BorderStroke(1.dp, PureWhite.copy(alpha = 0.25f)),
        modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp).testTag("hero_products_link"),
      ) {
        Box(
          modifier = Modifier.fillMaxSize().padding(vertical = 12.dp),
          contentAlignment = Alignment.Center,
        ) {
          Text(
            text = "आमचे सर्व ब्लॉक्स व डिझाइन्स पहा ↓",
            style = MaterialTheme.typography.labelLarge,
            color = PureWhite,
          )
        }
      }
    }
  }
}
