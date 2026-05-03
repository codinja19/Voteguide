// ─────────────────────────────────────────────
//  build.gradle (project-level)
//  ─────────────────────────────
//  This is the TOP-LEVEL build file.
//  It applies plugins used across ALL modules.
//
//  In a single-module app like ours, this just
//  declares what plugins exist (they're applied
//  in the app-level build.gradle.kts).
// ─────────────────────────────────────────────

plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android)      apply false
    alias(libs.plugins.kotlin.compose)      apply false
}
