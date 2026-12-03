package com.example.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Chat
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.model.BusinessCatalog
import com.example.model.BusinessInfo
import com.example.model.PageSection
import com.example.ui.components.BrandTopBar
import com.example.ui.components.CalculatorEnquirySection
import com.example.ui.components.ContactSection
import com.example.ui.components.FooterSection
import com.example.ui.components.GalleryLightboxDialog
import com.example.ui.components.GallerySection
import com.example.ui.components.HeroBannerSection
import com.example.ui.components.ProductsSection
import com.example.ui.components.WhyChooseUsSection
import com.example.ui.theme.CharcoalBlack
import com.example.ui.theme.CrimsonRed
import com.example.ui.theme.CrimsonRedLight
import com.example.ui.theme.LightGreyBorder
import com.example.ui.theme.MediumGrey
import com.example.ui.theme.OffWhiteBackground
import com.example.ui.theme.PureWhite
import com.example.ui.theme.SoftGreySurface
import com.example.ui.theme.WhatsAppGreen
import com.example.util.IntentHelpers
import com.example.viewmodel.BusinessViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShivshankarAppScreen(
  viewModel: BusinessViewModel = viewModel(),
) {
  val uiState by viewModel.uiState.collectAsStateWithLifecycle()
  val context = LocalContext.current
  val listState = rememberLazyListState()
  val coroutineScope = rememberCoroutineScope()
  val snackbarHostState = remember { SnackbarHostState() }
  var showCallSheet by remember { mutableStateOf(false) }

  val activeSection by remember {
    derivedStateOf {
      when (listState.firstVisibleItemIndex) {
        0 -> PageSection.HERO
        1 -> PageSection.PRODUCTS
        2 -> PageSection.WHY_US
        3 -> PageSection.CALCULATOR
        4 -> PageSection.GALLERY
        else -> PageSection.CONTACT
      }
    }
  }

  fun scrollToSection(section: PageSection) {
    val index =
      when (section) {
        PageSection.HERO -> 0
        PageSection.PRODUCTS -> 1
        PageSection.WHY_US -> 2
        PageSection.CALCULATOR -> 3
        PageSection.GALLERY -> 4
        PageSection.CONTACT -> 5
      }
    coroutineScope.launch { listState.animateScrollToItem(index) }
  }

  Scaffold(
    containerColor = OffWhiteBackground,
    contentWindowInsets = WindowInsets(0, 0, 0, 0),
    snackbarHost = {
      SnackbarHost(
        hostState = snackbarHostState,
        modifier = Modifier.windowInsetsPadding(WindowInsets.navigationBars),
      )
    },
    topBar = {
      BrandTopBar(
        activeSection = activeSection,
        onNavigateSection = ::scrollToSection,
        onQuickCall = { showCallSheet = true },
      )
    },
    floatingActionButton = {
      ExtendedFloatingActionButton(
        onClick = {
          IntentHelpers.openWhatsApp(
            context = context,
            message =
              "नमस्कार ${BusinessInfo.BUSINESS_NAME}, मला पेव्हिंग ब्लॉक / AAC ब्लॉक बद्दल माहिती व दर हवे आहेत.",
          )
        },
        containerColor = WhatsAppGreen,
        contentColor = PureWhite,
        shape = CircleShape,
        elevation = FloatingActionButtonDefaults.elevation(defaultElevation = 8.dp),
        icon = {
          Icon(
            imageVector = Icons.AutoMirrored.Rounded.Chat,
            contentDescription = "WhatsApp वर मेसेज करा",
            modifier = Modifier.size(24.dp),
          )
        },
        text = {
          Text(
            text = "WhatsApp",
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.ExtraBold,
          )
        },
        modifier =
          Modifier.windowInsetsPadding(WindowInsets.navigationBars)
            .heightIn(min = 52.dp)
            .testTag("floating_whatsapp_button"),
      )
    },
  ) { innerPadding ->
    BoxWithConstraints(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
      val isWideScreen = maxWidth >= 600.dp

      LazyColumn(
        state = listState,
        modifier = Modifier.fillMaxSize().testTag("main_scroll_list"),
      ) {
        // 0: Hero Section
        item(key = "hero") {
          HeroBannerSection(
            onCallNow = { showCallSheet = true },
            onWhatsAppClick = {
              IntentHelpers.openWhatsApp(
                context = context,
                message =
                  "नमस्कार ${BusinessInfo.BUSINESS_NAME}, मला पेव्हिंग ब्लॉक / AAC ब्लॉकचे दर जाणून घ्यायचे आहेत.",
              )
            },
            onExploreProducts = { scrollToSection(PageSection.PRODUCTS) },
          )
        }

        // 1: Products Section (4 cards)
        item(key = "products") {
          ProductsSection(
            isWideScreen = isWideScreen,
            onEnquireProduct = { product ->
              viewModel.onProductSelected(product, fromEnquireButton = true)
              scrollToSection(PageSection.CALCULATOR)
            },
          )
        }

        // 2: Why Choose Us Section
        item(key = "why_us") {
          WhyChooseUsSection(isWideScreen = isWideScreen)
        }

        // 3: Price Calculator / Enquiry Form
        item(key = "calculator") {
          CalculatorEnquirySection(
            uiState = uiState,
            onNameChange = viewModel::onNameChange,
            onMobileChange = viewModel::onMobileChange,
            onProductSelect = { viewModel.onProductSelected(it, fromEnquireButton = false) },
            onQuantityChange = viewModel::onQuantityChange,
            onUnitChange = viewModel::onUnitChange,
            onLocationChange = viewModel::onLocationChange,
            onSubmitWhatsApp = {
              val message = viewModel.validateAndBuildWhatsAppMessage()
              if (message != null) {
                viewModel.clearPrefillNotice()
                IntentHelpers.openWhatsApp(context = context, message = message)
              } else {
                coroutineScope.launch {
                  snackbarHostState.showSnackbar("कृपया फॉर्ममधील सर्व आवश्यक माहिती भरा.")
                }
              }
            },
          )
        }

        // 4: Gallery Section
        item(key = "gallery") {
          GallerySection(onPhotoClick = viewModel::openGalleryPhoto)
        }

        // 5: Contact Section
        item(key = "contact") {
          ContactSection(
            isWideScreen = isWideScreen,
            onCallNumber = { number -> IntentHelpers.dialPhoneNumber(context, number) },
            onOpenMaps = { IntentHelpers.openGoogleMaps(context) },
            onOpenWhatsApp = {
              IntentHelpers.openWhatsApp(
                context = context,
                message = "नमस्कार ${BusinessInfo.BUSINESS_NAME}, मला मटेरियल व डिलिव्हरीबद्दल बोलायचे आहे.",
              )
            },
          )
        }

        // 6: Footer Section
        item(key = "footer") {
          FooterSection(onNavigateSection = ::scrollToSection)
        }
      }
    }
  }

  // Gallery Lightbox Zoom Dialog
  val activePhoto = uiState.selectedGalleryPhoto
  if (activePhoto != null) {
    GalleryLightboxDialog(
      photo = activePhoto,
      onDismiss = viewModel::closeGalleryPhoto,
      onEnquireSimilar = { photo ->
        viewModel.closeGalleryPhoto()
        val matched =
          BusinessCatalog.products.find { it.id == photo.productId }
            ?: BusinessCatalog.products.first()
        viewModel.onProductSelected(matched, fromEnquireButton = true)
        scrollToSection(PageSection.CALCULATOR)
      },
    )
  }

  // Quick Call Bottom Sheet (for Hero / Top Bar Call Now CTA)
  if (showCallSheet) {
    ModalBottomSheet(
      onDismissRequest = { showCallSheet = false },
      sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
      containerColor = PureWhite,
    ) {
      Column(
        modifier =
          Modifier.fillMaxWidth()
            .windowInsetsPadding(WindowInsets.navigationBars)
            .padding(horizontal = 20.dp, vertical = 12.dp)
            .padding(bottom = 16.dp)
      ) {
        Text(
          text = "संपर्क क्रमांक निवडा (Call Now)",
          style = MaterialTheme.typography.headlineSmall,
          color = CharcoalBlack,
          fontWeight = FontWeight.ExtraBold,
        )
        Text(
          text = BusinessInfo.OWNER_NAME,
          style = MaterialTheme.typography.bodyMedium,
          color = CrimsonRed,
          fontWeight = FontWeight.Bold,
        )
        Spacer(modifier = Modifier.height(14.dp))

        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
          BusinessCatalog.contactNumbers.forEach { contact ->
            Surface(
              onClick = {
                showCallSheet = false
                IntentHelpers.dialPhoneNumber(context, contact.number)
              },
              color = SoftGreySurface,
              border = BorderStroke(1.dp, LightGreyBorder),
              shape = RoundedCornerShape(14.dp),
              modifier =
                Modifier.fillMaxWidth()
                  .heightIn(min = 58.dp)
                  .testTag("sheet_call_${contact.number}"),
            ) {
              Row(
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
              ) {
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                  Box(
                    modifier = Modifier.size(40.dp).clip(CircleShape).background(CrimsonRed),
                    contentAlignment = Alignment.Center,
                  ) {
                    Icon(
                      imageVector = Icons.Rounded.Call,
                      contentDescription = null,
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
                Surface(color = CrimsonRedLight, shape = RoundedCornerShape(8.dp)) {
                  Text(
                    text = "Call",
                    style = MaterialTheme.typography.labelLarge,
                    color = CrimsonRed,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                  )
                }
              }
            }
          }
        }
      }
    }
  }
}
