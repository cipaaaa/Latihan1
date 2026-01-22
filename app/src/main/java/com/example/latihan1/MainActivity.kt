package com.example.latihan1

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. Inisialisasi Spinner
        val spinner = findViewById<Spinner>(R.id.spProdi)
        val prodiList = arrayOf(
            "Teknik Informatika",
            "Teknik Mesin",
            "Teknik Mekatronika"
        )

        // 2. Setup Adapter Spinner
        spinner.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            prodiList
        )
    }

    // 3. Fungsi kirimBundle (Harus di luar onCreate)
    fun kirimBundle(view: View) {
        val nama = findViewById<EditText>(R.id.etNama).text.toString()
        val prodi = findViewById<Spinner>(R.id.spProdi).selectedItem.toString()
        val rgJenjang = findViewById<RadioGroup>(R.id.rgJenjang)

        // Ambil data RadioButton
        val jenjang = when (rgJenjang.checkedRadioButtonId) {
            R.id.rbD3 -> "D3"
            R.id.rbD4 -> "D4"
            else -> "Tidak dipilih"
        }

        // Ambil data CheckBox
        val beasiswa = findViewById<CheckBox>(R.id.cbBeasiswa).isChecked

        // 4. Proses Bundle dan Intent
        val bundle = Bundle().apply {
            putString("NAMA", nama)
            putString("PRODI", prodi)
            putString("JENJANG", jenjang)
            putBoolean("BEASISWA", beasiswa)
        }

        val intent = Intent(this, ResultActivity::class.java)
        intent.putExtras(bundle)
        startActivity(intent)
    }
}