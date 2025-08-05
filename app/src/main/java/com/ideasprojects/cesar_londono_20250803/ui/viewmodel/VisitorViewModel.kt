package com.ideasprojects.cesar_londono_20250803.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.ideasprojects.cesar_londono_20250803.data.local.VisitorDao
import com.ideasprojects.cesar_londono_20250803.data.model.Visitor
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class VisitorViewModel(application: Application) : AndroidViewModel(application) {

    private val visitorDao = VisitorDao(application)

    private val _visitors = MutableStateFlow<List<Visitor>>(emptyList())
    val visitors: StateFlow<List<Visitor>> = _visitors

    fun loadVisitors() {
        viewModelScope.launch {
            _visitors.value = visitorDao.getAllVisitors()
        }
    }

    fun addVisitor(visitor: Visitor) {
        viewModelScope.launch {
            visitorDao.addVisitor(visitor)
            loadVisitors() // Refresh the list
        }
    }

    fun markVisitorExit(visitorId: Long) {
        viewModelScope.launch {
            val currentDateTime = SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault()).format(Date())
            visitorDao.updateVisitorExitDate(visitorId, currentDateTime)
            loadVisitors() // Refresh the list
        }
    }

    fun updateVisitorExitTimeManual(visitorId: Long, exitDateTime: String) {
        viewModelScope.launch {
            visitorDao.updateVisitorExitDateManual(visitorId, exitDateTime)
            loadVisitors() // Refresh the list
        }
    }
}
