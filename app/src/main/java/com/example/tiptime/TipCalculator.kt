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

import java.math.RoundingMode
import java.text.NumberFormat
import java.util.Locale

/**
 * Logika bisnis kalkulasi tip — dipisahkan dari UI agar mudah diuji
 * (Unit Test JUnit4) secara murni tanpa ketergantungan Android.
 */
object TipCalculator {

    /**
     * Menghitung jumlah tip berdasarkan biaya layanan dan persentase tip.
     *
     * @param amount biaya layanan (double, > 0)
     * @param tipPercent persentase tip (contoh: 0.15 = 15%)
     * @param roundUp true jika tip dibulatkan ke atas ke bilangan bulat,
     *                false jika dibiarkan 2 desimal
     * @return jumlah tip
     */
    fun calculateTip(amount: Double, tipPercent: Double, roundUp: Boolean): Double {
        var tip = amount * tipPercent
        if (roundUp) {
            tip = kotlin.math.ceil(tip)
        }
        return tip.toBigDecimal().setScale(2, RoundingMode.HALF_UP).toDouble()
    }

    /**
     * Memformat jumlah tip ke dalam mata uang Rupiah (contoh: Rp6,60).
     */
    fun formatTip(tip: Double, roundUp: Boolean = false): String {
        val finalTip = if (roundUp) kotlin.math.ceil(tip) else tip
        return NumberFormat.getCurrencyInstance(Locale("id", "ID"))
            .format(finalTip.toBigDecimal().setScale(2, RoundingMode.HALF_UP).toDouble())
    }
}
