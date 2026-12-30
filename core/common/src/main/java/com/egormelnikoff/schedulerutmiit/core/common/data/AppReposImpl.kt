package com.egormelnikoff.schedulerutmiit.core.common.data

import android.content.ActivityNotFoundException
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.core.net.toUri
import com.egormelnikoff.schedulerutmiit.core.common.R
import com.egormelnikoff.schedulerutmiit.core.common.domain.AppRepos
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AppReposImpl @Inject constructor(
    @ApplicationContext private val context: Context
): AppRepos {
    private val clipboard = ContextCompat.getSystemService(context, ClipboardManager::class.java)

    override suspend fun copyText(text: String) {
        val clip = ClipData.newPlainText(null, text)
        clipboard?.setPrimaryClip(clip)
    }

    override fun dialPhone(phone: String) {
        val intent = Intent(Intent.ACTION_DIAL).apply {
            data = "tel:${phone.trim()}".toUri()
        }
        startActivity(intent, R.string.common_no_phone_app)
    }

    override fun goToMap(address: String) {
        val intent = Intent(Intent.ACTION_VIEW).apply {
            data = "geo:0,0?q=$address".toUri()
        }

        startActivity(intent, R.string.common_no_map_app)
    }

    override fun sendEmail(email: String, subject: String?) {
        val intent = Intent(Intent.ACTION_SENDTO).apply {
            data = "mailto:".toUri()
            putExtra(Intent.EXTRA_EMAIL, arrayOf(email))
            subject?.let { putExtra(Intent.EXTRA_SUBJECT, it) }
        }
        startActivity(intent, R.string.common_no_email_app)
    }

    override fun launchUrl(url: String) {
        val intent = Intent(Intent.ACTION_VIEW, url.toUri())
        startActivity(intent, R.string.common_no_browser_app)
    }

    override fun shareText(text: String) {
        val sendIntent = Intent().apply {
            action = Intent.ACTION_SEND
            putExtra(Intent.EXTRA_TEXT, text)
            type = "text/plain"
        }

        val shareIntent = Intent.createChooser(sendIntent, null).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }

        context.startActivity(shareIntent)
    }

    private fun startActivity(intent: Intent, errorRes: Int) {
        try {
            context.startActivity(intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
        } catch (e: ActivityNotFoundException) {
            Toast.makeText(context, errorRes, Toast.LENGTH_SHORT).show()
        }
    }
}