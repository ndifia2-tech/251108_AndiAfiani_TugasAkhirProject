
package com.veltix.todolist

import android.content.Intent
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class DaftarKegiatanActivity : AppCompatActivity() {

    private lateinit var layoutDaftarKegiatan: LinearLayout
    private lateinit var btnKembaliUtama: Button
    private lateinit var databaseHelper: KegiatanDatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_daftar_kegiatan)

        databaseHelper = KegiatanDatabaseHelper(this)

        layoutDaftarKegiatan =
            findViewById(R.id.layoutDaftarKegiatan)

        btnKembaliUtama =
            findViewById(R.id.btnKembaliUtama)

        btnKembaliUtama.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            startActivity(intent)
            finish()
        }

        tampilkanKegiatan()
    }

    private fun tampilkanKegiatan() {
        layoutDaftarKegiatan.removeAllViews()

        val daftar = databaseHelper.ambilSemuaKegiatan()

        if (daftar.isEmpty()) {
            val kosong = TextView(this)
            kosong.text = "Belum ada kegiatan tersimpan."
            kosong.textSize = 16f
            kosong.gravity = Gravity.CENTER
            kosong.setPadding(16, 30, 16, 30)

            layoutDaftarKegiatan.addView(kosong)
            return
        }

        for ((index, kegiatan) in daftar.withIndex()) {

            val kartu = LinearLayout(this)
            kartu.orientation = LinearLayout.VERTICAL
            kartu.setPadding(20, 20, 20, 20)
            kartu.setBackgroundColor(
                Color.rgb(235, 242, 255)
            )

            val informasi = TextView(this)

            informasi.text =
                "${index + 1}. KEGIATAN\n\n" +
                        "Hari: ${kegiatan.hari}\n" +
                        "Tanggal: ${kegiatan.tanggal}-${kegiatan.bulan}-${kegiatan.tahun}\n" +
                        "Jam: ${kegiatan.jam}\n" +
                        "Keterangan: ${kegiatan.keterangan}"

            informasi.textSize = 15f
            informasi.setTextColor(Color.BLACK)

            kartu.addView(informasi)

            val btnHapus = Button(this)
            btnHapus.text = "Hapus"
            btnHapus.isAllCaps = false
            btnHapus.setBackgroundTintList(
                android.content.res.ColorStateList.valueOf(
                    Color.rgb(220, 53, 69)
                )
            )

            btnHapus.setTextColor(Color.WHITE)

            btnHapus.setOnClickListener {
                konfirmasiHapus(kegiatan.id)
            }

            kartu.addView(btnHapus)

            val params = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )

            params.setMargins(0, 0, 0, 16)

            layoutDaftarKegiatan.addView(kartu, params)
        }
    }

    private fun konfirmasiHapus(id: Int) {

        AlertDialog.Builder(this)
            .setTitle("Hapus Kegiatan")
            .setMessage(
                "Apakah Anda yakin ingin menghapus kegiatan ini?"
            )
            .setPositiveButton("Ya") { _, _ ->

                val berhasil =
                    databaseHelper.hapusKegiatan(id)

                if (berhasil) {
                    Toast.makeText(
                        this,
                        "Kegiatan berhasil dihapus",
                        Toast.LENGTH_SHORT
                    ).show()

                    tampilkanKegiatan()
                } else {
                    Toast.makeText(
                        this,
                        "Gagal menghapus kegiatan",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
            .setNegativeButton("Tidak", null)
            .show()
    }
}
