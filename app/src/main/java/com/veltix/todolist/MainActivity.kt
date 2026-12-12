
package com.veltix.todolist

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var btnTambahKegiatan: Button
    private lateinit var btnJadwalMingguan: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        btnTambahKegiatan = findViewById(R.id.btnTambahKegiatan)
        btnJadwalMingguan = findViewById(R.id.btnJadwalMingguan)

        // Membuka halaman Tambah Kegiatan
        btnTambahKegiatan.setOnClickListener {
            val intent = Intent(
                this,
                TambahKegiatanActivity::class.java
            )
            startActivity(intent)
        }

        // Membuka halaman Jadwal Kuliah Mingguan
        btnJadwalMingguan.setOnClickListener {
            val intent = Intent(
                this,
                JadwalKuliahActivity::class.java
            )
            startActivity(intent)
        }
    }
}
