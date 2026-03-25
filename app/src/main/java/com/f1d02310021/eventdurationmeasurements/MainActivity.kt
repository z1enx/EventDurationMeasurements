package com.f1d02310021.eventdurationmeasurements

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.text.SimpleDateFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val startDateInput: EditText = findViewById(R.id.editTextStartDate)
        val endDateInput: EditText = findViewById(R.id.editTextEndDate)
        val dayBtn: Button = findViewById(R.id.dayBtn)
        val hourBtn: Button = findViewById(R.id.hourBtn)
        val minuteBtn: Button = findViewById(R.id.minuteBtn)
        val secondBtn: Button = findViewById(R.id.secondBtn)
        val output: TextView = findViewById(R.id.output)

        dayBtn.setOnClickListener {
            try {
                val selisihMillis = hitungSelisihMilidetik(startDateInput.text.toString(), endDateInput.text.toString())
                val hasilDay = selisihMillis / (1000 * 60 * 60 * 24)
                output.text = "$hasilDay Days"
            } catch (e: Exception) {
                output.text = "Format salah atau data kosong!"
            }
        }

        hourBtn.setOnClickListener {
            try {
                val selisihMillis = hitungSelisihMilidetik(startDateInput.text.toString(), endDateInput.text.toString())
                val hasilHour = selisihMillis / (1000 * 60 * 60)
                output.text = "$hasilHour Hours"
            } catch (e: Exception) {
                output.text = "Format salah atau data kosong!"
            }
        }

        minuteBtn.setOnClickListener {
            try {
                val selisihMillis = hitungSelisihMilidetik(startDateInput.text.toString(), endDateInput.text.toString())
                val hasilMinute = selisihMillis / (1000 * 60)
                output.text = "$hasilMinute Minutes"
            } catch (e: Exception) {
                output.text = "Format salah atau data kosong!"
            }
        }

        secondBtn.setOnClickListener {
            try {
                val selisihMillis = hitungSelisihMilidetik(startDateInput.text.toString(), endDateInput.text.toString())
                val hasilSecond = selisihMillis / 1000
                output.text = "$hasilSecond Seconds"
            } catch (e: Exception) {
                output.text = "Format salah atau data kosong!"
            }
        }
    }

    private fun hitungSelisihMilidetik(start: String, end: String): Long {
        if (start.isEmpty() || end.isEmpty()) {
            throw IllegalArgumentException("Data tidak boleh kosong")
        }

        val dateFormatting = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())

        val startDate = dateFormatting.parse(start)
        val endDate = dateFormatting.parse(end)

        return if (startDate != null && endDate != null) {
            endDate.time - startDate.time
        } else {
            throw Exception("Gagal membaca tanggal")
        }
    }
}