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

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tiptime.ui.theme.TipTimeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TipTimeTheme {
                TipTimeApp()
            }
        }
    }
}

/** Opsi persentase tip yang dapat dipilih pengguna. */
private val tipOptions = listOf(0.10, 0.15, 0.18, 0.20)

/**
 * State Hoisting: seluruh state aplikasi diangkat ke sini,
 * memisahkan logika bisnis (TipCalculator) dari UI agar mudah diuji.
 */
@Composable
fun TipTimeApp() {
    // State input biaya layanan (String — dipertahankan saat re-composition).
    var amountInput by remember { mutableStateOf("") }
    // State persentase tip yang dipilih.
    var tipPercentage by remember { mutableStateOf(tipOptions[1]) }
    // State hasil tip — null selama belum dihitung.
    var tipResult by remember { mutableStateOf<String?>(null) }
    // State pembulatan tip ke atas (round up).
    var roundUp by remember { mutableStateOf(false) }
    // State pesan validasi input kosong/non-angka.
    var errorMessage by remember { mutableStateOf<String?>(null) }
    val emptyInputMessage = stringResource(R.string.empty_input)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = stringResource(R.string.calculate_tip),
            fontSize = 28.sp,
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        OutlinedTextField(
            value = amountInput,
            onValueChange = {
                amountInput = it
                errorMessage = null
            },
            label = { Text(stringResource(R.string.bill_amount)) },
            placeholder = { Text(stringResource(R.string.bill_hint)) },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            isError = errorMessage != null,
            modifier = Modifier
                .fillMaxWidth()
                .testTag("amountInput")
        )

        if (errorMessage != null) {
            Text(
                text = errorMessage!!,
                color = MaterialTheme.colorScheme.error,
                fontSize = 12.sp,
                modifier = Modifier.padding(top = 4.dp)
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = stringResource(R.string.tip_percentage),
            style = MaterialTheme.typography.titleMedium
        )

        tipOptions.forEachIndexed { index, option ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 2.dp)
            ) {
                RadioButton(
                    selected = tipPercentage == option,
                    onClick = { tipPercentage = option },
                    modifier = Modifier.testTag("tipOption$index")
                )
                Text(
                    text = "${(option * 100).toInt()}%",
                    modifier = Modifier.padding(start = 8.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = stringResource(R.string.round_up_tip),
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.weight(1f)
            )
            androidx.compose.material3.Switch(
                checked = roundUp,
                onCheckedChange = { roundUp = it },
                modifier = Modifier.testTag("roundUpSwitch")
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                // Validasi: input kosong atau non-angka -> tampilkan pesan, jangan crash.
                val amount = amountInput.toDoubleOrNull()
                if (amount == null || amount <= 0.0) {
                    errorMessage = emptyInputMessage
                    tipResult = null
                } else {
                    errorMessage = null
                    // Logika kalkulasi dipanggil dari TipCalculator (unit-testable).
                    val tip = TipCalculator.calculateTip(amount, tipPercentage, roundUp)
                    tipResult = TipCalculator.formatTip(tip)
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = stringResource(R.string.calculate))
        }

        Spacer(modifier = Modifier.height(24.dp))

        tipResult?.let {
            Text(
                text = stringResource(R.string.tip_amount, it),
                style = MaterialTheme.typography.titleLarge
            )
        }
    }
}

@Preview
@Composable
fun TipTimePreview() {
    TipTimeTheme {
        TipTimeApp()
    }
}
