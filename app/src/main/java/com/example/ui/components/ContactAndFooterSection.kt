package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Chat
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.Directions
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.Storefront
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.model.BusinessCatalog
import com.example.model.BusinessInfo
import com.example.model.ContactNumber
import com.example.model.PageSection
import com.example.ui.theme.CharcoalBlack
import com.example.ui.theme.ConstructionAmber
import com.example.ui.theme.CrimsonRed
import com.example.ui.theme.CrimsonRedLight
import com.example.ui.theme.DarkGrey
import com.example.ui.theme.LightGreyBorder
import com.example.ui.theme.MediumGrey
import com.example.ui.theme.PureWhite
import com.example.ui.theme.SoftGreySurface
import com.example.ui.theme.WhatsAppGreen

@Composable
fun ContactSection(
  isWideScreen: Boolean,
  onCallNumber: (String) -> Unit,
  onOpenMaps: () -> Unit,
  onOpenWhatsApp: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Column(
    modifier =
      modifier
        .fillMaxWidth()
        .background(PureWhite)
        .padding(horizontal = 16.dp, vertical = 28.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
  ) {
    Column(modifier = Modifier.fillMaxWidth().widthIn(max = 960.dp)) {
      SectionHeader(
        eyebrow = "CONTACT & LOCATION",
        titleMarathi = "संपर्क आणि पत्ता",
        subtitle = "थेट कारखान्याला भेट द्या किंवा खालील नंबरवर आत्ताच कॉल करा.",
      )

      Spacer(modifier = Modifier.height(18.dp))

      if (isWideScreen) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(16.dp),
        ) {
          AddressAndMapCard(
            onOpenMaps = onOpenMaps,
            modifier = Modifier.weight(1f),
          )
          PhoneNumbersAndWhatsAppCard(
            onCallNumber = onCallNumber,
            onOpenWhatsApp = onOpenWhatsApp,
            modifier = Modifier.weight(1f),
          )
        }
      } else {
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
          AddressAndMapCard(onOpenMaps = onOpenMaps)
          PhoneNumbersAndWhatsAppCard(
            onCallNumber = onCallNumber,
            onOpenWhatsApp = onOpenWhatsApp,
          )
        }
      }
    }
  }
}

