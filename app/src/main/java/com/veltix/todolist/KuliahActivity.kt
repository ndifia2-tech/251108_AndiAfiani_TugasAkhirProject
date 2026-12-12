
package com.veltix.todolist

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class KuliahActivity : AppCompatActivity() {

    private lateinit var dbHelper: JadwalDatabaseHelper

    private lateinit var txtHari: TextView
    private lateinit var etNamaKuliah: EditText
    private lateinit var etJam: EditText
    private lateinit var etKelas: EditText
    private lateinit var etDosen: EditText
    private lateinit var etKeterangan: EditText
    private lateinit var btnSimpanKuliah: Button

    private var hari: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_kuliah)

        dbHelper = JadwalDatabaseHelper(this)

        // Mengambil hari dari halaman sebelumnya
        hari = intent.getStringExtra("HARI") ?: ""

        txtHari = findViewById(R.id.txtHari)
        etNamaKuliah = findViewById(R.id.etNamaKuliah)
        etJam = findViewById(R.id.etJam)
        etKelas = findViewById(R.id.etKelas)
        etDosen = findViewById(R.id.etDosen)
        etKeterangan = findViewById(R.id.etKeterangan)
        btnSimpanKuliah = findViewById(R.id.btnSimpanKuliah)

        txtHari.text = hari

        btnSimpanKuliah.setOnClickListener {
            simpanJadwalKuliah()
        }
    }

    private fun simpanJadwalKuliah() {

        val nama = etNamaKuliah.text.toString().trim()
        val jam = etJam.text.toString().trim()
        val kelas = etKelas.text.toString().trim()
        val dosen = etDosen.text.toString().trim()
        val keterangan = etKeterangan.text.toString().trim()

        if (hari.isEmpty() || nama.isEmpty() ||
            jam.isEmpty() || kelas.isEmpty() || dosen.isEmpty()
        ) {
            Toast.makeText(
                this,
                "Mohon lengkapi data jadwal kuliah",
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        val hasil = dbHelper.simpanJadwal(
            hari,
            nama,
            jam,
            kelas,
            dosen,
            keterangan
        )

        if (hasil != -1L) {

            Toast.makeText(
                this,
                "Jadwal kuliah berhasil disimpan",
                Toast.LENGTH_SHORT
            ).show()

            val intent = Intent(this, DaftarKuliahActivity::class.java)
            intent.putExtra("HARI", hari)
            startActivity(intent)

            finish()

        } else {

            Toast.makeText(
                this,
                "Jadwal kuliah gagal disimpan",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    override fun onDestroy() {
        dbHelper.close()
        super.onDestroy()
    }
}
