
package com.veltix.todolist

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class JadwalKuliahActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_jadwal_kuliah)

        val daftarHari = listOf(
            R.id.btnSenin to "Senin",
            R.id.btnSelasa to "Selasa",
            R.id.btnRabu to "Rabu",
            R.id.btnKamis to "Kamis",
            R.id.btnJumat to "Jumat",
            R.id.btnSabtu to "Sabtu"
        )

        daftarHari.forEach { (id, hari) ->
            findViewById<Button>(id).setOnClickListener {
                val intent = Intent(this, KuliahActivity::class.java)
                intent.putExtra("HARI", hari)
                startActivity(intent)
            }
        }

        // Tombol melihat semua jadwal kuliah
        findViewById<Button>(R.id.btnSemuaJadwal)
            .setOnClickListener {
                val intent = Intent(
                    this,
                    SemuaJadwalKuliahActivity::class.java
                )
                startActivity(intent)
            }
    }
}
