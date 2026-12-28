package org.none.android

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity

/** Launcher entry: branded splash, then language selection on first launch or the board. */
class LauncherActivity : AppCompatActivity() {

    private val handler = Handler(Looper.getMainLooper())
    private val openNext = Runnable {
        if (isFinishing) return@Runnable
        val next = if (LanguageSelectionActivity.isFirstLaunch(this)) {
            LanguageSelectionActivity::class.java
        } else {
            MainActivity::class.java
        }
        startActivity(Intent(this, next))
        finish()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)
        fitSystemBars()
        handler.postDelayed(openNext, SPLASH_MS)
    }

    override fun onDestroy() {
        handler.removeCallbacks(openNext)
        super.onDestroy()
    }

    companion object {
        private const val SPLASH_MS = 900L
    }
}
