// Top-level build file where you can add configuration options common to all sub-projects/modules.
buildscript {
  dependencies {
    constraints {
      add("classpath", "com.google.guava:guava:33.8.0-android") {
        because("CVE-2026-102554 in the Android build tools")
      }
      listOf("bcprov", "bcpkix", "bcutil").forEach { module ->
        add("classpath", "org.bouncycastle:$module-jdk18on:1.86") {
          because("Keep Bouncy Castle aligned when fixing CVE-2026-13506 and CVE-2026-8763")
        }
      }
    }
  }
}

plugins {
  alias(libs.plugins.android.application) apply false
  alias(libs.plugins.kotlin.compose) apply false
}

