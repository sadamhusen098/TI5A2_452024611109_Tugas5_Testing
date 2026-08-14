/*
 * Copyright (C) 2023 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.example.tiptime

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.performTextReplacement
import org.junit.Rule
import org.junit.Test

/**
 * Instrumentation Test (Compose UI Test) — berjalan di emulator/perangkat
 * (app/src/androidTest). Memastikan interaksi pengguna menghasilkan UI yang benar.
 */
class TipTimeUiTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    /** Skenario dari Codelab: input biaya + pilih persentase + hitung -> tip muncul. */
    @Test
    fun calculate_20_percent_tip() {
        composeTestRule.setContent {
            TipTimeApp()
        }
        // Isi biaya layanan
        composeTestRule.onNodeWithTag("amountInput").performTextInput("100.00")
        // Pilih 20% (index 3 pada daftar opsi 10/15/18/20)
        composeTestRule.onNodeWithTag("tipOption3").performClick()
        // Klik Hitung
        composeTestRule.onNodeWithText("Hitung").performClick()
        // Verifikasi hasil tip muncul
        composeTestRule.onNodeWithText("Jumlah Tip: Rp20,00", substring = true)
            .performScrollTo()
            .assertIsDisplayed()
    }

    /** Validasi: input kosong -> pesan error muncul (tidak crash). */
    @Test
    fun empty_input_shows_error_message() {
        composeTestRule.setContent {
            TipTimeApp()
        }
        composeTestRule.onNodeWithText("Hitung").performClick()
        composeTestRule.onNodeWithText("Masukkan biaya layanan terlebih dahulu")
            .assertIsDisplayed()
    }

    /** Validasi: input non-angka -> pesan error muncul (tidak crash). */
    @Test
    fun non_numeric_input_shows_error_message() {
        composeTestRule.setContent {
            TipTimeApp()
        }
        composeTestRule.onNodeWithTag("amountInput").performTextInput("abc")
        composeTestRule.onNodeWithText("Hitung").performClick()
        composeTestRule.onNodeWithText("Masukkan biaya layanan terlebih dahulu")
            .assertIsDisplayed()
    }

    /** Skenario uji buatan sendiri: round up tip 20% dari 33.0 -> Rp7,00. */
    @Test
    fun round_up_tip_20_percent_of_33_is_7() {
        composeTestRule.setContent {
            TipTimeApp()
        }
        composeTestRule.onNodeWithTag("amountInput").performTextReplacement("33.0")
        composeTestRule.onNodeWithTag("tipOption3").performClick()
        composeTestRule.onNodeWithTag("roundUpSwitch").performClick()
        composeTestRule.onNodeWithText("Hitung").performClick()
        composeTestRule.onNodeWithText("Jumlah Tip: Rp7,00", substring = true)
            .performScrollTo()
            .assertIsDisplayed()
    }
}
