package io.github.kyrylost.smartstatusbar

import android.os.Build
import android.view.View
import android.view.Window
import androidx.core.view.WindowInsetsControllerCompat

/**
 * The window's `isAppearanceLightStatusBars`, read without side effects.
 *
 * On API 30–32, androidx.core 1.13–1.17 reads it by calling `setSystemBarsAppearance(0, 0)`, which
 * there lays the window out again whenever any appearance flag is set: with Debounce, that redraw
 * started the next check, endlessly. There the theme, `enableEdgeToEdge()` and every androidx.core
 * version also keep the flag in the decor view's system UI visibility, so it is read from there, as
 * core 1.18+ does.
 */
@Suppress("DEPRECATION")
internal fun Window.isLightStatusBars(insetsController: WindowInsetsControllerCompat): Boolean =
    if (Build.VERSION.SDK_INT in Build.VERSION_CODES.R..Build.VERSION_CODES.S_V2) {
        (decorView.systemUiVisibility and View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR) != 0
    } else {
        insetsController.isAppearanceLightStatusBars
    }
