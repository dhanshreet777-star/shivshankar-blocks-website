package com.example.util

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import com.example.model.BusinessInfo

object IntentHelpers {
  fun openWhatsApp(context: Context, message: String, phoneDigits: String = BusinessInfo.PRIMARY_WHATSAPP_DIGITS) {
    val encodedMessage = Uri.encode(message)
    val url = "https://wa.me/91$phoneDigits?text=$encodedMessage"
    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
    try {
      context.startActivity(intent)
    } catch (_: ActivityNotFoundException) {
      Toast.makeText(
          context,
          "WhatsApp किंवा ब्राउझर उपलब्ध नाही. कृपया $phoneDigits वर कॉल करा.",
          Toast.LENGTH_LONG,
        )
        .show()
    }
  }

  fun dialPhoneNumber(context: Context, phoneNumber: String) {
    val cleanNumber = phoneNumber.filter { it.isDigit() }
    val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$cleanNumber"))
    try {
      context.startActivity(intent)
    } catch (_: ActivityNotFoundException) {
      Toast.makeText(context, "डायलर उघडता आला नाही: $phoneNumber", Toast.LENGTH_SHORT).show()
    }
  }

  fun openGoogleMaps(context: Context) {
    val encodedQuery = Uri.encode(BusinessInfo.MAPS_QUERY)
    val geoIntent = Intent(Intent.ACTION_VIEW, Uri.parse("geo:17.6650,75.3150?q=$encodedQuery"))
    try {
      context.startActivity(geoIntent)
    } catch (_: ActivityNotFoundException) {
      val webIntent =
        Intent(
          Intent.ACTION_VIEW,
          Uri.parse("https://www.google.com/maps/search/?api=1&query=$encodedQuery"),
        )
      try {
        context.startActivity(webIntent)
      } catch (_: ActivityNotFoundException) {
        Toast.makeText(context, "Google Maps उघडता आले नाही.", Toast.LENGTH_SHORT).show()
      }
    }
  }
}
