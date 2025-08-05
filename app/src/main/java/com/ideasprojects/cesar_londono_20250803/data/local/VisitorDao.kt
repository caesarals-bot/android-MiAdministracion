package com.ideasprojects.cesar_londono_20250803.data.local

import android.annotation.SuppressLint
import android.content.ContentValues
import android.content.Context
import com.ideasprojects.cesar_londono_20250803.data.model.Visitor

class VisitorDao(context: Context) {

    private val dbHelper = DatabaseHelper(context)

    fun addVisitor(visitor: Visitor): Long {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put(DatabaseHelper.KEY_VISITOR_RUT, visitor.rut)
            put(DatabaseHelper.KEY_VISITOR_NAME, visitor.name)
            put(DatabaseHelper.KEY_VISITOR_LAST_NAME, visitor.lastName)
            put(DatabaseHelper.KEY_VISITOR_BUILDING_ID, visitor.buildingId)
            put(DatabaseHelper.KEY_VISITOR_DEPARTMENT, visitor.department)
            put(DatabaseHelper.KEY_VISITOR_ENTRY_DATE, visitor.entryDate)
            put(DatabaseHelper.KEY_VISITOR_EXIT_DATE, visitor.exitDate)
        }
        val id = db.insert(DatabaseHelper.TABLE_VISITORS, null, values)
        db.close()
        return id
    }

    @SuppressLint("Range")
    fun getAllVisitors(): List<Visitor> {
        val visitors = mutableListOf<Visitor>()
        val db = dbHelper.readableDatabase
        val cursor = db.query(
            DatabaseHelper.TABLE_VISITORS,
            arrayOf(
                DatabaseHelper.KEY_ID,
                DatabaseHelper.KEY_VISITOR_RUT,
                DatabaseHelper.KEY_VISITOR_NAME,
                DatabaseHelper.KEY_VISITOR_LAST_NAME,
                DatabaseHelper.KEY_VISITOR_BUILDING_ID,
                DatabaseHelper.KEY_VISITOR_DEPARTMENT,
                DatabaseHelper.KEY_VISITOR_ENTRY_DATE,
                DatabaseHelper.KEY_VISITOR_EXIT_DATE
            ),
            null, null, null, null, null
        )

        if (cursor.moveToFirst()) {
            do {
                val visitor = Visitor(
                    id = cursor.getLong(cursor.getColumnIndexOrThrow(DatabaseHelper.KEY_ID)),
                    rut = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.KEY_VISITOR_RUT)),
                    name = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.KEY_VISITOR_NAME)),
                    lastName = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.KEY_VISITOR_LAST_NAME)),
                    buildingId = cursor.getLong(cursor.getColumnIndexOrThrow(DatabaseHelper.KEY_VISITOR_BUILDING_ID)),
                    department = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.KEY_VISITOR_DEPARTMENT)),
                    entryDate = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.KEY_VISITOR_ENTRY_DATE)),
                    exitDate = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.KEY_VISITOR_EXIT_DATE))
                )
                visitors.add(visitor)
            } while (cursor.moveToNext())
        }
        cursor.close()
        db.close()
        return visitors
    }

    fun updateVisitorExitDate(visitorId: Long, exitDate: String) {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put(DatabaseHelper.KEY_VISITOR_EXIT_DATE, exitDate)
        }
        db.update(
            DatabaseHelper.TABLE_VISITORS,
            values,
            "${DatabaseHelper.KEY_ID} = ?",
            arrayOf(visitorId.toString())
        )
        db.close()
    }

    fun updateVisitorExitDateManual(visitorId: Long, exitDate: String) {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put(DatabaseHelper.KEY_VISITOR_EXIT_DATE, exitDate)
        }
        db.update(
            DatabaseHelper.TABLE_VISITORS,
            values,
            "${DatabaseHelper.KEY_ID} = ?",
            arrayOf(visitorId.toString())
        )
        db.close()
    }
}
