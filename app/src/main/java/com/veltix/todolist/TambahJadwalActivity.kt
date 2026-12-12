
package com.veltix.todolist

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class TambahJadwalActivity : AppCompatActivity() {

    private lateinit var database: JadwalDatabaseHelper
    private lateinit var etMataKuliah: EditText
    private lateinit var etJam: EditText
    private lateinit var etKelas: EditText
    private lateinit var etDosen: EditText
    private lateinit var etKeterangan: EditText

    private var hari = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tambah_jadwal)

        database = JadwalDatabaseHelper(this)

        hari = intent.getStringExtra("HARI") ?: "Senin"

        findViewById<TextView>(R.id.tvHari).text = "Hari: $hari"

        etMataKuliah = findViewById(R.id.etMataKuliah)
        etJam = findViewById(R.id.etJam)
        etKelas = findViewById(R.id.etKelas)
        etDosen = findViewById(R.id.etDosen)
        etKeterangan = findViewById(R.id.etKeterangan)

        findViewById<Button>(R.id.btnSimpanJadwal).setOnClickListener {
            simpanData()
        }
    }

    private fun simpanData() {

        val mataKuliah = etMataKuliah.text.toString().trim()
        val jam = etJam.text.toString().trim()
        val kelas = etKelas.text.toString().trim()
        val dosen = etDosen.text.toString().trim()
        val keterangan = etKeterangan.text.toString().trim()

        if (mataKuliah.isEmpty() ||
            jam.isEmpty() ||
            kelas.isEmpty() ||
            dosen.isEmpty()
        ) {
            Toast.makeText(
                this,
                "Lengkapi Mata Kuliah, Jam, Kelas dan Dosen",
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        val hasil = database.simpanJadwal(
            hari,
            mataKuliah,
            jam,
            kelas,
            dosen,
            keterangan
        )

        if (hasil != -1L) {

            Toast.makeText(
                this,
                "Jadwal berhasil disimpan",
                Toast.LENGTH_SHORT
            ).show()

            val intent = Intent(
                this,
                DaftarKuliahActivity::class.java
            )

            intent.putExtra("HARI", hari)
            startActivity(intent)
            finish()

        } else {

            Toast.makeText(
                this,
                "Jadwal gagal disimpan",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    override fun onDestroy() {
        database.close()
        super.onDestroy()
    }
}
