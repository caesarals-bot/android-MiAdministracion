package com.ideasprojects.cesar_londono_20250803.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.ideasprojects.cesar_londono_20250803.data.local.BuildingDao
import com.ideasprojects.cesar_londono_20250803.data.model.Building
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class BuildingViewModel(application: Application) : AndroidViewModel(application) {

    private val buildingDao = BuildingDao(application)

    private val _buildings = MutableStateFlow<List<Building>>(emptyList())
    val buildings: StateFlow<List<Building>> = _buildings

    init {
        loadBuildings()
    }

    private fun loadBuildings() {
        viewModelScope.launch {
            _buildings.value = buildingDao.getAllBuildings()
        }
    }

    fun addBuilding(name: String, address: String) {
        viewModelScope.launch {
            val newBuilding = Building(name = name, address = address)
            buildingDao.addBuilding(newBuilding)
            loadBuildings() // Refresh the list
        }
    }
}
