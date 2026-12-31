package com.example.ui

import android.content.ActivityNotFoundException
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.provider.CalendarContract
import com.example.R
import com.example.data.BillSummary
import java.util.Calendar

fun copyTextToClipboard(context: Context, label: String, text: String) {
    val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager
    clipboard?.setPrimaryClip(ClipData.newPlainText(label, text))
}

fun shareBillSummary(context: Context, bill: BillSummary) {
    val shareBody = bill.formatShareText()
    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_SUBJECT, "Ringkasan Tagihan ${bill.brandName} - ${bill.userId}")
        putExtra(Intent.EXTRA_TEXT, shareBody)
    }
    val chooser = Intent.createChooser(intent, context.getString(R.string.share_chooser_title))
    context.startActivity(chooser)
}

fun openDueDateReminder(context: Context, bill: BillSummary): Boolean {
    val startMillis = Calendar.getInstance().apply {
        set(bill.dueYear, bill.dueMonthZeroBased, bill.dueDayOfMonth, 9, 0, 0)
        set(Calendar.MILLISECOND, 0)
    }.timeInMillis
    val endMillis = startMillis + 60L * 60L * 1000L

    val intent = Intent(Intent.ACTION_INSERT).apply {
        data = CalendarContract.Events.CONTENT_URI
        putExtra(CalendarContract.Events.TITLE, context.getString(R.string.calendar_event_title))
        putExtra(CalendarContract.Events.DESCRIPTION, context.getString(R.string.calendar_event_desc))
        putExtra(CalendarContract.EXTRA_EVENT_BEGIN_TIME, startMillis)
        putExtra(CalendarContract.EXTRA_EVENT_END_TIME, endMillis)
        putExtra(CalendarContract.Events.ALL_DAY, false)
    }
    return try {
        context.startActivity(intent)
        true
    } catch (_: ActivityNotFoundException) {
        false
    }
}

fun dialPhoneNumber(context: Context, phoneNumber: String): Boolean {
    val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$phoneNumber"))
    return try {
        context.startActivity(intent)
        true
    } catch (_: ActivityNotFoundException) {
        false
    }
}
