package com.example.model

import androidx.annotation.DrawableRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CurrencyRupee
import androidx.compose.material.icons.rounded.Engineering
import androidx.compose.material.icons.rounded.LocalShipping
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material.icons.rounded.WorkspacePremium
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.R

object BusinessInfo {
  const val BUSINESS_NAME = "श्री शिवशंकर पेव्हिंग ब्लॉक & AAC ब्लॉक"
  const val SHORT_NAME = "श्री शिवशंकर ब्लॉक्स"
  const val OWNER_NAME = "प्रोप्रा. डी.के. थोरबोले - पाटील"
  const val ADDRESS = "विडारी बंगल्या शेजारी, पंढरपूर - सांगोला रोड, पंढरपूर"
  const val DISTRICT_NOTE = "ता. पंढरपूर, जि. सोलापूर - ४१३३०४"
  const val TAGLINE = "आमच्याकडे उत्कृष्ट चांगल्या प्रतीचे पेव्हिंग ब्लॉक, AAC ब्लॉक योग्य दरात मिळतील."
  const val PRIMARY_WHATSAPP_DIGITS = "9404534141"
  const val MAPS_QUERY = "Vidari Bungalow, Pandharpur Sangola Road, Pandharpur, Maharashtra"
}

data class BlockProduct(
  val id: String,
  val titleMarathi: String,
  val subtitleEnglish: String,
  val description: String,
  val specChip: String,
  val badgeText: String,
  @DrawableRes val imageRes: Int,
  val piecesPerSqFt: Double,
  val minRatePerSqFt: Int,
  val maxRatePerSqFt: Int,
  val minRatePerPiece: Int,
  val maxRatePerPiece: Int,
)

data class TrustFeature(
  val id: String,
  val titleMarathi: String,
  val subtitleEnglish: String,
  val description: String,
  val icon: ImageVector,
)

data class GalleryPhoto(
  val id: String,
  val title: String,
  val locationTag: String,
  val productId: String,
  @DrawableRes val imageRes: Int,
)

data class ContactNumber(val id: String, val number: String, val roleLabel: String)

enum class QuantityUnit(val label: String, val shortLabel: String) {
  SQ_FT("चौ.फूट (Sq.Ft)", "Sq.Ft"),
  PIECES("नग (Pieces)", "Pieces"),
}

enum class PageSection(val label: String) {
  HERO("मुख्य पान"),
  PRODUCTS("उत्पादने"),
  WHY_US("वैशिष्ट्ये"),
  CALCULATOR("दर अंदाज"),
  GALLERY("गॅलरी"),
  CONTACT("संपर्क"),
}

object BusinessCatalog {
  val products: List<BlockProduct> =
    listOf(
      BlockProduct(
        id = "ishape",
        titleMarathi = "आय-शेप पेव्हिंग ब्लॉक",
        subtitleEnglish = "I-Shape Paving Block (Red-Yellow)",
        description =
          "जड वाहतुकीसाठी मजबूत इंटरलॉकिंग I-Shape ब्लॉक्स. रस्ते, पेट्रोल पंप, गोदाम व कमर्शियल पार्किंगसाठी सर्वोत्तम टिकाऊपणा.",
        specChip = "60mm / 80mm • Red & Yellow",
        badgeText = "Heavy Duty",
        imageRes = R.drawable.img_paving_ishape_1796289076843,
        piecesPerSqFt = 3.2,
        minRatePerSqFt = 42,
        maxRatePerSqFt = 58,
        minRatePerPiece = 14,
        maxRatePerPiece = 19,
      ),
      BlockProduct(
        id = "designer",
        titleMarathi = "डिझायनर पेव्हिंग ब्लॉक",
        subtitleEnglish = "Designer Paving Block (Black-Red Check)",
        description =
          "बंगला, घराचे अंगण आणि दुकानासमोर आकर्षक लूकसाठी ब्लॅक-रेड चेक डिझाइन. कलर फेड न होणारी प्रीमियम ग्लॉसी व मॅट फिनिश.",
        specChip = "60mm • Black-Red Check",
        badgeText = "Bestseller",
        imageRes = R.drawable.img_paving_designer_1796289077160,
        piecesPerSqFt = 4.0,
        minRatePerSqFt = 46,
        maxRatePerSqFt = 64,
        minRatePerPiece = 12,
        maxRatePerPiece = 16,
      ),
      BlockProduct(
        id = "aac",
        titleMarathi = "AAC ब्लॉक (व्हाईट ब्लॉक)",
        subtitleEnglish = "AAC Block (Lightweight White Block)",
        description =
          "लाल विटांच्या तुलनेत ३ पटीने हलके, उष्णता व आवाज रोधक (Heat & Sound Proof). जलद बांधकाम आणि सिमेंट-वाळूची मोठी बचत.",
        specChip = "4\" / 6\" / 8\" • 600×200mm",
        badgeText = "Eco & Light",
        imageRes = R.drawable.img_aac_block_1796289077358,
        piecesPerSqFt = 0.78, // ~1.29 sq.ft wall coverage per 600x200mm block
        minRatePerSqFt = 48,
        maxRatePerSqFt = 72,
        minRatePerPiece = 52,
        maxRatePerPiece = 95,
      ),
      BlockProduct(
        id = "parking",
        titleMarathi = "पार्किंग व गार्डन पेव्हिंग ब्लॉक",
        subtitleEnglish = "Paving Block for Parking / Garden",
        description =
          "कार पार्किंग, गार्डन वॉकवे आणि सोसायटी परिसरासाठी स्लिप-रेझिस्टंट झिग-झॅग व कॉबल डिझाइन ब्लॉक्स. पावसाळ्यातही सुरक्षित पकड.",
        specChip = "60mm • Anti-Skid Zig-Zag",
        badgeText = "Garden & Parking",
        imageRes = R.drawable.img_paving_parking_1796289099867,
        piecesPerSqFt = 3.5,
        minRatePerSqFt = 44,
        maxRatePerSqFt = 60,
        minRatePerPiece = 13,
        maxRatePerPiece = 18,
      ),
    )

