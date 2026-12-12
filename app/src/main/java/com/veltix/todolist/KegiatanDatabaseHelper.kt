
package com.veltix.todolist

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

// Model data kegiatan
data class KegiatanItem(
    val id: Int,
    val hari: String,
    val tanggal: String,
    val bulan: String,
    val tahun: String,
    val jam: String,
    val keterangan: String
)

class KegiatanDatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, "kegiatan.db", null, 1) {

    companion object {
        private const val TABLE_KEGIATAN = "kegiatan"
    }

    // Membuat tabel database
    override fun onCreate(db: SQLiteDatabase) {
        val createTable = """
            CREATE TABLE $TABLE_KEGIATAN (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                hari TEXT NOT NULL,
                tanggal TEXT NOT NULL,
                bulan TEXT NOT NULL,
                tahun TEXT NOT NULL,
                jam TEXT NOT NULL,
                keterangan TEXT NOT NULL
            )
        """.trimIndent()

        db.execSQL(createTable)
    }

    override fun onUpgrade(
        db: SQLiteDatabase,
        oldVersion: Int,
        newVersion: Int
    ) {
        // Tidak menghapus data yang sudah tersimpan.
    }

    // Menyimpan kegiatan
    fun simpanKegiatan(
        hari: String,
        tanggal: String,
        bulan: String,
        tahun: String,
        jam: String,
        keterangan: String
    ): Boolean {

        val db = writableDatabase

        val values = ContentValues().apply {
            put("hari", hari)
            put("tanggal", tanggal)
            put("bulan", bulan)
            put("tahun", tahun)
            put("jam", jam)
            put("keterangan", keterangan)
        }

        val hasil = db.insert(
            TABLE_KEGIATAN,
            null,
            values
        )

        return hasil != -1L
    }

    // Mengambil semua data kegiatan
    fun ambilSemuaKegiatan(): List<KegiatanItem> {

        val daftarKegiatan = mutableListOf<KegiatanItem>()

        val db = readableDatabase

        val cursor = db.rawQuery(
            """
            SELECT id, hari, tanggal, bulan, tahun, jam, keterangan
            FROM $TABLE_KEGIATAN
            ORDER BY id DESC
            """.trimIndent(),
            null
        )

        cursor.use {
            while (it.moveToNext()) {

                val kegiatan = KegiatanItem(
                    id = it.getInt(0),
                    hari = it.getString(1),
                    tanggal = it.getString(2),
                    bulan = it.getString(3),
                    tahun = it.getString(4),
                    jam = it.getString(5),
                    keterangan = it.getString(6)
                )

                daftarKegiatan.add(kegiatan)
            }
        }

        return daftarKegiatan
    }

    // Menghapus kegiatan berdasarkan ID
    fun hapusKegiatan(id: Int): Boolean {

        val db = writableDatabase

        val hasil = db.delete(
            TABLE_KEGIATAN,
            "id = ?",
            arrayOf(id.toString())
        )

        return hasil > 0
    }
}
