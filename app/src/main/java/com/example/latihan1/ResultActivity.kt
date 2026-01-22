package com.example.latihan1

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ResultActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        val tvHasil = findViewById<TextView>(R.id.tvHasil)


        val bundle = intent.extras

        val nama = bundle?.getString("NAMA")
        val prodi = bundle?.getString("PRODI")
        val jenjang = bundle?.getString("JENJANG")
        val beasiswaStatus = if (bundle?.getBoolean("BEASISWA") == true) "Dapat Beasiswa" else "Tidak Dapat"


        tvHasil.text = """
            Nama    : $nama
            Prodi   : $prodi
            Jenjang : $jenjang
            Status  : $beasiswaStatus
        """.trimIndent()
    }
}