package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.ZoomIn
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.model.BusinessCatalog
import com.example.model.GalleryPhoto
import com.example.model.TrustFeature
import com.example.ui.theme.CharcoalBlack
import com.example.ui.theme.ConstructionAmber
import com.example.ui.theme.CrimsonRed
import com.example.ui.theme.CrimsonRedLight
import com.example.ui.theme.DarkGrey
import com.example.ui.theme.LightGreyBorder
import com.example.ui.theme.MediumGrey
import com.example.ui.theme.PureWhite
import com.example.ui.theme.SoftGreySurface

@Composable
fun WhyChooseUsSection(
  isWideScreen: Boolean,
  modifier: Modifier = Modifier,
) {
  Surface(
    color = DarkGrey,
    contentColor = PureWhite,
    modifier = modifier.fillMaxWidth(),
  ) {
    Column(
      modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 28.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
    ) {
      Column(modifier = Modifier.fillMaxWidth().widthIn(max = 960.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
          Box(
            modifier =
              Modifier.width(28.dp)
                .height(4.dp)
                .background(ConstructionAmber, RoundedCornerShape(2.dp))
          )
          Spacer(modifier = Modifier.width(8.dp))
          Text(
            text = "WHY CHOOSE US",
            style = MaterialTheme.typography.labelLarge,
            color = ConstructionAmber,
          )
        }
        Spacer(modifier = Modifier.height(6.dp))
        Text(
          text = "आम्हालाच का निवडाल?",
          style = MaterialTheme.typography.headlineMedium,
          color = PureWhite,
          fontWeight = FontWeight.ExtraBold,
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
          text = "पंढरपूर व सांगोला परिसरातील शेकडो घरमालक, कॉन्ट्रॅक्टर्स आणि बिल्डर्सचा विश्वास.",
          style = MaterialTheme.typography.bodyMedium,
          color = PureWhite.copy(alpha = 0.8f),
        )

        Spacer(modifier = Modifier.height(18.dp))

        val features = BusinessCatalog.trustFeatures
        val columns = if (isWideScreen) 3 else 1
        val rows = features.chunked(columns)
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
          rows.forEach { rowItems ->
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
              rowItems.forEach { feature ->
                TrustFeatureCard(
                  feature = feature,
                  modifier = Modifier.weight(1f),
                )
              }
              repeat(columns - rowItems.size) {
                Spacer(modifier = Modifier.weight(1f))
              }
            }
          }
        }
      }
    }
  }
}

@Composable
private fun TrustFeatureCard(
  feature: TrustFeature,
  modifier: Modifier = Modifier,
) {
  Surface(
    color = CharcoalBlack,
    shape = RoundedCornerShape(16.dp),
    border = BorderStroke(1.dp, PureWhite.copy(alpha = 0.12f)),
    modifier = modifier.testTag("trust_card_${feature.id}"),
  ) {
    Row(
      modifier = Modifier.padding(16.dp),
      verticalAlignment = Alignment.Top,
    ) {
      Surface(
        color = CrimsonRed,
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier.size(46.dp),
      ) {
        Box(contentAlignment = Alignment.Center) {
          Icon(
            imageVector = feature.icon,
            contentDescription = null,
            tint = PureWhite,
            modifier = Modifier.size(24.dp),
          )
        }
      }
      Spacer(modifier = Modifier.width(14.dp))
      Column(modifier = Modifier.weight(1f)) {
        Text(
          text = feature.titleMarathi,
          style = MaterialTheme.typography.titleMedium,
          color = PureWhite,
          fontWeight = FontWeight.Bold,
        )
        Text(
          text = feature.subtitleEnglish,
          style = MaterialTheme.typography.labelMedium,
          color = ConstructionAmber,
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
          text = feature.description,
          style = MaterialTheme.typography.bodyMedium,
          color = PureWhite.copy(alpha = 0.78f),
        )
      }
    }
  }
}

