package com.ideasprojects.cesar_londono_20250803.data.local

import android.annotation.SuppressLint
import android.content.ContentValues
import android.content.Context
import com.ideasprojects.cesar_londono_20250803.data.model.Building

class BuildingDao(context: Context) {

    private val dbHelper = DatabaseHelper(context)

    fun addBuilding(building: Building) {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put(DatabaseHelper.KEY_BUILDING_NAME, building.name)
            put(DatabaseHelper.KEY_BUILDING_ADDRESS, building.address)
        }
        db.insert(DatabaseHelper.TABLE_BUILDINGS, null, values)
        db.close()
    }

    @SuppressLint("Range")
    fun getAllBuildings(): List<Building> {
        val buildings = mutableListOf<Building>()
        val db = dbHelper.readableDatabase
        val selectQuery = "SELECT * FROM ${DatabaseHelper.TABLE_BUILDINGS}"
        val cursor = db.rawQuery(selectQuery, null)

        if (cursor.moveToFirst()) {
            do {
                val building = Building(
                    id = cursor.getLong(cursor.getColumnIndex(DatabaseHelper.KEY_ID)),
                    name = cursor.getString(cursor.getColumnIndex(DatabaseHelper.KEY_BUILDING_NAME)),
                    address = cursor.getString(cursor.getColumnIndex(DatabaseHelper.KEY_BUILDING_ADDRESS))
                )
                buildings.add(building)
            } while (cursor.moveToNext())
        }

        cursor.close()
        db.close()
        return buildings
    }
}
