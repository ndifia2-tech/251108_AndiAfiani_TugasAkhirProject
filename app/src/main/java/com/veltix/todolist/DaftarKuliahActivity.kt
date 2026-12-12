
package com.veltix.todolist

import android.app.AlertDialog
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class DaftarKuliahActivity : AppCompatActivity() {

    private lateinit var dbHelper: JadwalDatabaseHelper
    private lateinit var containerJadwal: LinearLayout
    private lateinit var txtJudulHari: TextView
    private lateinit var btnTambahKuliah: Button
    private lateinit var btnKembaliUtama: Button

    private var hari: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_daftar_kuliah)

        dbHelper = JadwalDatabaseHelper(this)

        // Menghubungkan komponen XML
        containerJadwal = findViewById(R.id.containerJadwal)
        txtJudulHari = findViewById(R.id.txtJudulHari)
        btnTambahKuliah = findViewById(R.id.btnTambahKuliah)
        btnKembaliUtama = findViewById(R.id.btnKembaliUtama)

        // Mengambil nama hari
        hari = intent.getStringExtra("HARI") ?: ""

        txtJudulHari.text = "Jadwal Kuliah Hari $hari"

        // Tombol tambah kuliah
        btnTambahKuliah.setOnClickListener {
            val intent = Intent(this, KuliahActivity::class.java)
            intent.putExtra("HARI", hari)
            startActivity(intent)
        }

        // Tombol kembali ke halaman utama
        btnKembaliUtama.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or
                    Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
            finish()
        }

        tampilkanJadwal()
    }

    override fun onResume() {
        super.onResume()

        if (::containerJadwal.isInitialized) {
            tampilkanJadwal()
        }
    }

    // Menampilkan daftar jadwal kuliah
    private fun tampilkanJadwal() {

        containerJadwal.removeAllViews()

        val daftar = dbHelper.ambilJadwal(hari)

        if (daftar.isEmpty()) {
            val kosong = TextView(this).apply {
                text = "Belum ada jadwal kuliah hari $hari."
                textSize = 16f
                setTextColor(Color.DKGRAY)
                setPadding(12, 20, 12, 20)
            }

            containerJadwal.addView(kosong)
            return
        }

        daftar.forEach { jadwal ->

            // Membuat kartu jadwal
            val kartu = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(16, 16, 16, 16)

                background = GradientDrawable().apply {
                    setColor(Color.WHITE)
                    cornerRadius = 16f
                    setStroke(1, Color.LTGRAY)
                }
            }

            // Informasi jadwal
            val teks = TextView(this).apply {
                text = """
                    Mata Kuliah: ${jadwal.mataKuliah}
                    Hari: ${jadwal.hari}
                    Jam: ${jadwal.jam}
                    Kelas: ${jadwal.kelas}
                    Dosen: ${jadwal.dosen}
                    Keterangan: ${jadwal.keterangan.ifEmpty { "-" }}
                """.trimIndent()

                textSize = 16f
                setTextColor(Color.BLACK)
                setLineSpacing(6f, 1f)
            }

            kartu.addView(teks)

            // Tombol hapus jadwal
            val btnHapus = Button(this).apply {
                text = "Hapus"
                setTextColor(Color.WHITE)
                setBackgroundColor(Color.RED)

                setOnClickListener {
                    konfirmasiHapus(jadwal.id, jadwal.mataKuliah)
                }
            }

            kartu.addView(btnHapus)

            // Jarak antar kartu
            val parameter = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                setMargins(0, 8, 0, 16)
            }

            containerJadwal.addView(kartu, parameter)
        }
    }

    // Konfirmasi sebelum menghapus jadwal
    private fun konfirmasiHapus(id: Int, nama: String) {

        AlertDialog.Builder(this)
            .setTitle("Hapus Jadwal")
            .setMessage("Apakah Anda yakin ingin menghapus jadwal $nama?")
            .setPositiveButton("Ya") { _, _ ->

                val hasil = dbHelper.hapusJadwal(id)

                if (hasil > 0) {
                    Toast.makeText(
                        this,
                        "Jadwal berhasil dihapus",
                        Toast.LENGTH_SHORT
                    ).show()

                    tampilkanJadwal()
                } else {
                    Toast.makeText(
                        this,
                        "Jadwal gagal dihapus",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
            .setNegativeButton("Batal", null)
            .show()
    }

    override fun onDestroy() {
        dbHelper.close()
        super.onDestroy()
    }
}
