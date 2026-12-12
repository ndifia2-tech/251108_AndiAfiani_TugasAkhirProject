
package com.veltix.todolist

import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SemuaJadwalKuliahActivity : AppCompatActivity() {

    private lateinit var dbHelper: JadwalDatabaseHelper
    private lateinit var containerSemuaJadwal: LinearLayout
    private lateinit var btnKembaliJadwal: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_semua_jadwal_kuliah)

        dbHelper = JadwalDatabaseHelper(this)

        containerSemuaJadwal =
            findViewById(R.id.containerSemuaJadwal)

        btnKembaliJadwal =
            findViewById(R.id.btnKembaliJadwal)

        btnKembaliJadwal.setOnClickListener {
            finish()
        }

        tampilkanSemuaJadwal()
    }

    private fun tampilkanSemuaJadwal() {

        containerSemuaJadwal.removeAllViews()

        val daftar = dbHelper.ambilSemuaJadwal()

        if (daftar.isEmpty()) {
            val kosong = TextView(this).apply {
                text = "Belum ada jadwal kuliah yang tersimpan."
                textSize = 16f
                setTextColor(Color.DKGRAY)
                setPadding(12, 24, 12, 24)
            }

            containerSemuaJadwal.addView(kosong)
            return
        }

        daftar.forEach { jadwal ->

            val kartu = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(16, 16, 16, 16)

                background = GradientDrawable().apply {
                    setColor(Color.WHITE)
                    cornerRadius = 16f
                    setStroke(1, Color.LTGRAY)
                }
            }

            val teks = TextView(this).apply {
                text = """
                    Hari: ${jadwal.hari}
                    Mata Kuliah: ${jadwal.mataKuliah}
                    Jam: ${jadwal.jam}
                    Kelas: ${jadwal.kelas}
                    Dosen: ${jadwal.dosen}
                """.trimIndent()

                textSize = 16f
                setTextColor(Color.BLACK)
                setLineSpacing(6f, 1f)
            }

            kartu.addView(teks)

            val parameter = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                setMargins(0, 8, 0, 16)
            }

            containerSemuaJadwal.addView(kartu, parameter)
        }
    }

    override fun onResume() {
        super.onResume()

        if (::containerSemuaJadwal.isInitialized) {
            tampilkanSemuaJadwal()
        }
    }

    override fun onDestroy() {
        dbHelper.close()
        super.onDestroy()
    }
}
