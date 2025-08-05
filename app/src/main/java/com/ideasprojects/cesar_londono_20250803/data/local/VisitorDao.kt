package com.ideasprojects.cesar_londono_20250803.data.local

import android.annotation.SuppressLint
import android.content.ContentValues
import android.content.Context
import com.ideasprojects.cesar_londono_20250803.data.model.Visitor

class VisitorDao(context: Context) {

    private val dbHelper = DatabaseHelper(context)

    fun addVisitor(visitor: Visitor) {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put(DatabaseHelper.KEY_VISITOR_RUT, visitor.rut)
            put(DatabaseHelper.KEY_VISITOR_NAME, visitor.name)
            put(DatabaseHelper.KEY_VISITOR_LAST_NAME, visitor.lastName)
            put(DatabaseHelper.KEY_VISITOR_BUILDING_ID, visitor.buildingId)
            put(DatabaseHelper.KEY_VISITOR_ENTRY_DATE, visitor.entryDate)
            put(DatabaseHelper.KEY_VISITOR_EXIT_DATE, visitor.exitDate)
        }
        db.insert(DatabaseHelper.TABLE_VISITORS, null, values)
        db.close()
    }

    @SuppressLint("Range")
    fun getAllVisitors(): List<Visitor> {
        val visitors = mutableListOf<Visitor>()
        val db = dbHelper.readableDatabase
        val selectQuery = "SELECT * FROM ${DatabaseHelper.TABLE_VISITORS}"
        val cursor = db.rawQuery(selectQuery, null)

        if (cursor.moveToFirst()) {
            do {
                val visitor = Visitor(
                    id = cursor.getLong(cursor.getColumnIndex(DatabaseHelper.KEY_ID)),
                    rut = cursor.getString(cursor.getColumnIndex(DatabaseHelper.KEY_VISITOR_RUT)),
                    name = cursor.getString(cursor.getColumnIndex(DatabaseHelper.KEY_VISITOR_NAME)),
                    lastName = cursor.getString(cursor.getColumnIndex(DatabaseHelper.KEY_VISITOR_LAST_NAME)),
                    buildingId = cursor.getLong(cursor.getColumnIndex(DatabaseHelper.KEY_VISITOR_BUILDING_ID)),
                    entryDate = cursor.getString(cursor.getColumnIndex(DatabaseHelper.KEY_VISITOR_ENTRY_DATE)),
                    exitDate = cursor.getString(cursor.getColumnIndex(DatabaseHelper.KEY_VISITOR_EXIT_DATE))
                )
                visitors.add(visitor)
            } while (cursor.moveToNext())
        }

        cursor.close()
        db.close()
        return visitors
    }
}
