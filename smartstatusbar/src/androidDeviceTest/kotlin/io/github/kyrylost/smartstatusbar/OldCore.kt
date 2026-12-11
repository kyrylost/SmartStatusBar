package io.github.kyrylost.smartstatusbar

/**
 * Tests that CI also runs on API 30 against androidx.core 1.17 (`-PoldCore`), whose
 * `isAppearanceLightStatusBars` lays the window out again there (see StatusBarAppearance.kt).
 */
@Retention(AnnotationRetention.RUNTIME)
@Target(AnnotationTarget.FUNCTION)
internal annotation class OldCore
