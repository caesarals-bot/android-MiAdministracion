package com.ideasprojects.cesar_londono_20250803.data.local

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "VisitorManagement.db"
        private const val DATABASE_VERSION = 2 // Incrementamos la versión para migración

        // Table Names
        const val TABLE_BUILDINGS = "buildings"
        const val TABLE_VISITORS = "visitors"

        // Common column names
        const val KEY_ID = "id"

        // BUILDINGS Table - column names
        const val KEY_BUILDING_NAME = "name"
        const val KEY_BUILDING_ADDRESS = "address"

        // VISITORS Table - column names
        const val KEY_VISITOR_RUT = "rut"
        const val KEY_VISITOR_NAME = "name"
        const val KEY_VISITOR_LAST_NAME = "last_name"
        const val KEY_VISITOR_BUILDING_ID = "building_id"
        const val KEY_VISITOR_DEPARTMENT = "department"
        const val KEY_VISITOR_ENTRY_DATE = "entry_date"
        const val KEY_VISITOR_EXIT_DATE = "exit_date"

        // Table Create Statements
        private const val CREATE_TABLE_BUILDINGS = ("CREATE TABLE "
                + TABLE_BUILDINGS + "(" + KEY_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + KEY_BUILDING_NAME + " TEXT," + KEY_BUILDING_ADDRESS + " TEXT)")

        private const val CREATE_TABLE_VISITORS = ("CREATE TABLE "
                + TABLE_VISITORS + "(" + KEY_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + KEY_VISITOR_RUT + " TEXT," + KEY_VISITOR_NAME + " TEXT,"
                + KEY_VISITOR_LAST_NAME + " TEXT," + KEY_VISITOR_BUILDING_ID + " INTEGER,"
                + KEY_VISITOR_DEPARTMENT + " TEXT," + KEY_VISITOR_ENTRY_DATE + " TEXT," + KEY_VISITOR_EXIT_DATE + " TEXT)")
    }

    override fun onCreate(db: SQLiteDatabase?) {
        db?.execSQL(CREATE_TABLE_BUILDINGS)
        db?.execSQL(CREATE_TABLE_VISITORS)
    }

    override fun onUpgrade(db: SQLiteDatabase?, oldVersion: Int, newVersion: Int) {
        when (oldVersion) {
            1 -> {
                // Migración de versión 1 a 2: añadir columna department
                try {
                    db?.execSQL("ALTER TABLE $TABLE_VISITORS ADD COLUMN $KEY_VISITOR_DEPARTMENT TEXT DEFAULT ''")
                } catch (e: Exception) {
                    // Si la columna ya existe, no hacer nada
                    e.printStackTrace()
                }
            }
        }
    }
}