@Composable
private fun AddressAndMapCard(
  onOpenMaps: () -> Unit,
  modifier: Modifier = Modifier,
) {
  ElevatedCard(
    shape = RoundedCornerShape(18.dp),
    colors = CardDefaults.elevatedCardColors(containerColor = PureWhite),
    elevation = CardDefaults.elevatedCardElevation(defaultElevation = 3.dp),
    modifier = modifier,
  ) {
    Column {
      // Interactive Corridor Map Preview for Pandharpur - Sangola Road
      Box(
        modifier =
          Modifier.fillMaxWidth()
            .height(190.dp)
            .background(SoftGreySurface)
            .clickable { onOpenMaps() }
            .testTag("map_preview_card")
      ) {
        val roadColor = DarkGrey
        val dashColor = PureWhite
        val routeAccent = CrimsonRed
        val gridColor = LightGreyBorder
        Canvas(modifier = Modifier.fillMaxSize()) {
          val w = size.width
          val h = size.height

          // Subtle map grid lines
          for (i in 1..4) {
            drawLine(
              color = gridColor,
              start = Offset(0f, h * i / 5f),
              end = Offset(w, h * i / 5f),
              strokeWidth = 1.5f,
            )
            drawLine(
              color = gridColor,
              start = Offset(w * i / 5f, 0f),
              end = Offset(w * i / 5f, h),
              strokeWidth = 1.5f,
            )
          }

          // Highway curve representing Pandharpur - Sangola Road
          val roadPath =
            Path().apply {
              moveTo(0f, h * 0.78f)
              cubicTo(w * 0.3f, h * 0.65f, w * 0.6f, h * 0.38f, w, h * 0.22f)
            }
          drawPath(
            path = roadPath,
            color = roadColor,
            style = Stroke(width = 24f, cap = StrokeCap.Round),
          )
          drawPath(
            path = roadPath,
            color = dashColor,
            style =
              Stroke(
                width = 3f,
                pathEffect = PathEffect.dashPathEffect(floatArrayOf(18f, 14f), 0f),
              ),
          )

          // Pin shadow & ring at Vidari Bungalow landmark
          val pinCenter = Offset(w * 0.52f, h * 0.48f)
          drawCircle(
            color = routeAccent.copy(alpha = 0.22f),
            radius = 34f,
            center = pinCenter,
          )
          drawCircle(
            color = routeAccent,
            radius = 12f,
            center = pinCenter,
          )
        }

        // Route badges on the map
        Surface(
          color = CharcoalBlack.copy(alpha = 0.85f),
          shape = RoundedCornerShape(8.dp),
          modifier = Modifier.align(Alignment.BottomStart).padding(12.dp),
        ) {
          Text(
            text = "पंढरपूर ⇄ सांगोला रोड",
            style = MaterialTheme.typography.labelMedium,
            color = PureWhite,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
          )
        }

        Surface(
          color = PureWhite,
          shadowElevation = 4.dp,
          shape = RoundedCornerShape(10.dp),
          modifier = Modifier.align(Alignment.TopCenter).padding(top = 22.dp),
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Icon(
              imageVector = Icons.Rounded.LocationOn,
              contentDescription = null,
              tint = CrimsonRed,
              modifier = Modifier.size(18.dp),
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
              text = "श्री शिवशंकर ब्लॉक्स (विडारी बंगल्या शेजारी)",
              style = MaterialTheme.typography.labelLarge,
              color = CharcoalBlack,
            )
          }
        }
      }

      Column(modifier = Modifier.padding(16.dp)) {
        Row(verticalAlignment = Alignment.Top) {
          Surface(
            color = CrimsonRedLight,
            shape = RoundedCornerShape(10.dp),
            modifier = Modifier.size(42.dp),
          ) {
            Box(contentAlignment = Alignment.Center) {
              Icon(
                imageVector = Icons.Rounded.Storefront,
                contentDescription = null,
                tint = CrimsonRed,
              )
            }
          }
          Spacer(modifier = Modifier.width(12.dp))
          Column {
            Text(
              text = BusinessInfo.BUSINESS_NAME,
              style = MaterialTheme.typography.titleMedium,
              color = CharcoalBlack,
              fontWeight = FontWeight.ExtraBold,
            )
            Text(
              text = BusinessInfo.OWNER_NAME,
              style = MaterialTheme.typography.labelLarge,
              color = CrimsonRed,
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
              text = BusinessInfo.ADDRESS,
              style = MaterialTheme.typography.bodyLarge,
              color = DarkGrey,
              fontWeight = FontWeight.Medium,
            )
            Text(
              text = BusinessInfo.DISTRICT_NOTE,
              style = MaterialTheme.typography.bodyMedium,
              color = MediumGrey,
            )
          }
        }

        Spacer(modifier = Modifier.height(14.dp))

        Button(
          onClick = onOpenMaps,
          colors =
            ButtonDefaults.buttonColors(
              containerColor = CharcoalBlack,
              contentColor = PureWhite,
            ),
          shape = RoundedCornerShape(12.dp),
          modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp).testTag("open_maps_button"),
        ) {
          Icon(
            imageVector = Icons.Rounded.Directions,
            contentDescription = null,
            modifier = Modifier.size(20.dp),
          )
          Spacer(modifier = Modifier.width(8.dp))
          Text(
            text = "Google Maps मध्ये लोकेशन उघडा",
            style = MaterialTheme.typography.labelLarge,
          )
        }
      }
    }
  }
}

@Composable
private fun PhoneNumbersAndWhatsAppCard(
  onCallNumber: (String) -> Unit,
  onOpenWhatsApp: () -> Unit,
  modifier: Modifier = Modifier,
) {
  ElevatedCard(
    shape = RoundedCornerShape(18.dp),
    colors = CardDefaults.elevatedCardColors(containerColor = PureWhite),
    elevation = CardDefaults.elevatedCardElevation(defaultElevation = 3.dp),
    modifier = modifier,
  ) {
    Column(modifier = Modifier.padding(16.dp)) {
      Text(
        text = "संपर्क क्रमांक (Click to Call)",
        style = MaterialTheme.typography.titleLarge,
        color = CharcoalBlack,
        fontWeight = FontWeight.ExtraBold,
      )
      Text(
        text = "कॉल करण्यासाठी खालील नंबरवर टॅप करा:",
        style = MaterialTheme.typography.bodyMedium,
        color = MediumGrey,
      )

      Spacer(modifier = Modifier.height(12.dp))

      Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        BusinessCatalog.contactNumbers.forEach { contact ->
          PhoneContactRow(contact = contact, onCall = { onCallNumber(contact.number) })
        }
      }

      Spacer(modifier = Modifier.height(14.dp))

      Button(
        onClick = onOpenWhatsApp,
        colors =
          ButtonDefaults.buttonColors(
            containerColor = WhatsAppGreen,
            contentColor = PureWhite,
          ),
        shape = RoundedCornerShape(12.dp),
        contentPadding = PaddingValues(vertical = 14.dp),
        modifier =
          Modifier.fillMaxWidth().heightIn(min = 52.dp).testTag("contact_whatsapp_button"),
      ) {
        Icon(
          imageVector = Icons.AutoMirrored.Rounded.Chat,
          contentDescription = null,
          modifier = Modifier.size(20.dp),
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
          text = "WhatsApp वर थेट मेसेज करा",
          style = MaterialTheme.typography.titleMedium,
          fontWeight = FontWeight.Bold,
        )
      }
    }
  }
}

