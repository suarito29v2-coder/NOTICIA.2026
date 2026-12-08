package ec.edu.uteq.noticias

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.view.View
import android.widget.ImageView
import android.widget.Toast
import com.bumptech.glide.Glide
import java.net.URI

internal fun ImageView.loadCover(url: String) {
    Glide.with(this).load(webUri(url)?.toString())
        .placeholder(R.drawable.cover_placeholder)
        .error(R.drawable.cover_placeholder)
        .fallback(R.drawable.cover_placeholder)
        .into(this)
}

internal fun View.openPublication(url: String, browser: Boolean = false) {
    val uri = webUri(url)
    if (uri == null) {
        Toast.makeText(context, R.string.invalid_link, Toast.LENGTH_SHORT).show()
        return
    }
    val intent = Intent(Intent.ACTION_VIEW, uri).addCategory(Intent.CATEGORY_BROWSABLE)
    if (browser) {
        intent.selector = Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_APP_BROWSER)
    }
    try {
        context.startActivity(intent)
    } catch (_: ActivityNotFoundException) {
        Toast.makeText(context, R.string.no_link_app, Toast.LENGTH_SHORT).show()
    } catch (_: SecurityException) {
        Toast.makeText(context, R.string.no_link_app, Toast.LENGTH_SHORT).show()
    }
}

private fun webUri(url: String): Uri? {
    val parsed = runCatching { URI(url.trim()) }.getOrNull() ?: return null
    val scheme = parsed.scheme?.lowercase()
    if (scheme != "https" && scheme != "http") return null
    if (parsed.host == null || parsed.userInfo != null) return null
    return Uri.parse(parsed.toASCIIString()).normalizeScheme()
}
