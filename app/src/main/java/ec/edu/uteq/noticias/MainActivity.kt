package ec.edu.uteq.noticias

import android.app.Activity
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.os.Bundle
import android.util.Log
import android.view.View
import android.view.WindowInsets
import android.widget.Button
import android.widget.ListView
import android.widget.ProgressBar
import android.widget.TextView
import ec.edu.uteq.noticias.data.PublicacionesRepository
import ec.edu.uteq.noticias.data.SupabaseConnection
import kotlinx.coroutines.*

class MainActivity : Activity() {
    private enum class Section(val tab: Int, val label: Int) {
        NEWS(R.id.nav_news, R.string.news),
        VIDEOS(R.id.nav_videos, R.string.videos),
        MAGAZINES(R.id.nav_magazines, R.string.magazines)
    }

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)
    private val repository by lazy { PublicacionesRepository(SupabaseConnection.client) }
    private var load: Job? = null
    private var section = Section.NEWS
    private lateinit var list: ListView
    private lateinit var progress: ProgressBar
    private lateinit var status: TextView
    private lateinit var retry: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        findViewById<View>(R.id.root).setOnApplyWindowInsetsListener { view, insets ->
            @Suppress("DEPRECATION")
            if (android.os.Build.VERSION.SDK_INT >= 30) {
                val bars = insets.getInsets(WindowInsets.Type.systemBars() or WindowInsets.Type.displayCutout())
                view.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            } else {
                view.setPadding(insets.systemWindowInsetLeft, insets.systemWindowInsetTop,
                    insets.systemWindowInsetRight, insets.systemWindowInsetBottom)
            }
            insets
        }
        list = findViewById<ListView>(R.id.publications).apply { itemsCanFocus = true }
        progress = findViewById(R.id.progress)
        status = findViewById(R.id.status)
        retry = findViewById(R.id.retry)
        retry.setOnClickListener { show(section) }
        Section.entries.forEach { item ->
            findViewById<Button>(item.tab).setOnClickListener {
                if (section != item) show(item)
            }
        }
        val restored = Section.entries.firstOrNull { it.name == savedInstanceState?.getString("section") }
        show(restored ?: Section.NEWS)
    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putString("section", section.name)
        super.onSaveInstanceState(outState)
    }

    override fun onDestroy() {
        scope.cancel()
        super.onDestroy()
    }

    private fun show(selected: Section) {
        load?.cancel()
        section = selected
        findViewById<TextView>(R.id.section_title).setText(selected.label)
        Section.entries.forEach { item ->
            findViewById<Button>(item.tab).isSelected = item == selected
        }
        list.adapter = null
        list.visibility = View.GONE
        retry.visibility = View.GONE
        progress.visibility = View.VISIBLE
        status.visibility = View.VISIBLE
        status.setText(R.string.loading)
        load = scope.launch {
            try {
                if (!SupabaseConnection.isConfigured()) {
                    message(R.string.config_missing)
                    return@launch
                }
                if (!hasInternet()) {
                    message(R.string.offline)
                    return@launch
                }
                val adapter = when (selected) {
                    Section.NEWS -> NoticiasAdapter(withContext(Dispatchers.IO) { repository.ultimasNoticias() })
                    Section.VIDEOS -> VideosAdapter(withContext(Dispatchers.IO) { repository.ultimosVideos() })
                    Section.MAGAZINES -> RevistasAdapter(withContext(Dispatchers.IO) { repository.ultimasRevistas() })
                }
                Log.i("UTEQSupabase", "${selected.name}: ${adapter.count} registros")
                if (adapter.isEmpty) {
                    message(R.string.empty)
                } else {
                    progress.visibility = View.GONE
                    status.visibility = View.GONE
                    list.adapter = adapter
                    list.visibility = View.VISIBLE
                }
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (error: Exception) {
                Log.w("UTEQSupabase", "${selected.name}: ${error.javaClass.simpleName}")
                message(if (hasInternet()) R.string.load_error else R.string.offline)
            }
        }
    }

    private fun hasInternet(): Boolean {
        val manager = getSystemService(ConnectivityManager::class.java)
        return manager.getNetworkCapabilities(manager.activeNetwork)
            ?.hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED) == true
    }

    private fun message(text: Int) {
        progress.visibility = View.GONE
        status.setText(text)
        retry.visibility = View.VISIBLE
    }
}