@Composable
fun GallerySection(
  onPhotoClick: (GalleryPhoto) -> Unit,
  modifier: Modifier = Modifier,
) {
  Column(
    modifier =
      modifier
        .fillMaxWidth()
        .background(SoftGreySurface)
        .padding(vertical = 28.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
  ) {
    Column(
      modifier = Modifier.fillMaxWidth().widthIn(max = 960.dp).padding(horizontal = 16.dp)
    ) {
      SectionHeader(
        eyebrow = "WORK GALLERY",
        titleMarathi = "कामाची झलक व डिझाइन्स",
        subtitle = "पूर्ण झालेले रस्ते, पार्किंग व डिझायनर पेव्हिंग ब्लॉकचे फोटो पहा (झूम करण्यासाठी फोटोवर टॅप करा).",
      )
    }

    Spacer(modifier = Modifier.height(16.dp))

    LazyRow(
      contentPadding = PaddingValues(horizontal = 16.dp),
      horizontalArrangement = Arrangement.spacedBy(14.dp),
      modifier = Modifier.fillMaxWidth().testTag("gallery_carousel"),
    ) {
      items(BusinessCatalog.galleryPhotos, key = { it.id }) { photo ->
        Card(
          shape = RoundedCornerShape(16.dp),
          colors = CardDefaults.cardColors(containerColor = PureWhite),
          border = BorderStroke(1.dp, LightGreyBorder),
          modifier =
            Modifier.width(270.dp)
              .clickable { onPhotoClick(photo) }
              .testTag("gallery_item_${photo.id}"),
        ) {
          Column {
            Box(modifier = Modifier.fillMaxWidth().aspectRatio(4f / 3f)) {
              Image(
                painter = painterResource(id = photo.imageRes),
                contentDescription = photo.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxWidth().aspectRatio(4f / 3f),
              )
              Box(
                modifier =
                  Modifier.matchParentSize()
                    .background(
                      Brush.verticalGradient(
                        listOf(
                          CharcoalBlack.copy(alpha = 0.0f),
                          CharcoalBlack.copy(alpha = 0.55f),
                        )
                      )
                    )
              )
              Surface(
                color = CharcoalBlack.copy(alpha = 0.72f),
                shape = CircleShape,
                modifier = Modifier.align(Alignment.TopEnd).padding(10.dp),
              ) {
                Icon(
                  imageVector = Icons.Rounded.ZoomIn,
                  contentDescription = "मोठा फोटो पहा",
                  tint = PureWhite,
                  modifier = Modifier.padding(6.dp).size(18.dp),
                )
              }
              Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.align(Alignment.BottomStart).padding(10.dp),
              ) {
                Icon(
                  imageVector = Icons.Rounded.LocationOn,
                  contentDescription = null,
                  tint = ConstructionAmber,
                  modifier = Modifier.size(14.dp),
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                  text = photo.locationTag,
                  style = MaterialTheme.typography.labelMedium,
                  color = PureWhite,
                )
              }
            }
            Text(
              text = photo.title,
              style = MaterialTheme.typography.titleMedium,
              color = CharcoalBlack,
              fontWeight = FontWeight.Bold,
              modifier = Modifier.padding(12.dp),
            )
          }
        }
      }
    }
  }
}

@Composable
fun GalleryLightboxDialog(
  photo: GalleryPhoto,
  onDismiss: () -> Unit,
  onEnquireSimilar: (GalleryPhoto) -> Unit,
) {
  Dialog(
    onDismissRequest = onDismiss,
    properties = DialogProperties(usePlatformDefaultWidth = false),
  ) {
    Surface(
      color = CharcoalBlack,
      shape = RoundedCornerShape(20.dp),
      modifier = Modifier.fillMaxWidth().padding(16.dp).widthIn(max = 560.dp),
    ) {
      Column(modifier = Modifier.padding(16.dp)) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Surface(
            color = CrimsonRedLight.copy(alpha = 0.2f),
            shape = RoundedCornerShape(8.dp),
          ) {
            Text(
              text = photo.locationTag,
              style = MaterialTheme.typography.labelMedium,
              color = ConstructionAmber,
              modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
            )
          }
          IconButton(
            onClick = onDismiss,
            modifier = Modifier.size(48.dp).testTag("gallery_dialog_close"),
          ) {
            Icon(
              imageVector = Icons.Rounded.Close,
              contentDescription = "बंद करा",
              tint = PureWhite,
            )
          }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Image(
          painter = painterResource(id = photo.imageRes),
          contentDescription = photo.title,
          contentScale = ContentScale.Crop,
          modifier =
            Modifier.fillMaxWidth()
              .aspectRatio(4f / 3f)
              .clip(RoundedCornerShape(14.dp)),
        )

        Spacer(modifier = Modifier.height(14.dp))

        Text(
          text = photo.title,
          style = MaterialTheme.typography.titleLarge,
          color = PureWhite,
          fontWeight = FontWeight.Bold,
        )

        Spacer(modifier = Modifier.height(14.dp))

        Button(
          onClick = { onEnquireSimilar(photo) },
          colors =
            ButtonDefaults.buttonColors(
              containerColor = CrimsonRed,
              contentColor = PureWhite,
            ),
          shape = RoundedCornerShape(12.dp),
          modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp),
        ) {
          Text(
            text = "या डिझाइनचे दर विचारा (Enquire Now)",
            style = MaterialTheme.typography.labelLarge,
          )
        }
      }
    }
  }
}