  val trustFeatures: List<TrustFeature> =
    listOf(
      TrustFeature(
        id = "durable",
        titleMarathi = "मजबूत आणि टिकाऊ",
        subtitleEnglish = "Strong & Durable",
        description = "उच्च कॉम्प्रेसिव्ह स्ट्रेंथ आणि वर्षानुवर्षे टिकणारे मजबूत इंटरलॉकिंग.",
        icon = Icons.Rounded.Engineering,
      ),
      TrustFeature(
        id = "quality",
        titleMarathi = "उत्कृष्ट दर्जा",
        subtitleEnglish = "Best Quality Material",
        description = "सिमेंट, क्रश सँड आणि कलर पिगमेंटचे अचूक प्रमाण व आधुनिक क्युरिंग.",
        icon = Icons.Rounded.Verified,
      ),
      TrustFeature(
        id = "price",
        titleMarathi = "योग्य व वाजवी दर",
        subtitleEnglish = "Reasonable Factory Price",
        description = "कोणत्याही मध्यस्थाशिवाय थेट उत्पादकाकडून योग्य दरात माल मिळेल.",
        icon = Icons.Rounded.CurrencyRupee,
      ),
      TrustFeature(
        id = "delivery",
        titleMarathi = "जलद होम डिलिव्हरी",
        subtitleEnglish = "Fast Delivery (Pandharpur & Sangola)",
        description = "पंढरपूर, सांगोला, मंगळवेढा व परिसरात थेट साईटवर वेळेवर पोहोच.",
        icon = Icons.Rounded.LocalShipping,
      ),
      TrustFeature(
        id = "trusted",
        titleMarathi = "विश्वासार्ह स्थानिक व्यवसाय",
        subtitleEnglish = "Trusted Local Business",
        description = "प्रोप्रा. डी.के. थोरबोले - पाटील यांचे हजारो समाधानी ग्राहकांचे विश्वासू केंद्र.",
        icon = Icons.Rounded.WorkspacePremium,
      ),
    )

  val galleryPhotos: List<GalleryPhoto> =
    listOf(
      GalleryPhoto(
        id = "g1",
        title = "रेड-यलो व ग्रे इंटरलॉकिंग रोड वर्क",
        locationTag = "पंढरपूर - सांगोला रोड",
        productId = "ishape",
        imageRes = R.drawable.img_hero_paving_road_1796289077602,
      ),
      GalleryPhoto(
        id = "g2",
        title = "ब्लॅक-रेड चेक डिझायनर बंगला पार्किंग",
        locationTag = "पंढरपूर शहर साईट",
        productId = "designer",
        imageRes = R.drawable.img_paving_designer_1796289077160,
      ),
      GalleryPhoto(
        id = "g3",
        title = "जड वाहतुकीसाठी हेवी ड्युटी I-Shape ब्लॉक्स",
        locationTag = "फॅक्टरी रेडी स्टॉक",
        productId = "ishape",
        imageRes = R.drawable.img_paving_ishape_1796289076843,
      ),
      GalleryPhoto(
        id = "g4",
        title = "गार्डन वॉकवे आणि सोसायटी पार्किंग",
        locationTag = "सांगोला रोड परिसर",
        productId = "parking",
        imageRes = R.drawable.img_paving_parking_1796289099867,
      ),
      GalleryPhoto(
        id = "g5",
        title = "प्रीमियम AAC ब्लॉक पॅलेट स्टॉक",
        locationTag = "थेट साईट डिलिव्हरीसाठी सज्ज",
        productId = "aac",
        imageRes = R.drawable.img_aac_block_1796289077358,
      ),
    )

  val contactNumbers: List<ContactNumber> =
    listOf(
      ContactNumber("c1", "9404534141", "मुख्य संपर्क (प्रोप्रा. डी.के. थोरबोले - पाटील)"),
      ContactNumber("c2", "9604143307", "ऑर्डर व कोटेशन चौकशी"),
      ContactNumber("c3", "7887334327", "डिलिव्हरी व साईट माहिती"),
    )

  val suggestedLocations: List<String> =
    listOf("पंढरपूर", "सांगोला", "मंगळवेढा", "करकंब", "आटपाडी", "माढा")
}
