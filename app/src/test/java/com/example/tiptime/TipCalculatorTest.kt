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

import org.junit.Assert.assertEquals
import org.junit.Test

/**
 * Unit Test (JUnit4) untuk logika kalkulasi tip di [TipCalculator].
 * Berjalan di JVM lokal (app/src/test) — tanpa emulator.
 */
class TipCalculatorTest {

    // ===== Skenario dari Codelab =====

    @Test
    fun calculateTip_20PercentNoRoundup() {
        val amount = 33.0
        val tipPercent = 0.20
        val expectedTip = 6.6
        val actualTip = TipCalculator.calculateTip(amount, tipPercent, false)
        assertEquals(expectedTip, actualTip, 0.001)
    }

    @Test
    fun calculateTip_20PercentRoundup() {
        val amount = 33.0
        val tipPercent = 0.20
        val expectedTip = 7.0
        val actualTip = TipCalculator.calculateTip(amount, tipPercent, true)
        assertEquals(expectedTip, actualTip, 0.001)
    }

    // ===== Skenario uji buatan sendiri (di luar tutorial) =====

    /** Skenario 1: tip 10% dari 100.0 harus tepat 10.0 (pembulatan ke atas). */
    @Test
    fun calculateTip_10PercentOf100_roundUp() {
        val amount = 100.0
        val tipPercent = 0.10
        val expectedTip = 10.0
        val actualTip = TipCalculator.calculateTip(amount, tipPercent, true)
        assertEquals(expectedTip, actualTip, 0.001)
    }

    /** Skenario 2: tip 15% dari 200.0 harus tepat 30.0. */
    @Test
    fun calculateTip_15PercentOf200() {
        val amount = 200.0
        val tipPercent = 0.15
        val expectedTip = 30.0
        val actualTip = TipCalculator.calculateTip(amount, tipPercent, false)
        assertEquals(expectedTip, actualTip, 0.001)
    }

    /** Skenario 3: tip 18% dari 50.5 = 9.09, dibulatkan ke atas (ceil) = 10.0. */
    @Test
    fun calculateTip_18PercentOf50_5_roundUp() {
        val amount = 50.5
        val tipPercent = 0.18
        val expectedTip = 10.0
        val actualTip = TipCalculator.calculateTip(amount, tipPercent, true)
        assertEquals(expectedTip, actualTip, 0.001)
    }

    /** Skenario 4: tip 18% dari 50.5 tanpa pembulatan = 9.09. */
    @Test
    fun calculateTip_18PercentOf50_5_noRoundUp() {
        val amount = 50.5
        val tipPercent = 0.18
        val expectedTip = 9.09
        val actualTip = TipCalculator.calculateTip(amount, tipPercent, false)
        assertEquals(expectedTip, actualTip, 0.001)
    }

    /** Skenario 5: format Rupiah — 6.6 harus menjadi "Rp6,60". */
    @Test
    fun formatTip_idID_returnsRupiah() {
        val tip = 6.6
        val formatted = TipCalculator.formatTip(tip, false)
        assertEquals("Rp6,60", formatted)
    }
}
