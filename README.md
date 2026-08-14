# Tugas 5 — Unit Test & Instrumentation Test (Jetpack Compose)

| | |
|---|---|
| **Nama** | Sadam Husen |
| **NIM** | 452024611109 |
| **Kelas** | TI5A2 |
| **Semester** | 5 |
| **Mata Kuliah** | Pemrograman Perangkat Bergerak (Android) |

## 🧪 Deskripsi Tugas

Mengevaluasi pemahaman tentang **pengujian perangkat lunak** pada aplikasi Android
Jetpack Compose: menerapkan **Unit Test** (logika) dengan **JUnit4** dan
**Instrumentation Test** (UI Test) untuk memastikan komponen antarmuka bekerja
sesuai harapan. Proyek uji: aplikasi **Kalkulator Tip**.

## 📁 Struktur Direktori Pengujian

```
app/src/
├── main/java/com/example/tiptime/
│   ├── MainActivity.kt        # UI Compose (State Hoisting)
│   └── TipCalculator.kt       # Logika bisnis kalkulasi tip (murni, testable)
├── test/java/com/example/tiptime/
│   └── TipCalculatorTest.kt   # ✅ Unit Test (JUnit4) — 7 test
└── androidTest/java/com/example/tiptime/
    └── TipTimeUiTest.kt       # ✅ Instrumentation Test (Compose UI) — 4 test
```

## ✅ Hasil Pengujian

### Unit Test (`./gradlew testDebugUnitTest`) — **7/7 PASS**

| Test | Skenario | Hasil |
|---|---|---|
| `calculateTip_20PercentNoRoundup` | 33.0 × 20% tanpa pembulatan = 6.6 | ✅ |
| `calculateTip_20PercentRoundup` | 33.0 × 20% dibulatkan ke atas = 7.0 | ✅ |
| `calculateTip_10PercentOf100_roundUp` | 100.0 × 10% = 10.0 | ✅ |
| `calculateTip_15PercentOf200` | 200.0 × 15% = 30.0 | ✅ |
| `calculateTip_18PercentOf50_5_roundUp` | 50.5 × 18% = 9.09 → ceil 10.0 | ✅ |
| `calculateTip_18PercentOf50_5_noRoundUp` | 50.5 × 18% = 9.09 | ✅ |
| `formatTip_idID_returnsRupiah` | Format Rupiah 6.6 → "Rp6,60" | ✅ |

### Instrumentation Test (`./gradlew connectedDebugAndroidTest`) — **4/4 PASS**

| Test | Skenario | Hasil |
|---|---|---|
| `calculate_20_percent_tip` | Input 100.00 → 20% → "Jumlah Tip: Rp20,00" | ✅ |
| `empty_input_shows_error_message` | Kosong → pesan error (tidak crash) | ✅ |
| `non_numeric_input_shows_error_message` | Input "abc" → pesan error (tidak crash) | ✅ |
| `round_up_tip_20_percent_of_33_is_7` | 33.0 × 20% + round up → "Rp7,00" | ✅ |

### 💡 Skenario Uji Buatan Sendiri (di luar tutorial Codelab)

> **Skenario: "Pembulatan Tip ke Atas" (Round Up Tip)**
>
> Saya menambahkan fitur *switch* "Bulatkan tip ke atas" pada aplikasi, lalu
> mengujinya: input biaya **33.0** dengan tip **20%** menghasilkan **6.6**.
> Jika switch round-up **ON**, tip dibulatkan ke atas menjadi **7.0**
> (`kotlin.math.ceil`). Test ini memastikan perilaku pembulatan konsisten
> di logika (`TipCalculatorTest.calculateTip_20PercentRoundup`) maupun di UI
> (`TipTimeUiTest.round_up_tip_20_percent_of_33_is_7`).

## 🖼️ Screenshot Hasil Running (emulator silatku_qa)

| Aplikasi berjalan | Hasil perhitungan tip |
|:---:|:---:|
| ![running](screenshots/01-running-app.png) | ![hasil](screenshots/02-running-hasil.png) |

*Report HTML pengujian dapat dilihat di `app/build/reports/` setelah menjalankan
`./gradlew testDebugUnitTest` dan `./gradlew connectedDebugAndroidTest`.*

## 🔧 Cara Menjalankan Pengujian

```bash
./gradlew testDebugUnitTest            # Unit Test (JVM)
./gradlew connectedDebugAndroidTest    # Instrumentation Test (emulator)
./gradlew assembleDebug                # Build APK
```

## 🛠️ Catatan

- Seluruh kode lolos build tanpa error (indikator hijau).
- Logika kalkulasi dipisahkan ke `TipCalculator` (object) agar murni unit-testable.
- Dependencies: `junit:junit:4.13.2`, `androidx.compose.ui:ui-test-junit4`,
  `androidx.test.ext:junit`, `androidx.test.espresso:espresso-core`.
