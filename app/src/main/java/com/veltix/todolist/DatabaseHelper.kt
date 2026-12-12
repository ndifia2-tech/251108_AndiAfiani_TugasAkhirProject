package com.veltix.todolist

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "todolist.db"
        private const val DATABASE_VERSION = 1

        const val TABLE_SCHEDULE = "schedules"

        const val COL_ID = "id"
        const val COL_TYPE = "type"
        const val COL_TITLE = "title"
        const val COL_DAY = "day"
        const val COL_DATE = "date"
        const val COL_START = "start_time"
        const val COL_END = "end_time"
        const val COL_LOCATION = "location"
        const val COL_NOTES = "notes"
        const val COL_RECURRING = "is_recurring"

        const val TYPE_MEETING = "Meeting"
        const val TYPE_CLASS = "Kuliah"
    }

    // Membuat tabel database
    override fun onCreate(db: SQLiteDatabase) {

        val createTable = """
            CREATE TABLE $TABLE_SCHEDULE (
                $COL_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COL_TYPE TEXT NOT NULL,
                $COL_TITLE TEXT NOT NULL,
                $COL_DAY TEXT NOT NULL,
                $COL_DATE TEXT,
                $COL_START TEXT NOT NULL,
                $COL_END TEXT,
                $COL_LOCATION TEXT,
                $COL_NOTES TEXT,
                $COL_RECURRING INTEGER DEFAULT 0
            )
        """.trimIndent()

        db.execSQL(createTable)
    }

    // Tidak menghapus data lama saat ini.
    // Tambahkan proses migrasi jika struktur tabel berubah.
    override fun onUpgrade(
        db: SQLiteDatabase,
        oldVersion: Int,
        newVersion: Int
    ) {
        // Belum ada perubahan struktur database.
    }

    // =====================================
    // 1. MENYIMPAN DATA MEETING
    // =====================================

    fun insertMeeting(
        title: String,
        day: String,
        date: String,
        startTime: String,
        endTime: String,
        location: String,
        notes: String
    ): Long {

        val values = ContentValues().apply {
            put(COL_TYPE, TYPE_MEETING)
            put(COL_TITLE, title)
            put(COL_DAY, day)
            put(COL_DATE, date)
            put(COL_START, startTime)
            put(COL_END, endTime)
            put(COL_LOCATION, location)
            put(COL_NOTES, notes)
            put(COL_RECURRING, 0)
        }

        return writableDatabase.insert(
            TABLE_SCHEDULE,
            null,
            values
        )
    }

    // =====================================
    // 2. MENYIMPAN JADWAL KULIAH
    // =====================================

    fun insertClass(
        title: String,
        day: String,
        startTime: String,
        endTime: String,
        room: String,
        notes: String
    ): Long {

        val values = ContentValues().apply {
            put(COL_TYPE, TYPE_CLASS)
            put(COL_TITLE, title)
            put(COL_DAY, day)
            putNull(COL_DATE)
            put(COL_START, startTime)
            put(COL_END, endTime)
            put(COL_LOCATION, room)
            put(COL_NOTES, notes)
            put(COL_RECURRING, 1)
        }

        return writableDatabase.insert(
            TABLE_SCHEDULE,
            null,
            values
        )
    }

    // =====================================
    // 3. MENAMPILKAN DATA MEETING / KULIAH
    // =====================================

    fun getSchedules(type: String): Cursor {

        return readableDatabase.query(
            TABLE_SCHEDULE,
            null,
            "$COL_TYPE = ?",
            arrayOf(type),
            null,
            null,
            "$COL_DAY ASC, $COL_START ASC"
        )
    }

    // =====================================
    // 4. MENGAMBIL DATA BERDASARKAN ID
    // =====================================

    fun getScheduleById(id: Int): Cursor {

        return readableDatabase.query(
            TABLE_SCHEDULE,
            null,
            "$COL_ID = ?",
            arrayOf(id.toString()),
            null,
            null,
            null
        )
    }

    // =====================================
    // 5. MEMPERBARUI DATA MEETING / KULIAH
    // =====================================

    fun updateSchedule(
        id: Int,
        type: String,
        title: String,
        day: String,
        date: String?,
        startTime: String,
        endTime: String,
        location: String,
        notes: String,
        recurring: Int
    ): Int {

        val values = ContentValues().apply {
            put(COL_TYPE, type)
            put(COL_TITLE, title)
            put(COL_DAY, day)

            if (date == null) {
                putNull(COL_DATE)
            } else {
                put(COL_DATE, date)
            }

            put(COL_START, startTime)
            put(COL_END, endTime)
            put(COL_LOCATION, location)
            put(COL_NOTES, notes)
            put(COL_RECURRING, recurring)
        }

        return writableDatabase.update(
            TABLE_SCHEDULE,
            values,
            "$COL_ID = ?",
            arrayOf(id.toString())
        )
    }

    // =====================================
    // 6. MENGHAPUS DATA MEETING / KULIAH
    // =====================================

    fun deleteSchedule(id: Int): Int {

        return writableDatabase.delete(
            TABLE_SCHEDULE,
            "$COL_ID = ?",
            arrayOf(id.toString())
        )
    }

    // =====================================
    // 7. MENGHAPUS DATA BERDASARKAN JENIS
    // =====================================

    fun deleteSchedulesByType(type: String): Int {

        return writableDatabase.delete(
            TABLE_SCHEDULE,
            "$COL_TYPE = ?",
            arrayOf(type)
        )
    }
}