@Composable
private fun PhoneContactRow(
  contact: ContactNumber,
  onCall: () -> Unit,
) {
  Surface(
    onClick = onCall,
    color = SoftGreySurface,
    border = BorderStroke(1.dp, LightGreyBorder),
    shape = RoundedCornerShape(12.dp),
    modifier = Modifier.fillMaxWidth().heightIn(min = 56.dp).testTag("call_${contact.number}"),
  ) {
    Row(
      modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.SpaceBetween,
    ) {
      Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
        Box(
          modifier =
            Modifier.size(38.dp)
              .clip(CircleShape)
              .background(CrimsonRed),
          contentAlignment = Alignment.Center,
        ) {
          Icon(
            imageVector = Icons.Rounded.Call,
            contentDescription = "कॉल ${contact.number}",
            tint = PureWhite,
            modifier = Modifier.size(20.dp),
          )
        }
        Spacer(modifier = Modifier.width(12.dp))
        Column {
          Text(
            text = contact.number,
            style = MaterialTheme.typography.titleLarge,
            color = CharcoalBlack,
            fontWeight = FontWeight.ExtraBold,
          )
          Text(
            text = contact.roleLabel,
            style = MaterialTheme.typography.labelMedium,
            color = MediumGrey,
          )
        }
      }
      Surface(
        color = CrimsonRedLight,
        shape = RoundedCornerShape(8.dp),
      ) {
        Text(
          text = "Call",
          style = MaterialTheme.typography.labelLarge,
          color = CrimsonRed,
          modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
        )
      }
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun FooterSection(
  onNavigateSection: (PageSection) -> Unit,
  modifier: Modifier = Modifier,
) {
  Surface(
    color = CharcoalBlack,
    contentColor = PureWhite,
    modifier = modifier.fillMaxWidth(),
  ) {
    Column(
      modifier =
        Modifier.fillMaxWidth()
          .windowInsetsPadding(WindowInsets.navigationBars)
          .padding(horizontal = 20.dp, vertical = 26.dp)
          .padding(bottom = 64.dp), // Extra space so Floating WhatsApp button never covers links
      horizontalAlignment = Alignment.CenterHorizontally,
    ) {
      Column(modifier = Modifier.fillMaxWidth().widthIn(max = 960.dp)) {
        Text(
          text = BusinessInfo.BUSINESS_NAME,
          style = MaterialTheme.typography.titleLarge,
          color = PureWhite,
          fontWeight = FontWeight.ExtraBold,
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
          text = "${BusinessInfo.OWNER_NAME} • ${BusinessInfo.ADDRESS}",
          style = MaterialTheme.typography.bodyMedium,
          color = PureWhite.copy(alpha = 0.78f),
        )

        Spacer(modifier = Modifier.height(16.dp))
        Text(
          text = "त्वरित दुवे (Quick Links)",
          style = MaterialTheme.typography.labelLarge,
          color = ConstructionAmber,
        )
        Spacer(modifier = Modifier.height(8.dp))

        FlowRow(
          horizontalArrangement = Arrangement.spacedBy(10.dp),
          verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          PageSection.entries.forEach { section ->
            Surface(
              onClick = { onNavigateSection(section) },
              color = DarkGrey,
              shape = RoundedCornerShape(8.dp),
              modifier = Modifier.heightIn(min = 42.dp).testTag("footer_link_${section.name.lowercase()}"),
            ) {
              Box(
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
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

        HorizontalDivider(
          modifier = Modifier.padding(vertical = 18.dp),
          color = PureWhite.copy(alpha = 0.14f),
        )

        Text(
          text = "© २०२६ ${BusinessInfo.BUSINESS_NAME}. सर्व हक्क राखीव.",
          style = MaterialTheme.typography.bodyMedium,
          color = PureWhite.copy(alpha = 0.65f),
        )
      }
    }
  }
}
