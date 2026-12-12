
package com.veltix.todolist

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class TambahKegiatanActivity : AppCompatActivity() {

    private lateinit var spHari: Spinner
    private lateinit var etTanggal: EditText
    private lateinit var etBulan: EditText
    private lateinit var etTahun: EditText
    private lateinit var etJam: EditText
    private lateinit var etKeteranganKegiatan: EditText

    private lateinit var btnSimpanKegiatan: Button
    private lateinit var btnDaftarKegiatan: Button

    private lateinit var databaseHelper: KegiatanDatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tambah_kegiatan)

        // Menghubungkan database
        databaseHelper = KegiatanDatabaseHelper(this)

        // Menghubungkan komponen XML
        spHari = findViewById(R.id.spHari)
        etTanggal = findViewById(R.id.etTanggal)
        etBulan = findViewById(R.id.etBulan)
        etTahun = findViewById(R.id.etTahun)
        etJam = findViewById(R.id.etJam)
        etKeteranganKegiatan =
            findViewById(R.id.etKeteranganKegiatan)

        btnSimpanKegiatan =
            findViewById(R.id.btnSimpanKegiatan)

        btnDaftarKegiatan =
            findViewById(R.id.btnDaftarKegiatan)

        // Daftar pilihan hari
        val daftarHari = arrayOf(
            "Senin",
            "Selasa",
            "Rabu",
            "Kamis",
            "Jumat",
            "Sabtu",
            "Minggu"
        )

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            daftarHari
        )

        adapter.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        )

        spHari.adapter = adapter

        // Tombol Simpan Kegiatan
        btnSimpanKegiatan.setOnClickListener {
            simpanKegiatan()
        }

        // Tombol Daftar Kegiatan Tersimpan
        btnDaftarKegiatan.setOnClickListener {
            val intent = Intent(
                this,
                DaftarKegiatanActivity::class.java
            )
            startActivity(intent)
        }
    }

    // Fungsi menyimpan kegiatan
    private fun simpanKegiatan() {

        val hari = spHari.selectedItem.toString()
        val tanggal = etTanggal.text.toString().trim()
        val bulan = etBulan.text.toString().trim()
        val tahun = etTahun.text.toString().trim()
        val jam = etJam.text.toString().trim()
        val keterangan =
            etKeteranganKegiatan.text.toString().trim()

        // Validasi data
        if (
            tanggal.isEmpty() ||
            bulan.isEmpty() ||
            tahun.isEmpty() ||
            jam.isEmpty() ||
            keterangan.isEmpty()
        ) {
            Toast.makeText(
                this,
                "Mohon lengkapi semua data",
                Toast.LENGTH_SHORT
            ).show()

            return
        }

        // Menyimpan data ke SQLite
        val berhasil = databaseHelper.simpanKegiatan(
            hari,
            tanggal,
            bulan,
            tahun,
            jam,
            keterangan
        )

        if (berhasil) {

            Toast.makeText(
                this,
                "Kegiatan berhasil disimpan",
                Toast.LENGTH_SHORT
            ).show()

            // Membuka halaman daftar kegiatan
            val intent = Intent(
                this,
                DaftarKegiatanActivity::class.java
            )

            startActivity(intent)
            finish()

        } else {

            Toast.makeText(
                this,
                "Gagal menyimpan kegiatan",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}
