// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    // Declare both Android plugin variants at the root so all modules use
    // the same AGP version from the version catalog.
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.android.library) apply false
    id("com.google.gms.google-services") version "4.5.0" apply false
}