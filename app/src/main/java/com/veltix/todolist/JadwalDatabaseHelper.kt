
package com.veltix.todolist

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

// Model data jadwal kuliah
data class JadwalKuliah(
    val id: Int,
    val hari: String,
    val mataKuliah: String,
    val jam: String,
    val kelas: String,
    val dosen: String,
    val keterangan: String
)

// Pengelola database jadwal kuliah
class JadwalDatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, "jadwal_kuliah.db", null, 1) {

    // Membuat tabel jadwal
    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            """
            CREATE TABLE jadwal (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                hari TEXT NOT NULL,
                mata_kuliah TEXT NOT NULL,
                jam TEXT NOT NULL,
                kelas TEXT NOT NULL,
                dosen TEXT NOT NULL,
                keterangan TEXT
            )
            """.trimIndent()
        )
    }

    override fun onUpgrade(
        db: SQLiteDatabase,
        oldVersion: Int,
        newVersion: Int
    ) {
        // Tidak menghapus data jadwal yang sudah tersimpan.
    }

    // Menyimpan jadwal kuliah
    fun simpanJadwal(
        hari: String,
        mataKuliah: String,
        jam: String,
        kelas: String,
        dosen: String,
        keterangan: String
    ): Long {

        val values = ContentValues().apply {
            put("hari", hari)
            put("mata_kuliah", mataKuliah)
            put("jam", jam)
            put("kelas", kelas)
            put("dosen", dosen)
            put("keterangan", keterangan)
        }

        return writableDatabase.insert("jadwal", null, values)
    }

    // Mengambil jadwal berdasarkan hari
    fun ambilJadwal(hari: String): List<JadwalKuliah> {

        val daftar = mutableListOf<JadwalKuliah>()

        val cursor = readableDatabase.query(
            "jadwal",
            null,
            "hari = ?",
            arrayOf(hari),
            null,
            null,
            "jam ASC"
        )

        cursor.use {
            while (it.moveToNext()) {
                daftar.add(
                    JadwalKuliah(
                        id = it.getInt(
                            it.getColumnIndexOrThrow("id")
                        ),
                        hari = it.getString(
                            it.getColumnIndexOrThrow("hari")
                        ),
                        mataKuliah = it.getString(
                            it.getColumnIndexOrThrow("mata_kuliah")
                        ),
                        jam = it.getString(
                            it.getColumnIndexOrThrow("jam")
                        ),
                        kelas = it.getString(
                            it.getColumnIndexOrThrow("kelas")
                        ),
                        dosen = it.getString(
                            it.getColumnIndexOrThrow("dosen")
                        ),
                        keterangan = it.getString(
                            it.getColumnIndexOrThrow("keterangan")
                        ) ?: ""
                    )
                )
            }
        }

        return daftar
    }

    // Mengambil semua jadwal dari Senin sampai Sabtu
    fun ambilSemuaJadwal(): List<JadwalKuliah> {

        val daftar = mutableListOf<JadwalKuliah>()

        val cursor = readableDatabase.query(
            "jadwal",
            null,
            null,
            null,
            null,
            null,
            """
            CASE hari
                WHEN 'Senin' THEN 1
                WHEN 'Selasa' THEN 2
                WHEN 'Rabu' THEN 3
                WHEN 'Kamis' THEN 4
                WHEN 'Jumat' THEN 5
                WHEN 'Sabtu' THEN 6
                ELSE 7
            END ASC, jam ASC
            """.trimIndent()
        )

        cursor.use {
            while (it.moveToNext()) {
                daftar.add(
                    JadwalKuliah(
                        id = it.getInt(
                            it.getColumnIndexOrThrow("id")
                        ),
                        hari = it.getString(
                            it.getColumnIndexOrThrow("hari")
                        ),
                        mataKuliah = it.getString(
                            it.getColumnIndexOrThrow("mata_kuliah")
                        ),
                        jam = it.getString(
                            it.getColumnIndexOrThrow("jam")
                        ),
                        kelas = it.getString(
                            it.getColumnIndexOrThrow("kelas")
                        ),
                        dosen = it.getString(
                            it.getColumnIndexOrThrow("dosen")
                        ),
                        keterangan = it.getString(
                            it.getColumnIndexOrThrow("keterangan")
                        ) ?: ""
                    )
                )
            }
        }

        return daftar
    }

    // Menghapus jadwal berdasarkan ID
    fun hapusJadwal(id: Int): Int {

        return writableDatabase.delete(
            "jadwal",
            "id = ?",
            arrayOf(id.toString())
        )
    }
}
