package com.ideasprojects.cesar_londono_20250803.utils

import android.content.Context
import android.content.Intent
import com.ideasprojects.cesar_londono_20250803.data.model.Building
import com.ideasprojects.cesar_londono_20250803.data.model.Visitor

object VisitorExportUtils {
    
    /**
     * Genera un CSV con la lista de visitantes
     */
    fun generateVisitorsCsv(visitors: List<Visitor>, buildings: List<Building>): String {
        val header = "RUT,Nombre,Apellido,Edificio,Departamento,Fecha Entrada,Fecha Salida,Estado\n"
        
        val rows = visitors.joinToString("\n") { visitor ->
            val building = buildings.find { it.id == visitor.buildingId }
            val buildingName = building?.name ?: "Edificio desconocido"
            val exitDate = visitor.exitDate ?: "En visita"
            val status = if (visitor.exitDate != null) "Salió" else "En visita"
            
            "${visitor.rut},${visitor.name},${visitor.lastName},$buildingName,${visitor.department},${visitor.entryDate},$exitDate,$status"
        }
        
        return header + rows
    }
    
    /**
     * Genera un reporte de texto legible
     */
    fun generateVisitorsTextReport(visitors: List<Visitor>, buildings: List<Building>): String {
        val report = StringBuilder()
        report.append("=== REPORTE DE VISITANTES ===\n")
        report.append("Generado: ${java.text.SimpleDateFormat("yyyy-MM-dd HH:mm", java.util.Locale.getDefault()).format(java.util.Date())}\n")
        report.append("Total visitantes: ${visitors.size}\n\n")
        
        visitors.forEachIndexed { index, visitor ->
            val building = buildings.find { it.id == visitor.buildingId }
            val buildingName = building?.name ?: "Edificio desconocido"
            
            report.append("${index + 1}. ${visitor.name} ${visitor.lastName}\n")
            report.append("   RUT: ${visitor.rut}\n")
            report.append("   Edificio: $buildingName\n")
            report.append("   Departamento: ${visitor.department}\n")
            report.append("   Entrada: ${visitor.entryDate}\n")
            
            if (visitor.exitDate != null) {
                report.append("   Salida: ${visitor.exitDate}\n")
                report.append("   Estado: Salió\n")
            } else {
                report.append("   Estado: En visita\n")
            }
            report.append("\n")
        }
        
        return report.toString()
    }
    
    /**
     * Comparte datos usando Intent de Android
     */
    fun shareVisitorsData(context: Context, content: String, title: String = "Lista de Visitantes") {
        val shareIntent = Intent().apply {
            action = Intent.ACTION_SEND
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, content)
            putExtra(Intent.EXTRA_SUBJECT, title)
        }
        
        val chooser = Intent.createChooser(shareIntent, "Compartir visitantes con...")
        context.startActivity(chooser)
    }
    
    /**
     * Filtra visitantes por edificio
     */
    fun filterVisitorsByBuilding(visitors: List<Visitor>, buildingId: Long): List<Visitor> {
        return visitors.filter { it.buildingId == buildingId }
    }
    
    /**
     * Filtra visitantes activos (sin fecha de salida)
     */
    fun filterActiveVisitors(visitors: List<Visitor>): List<Visitor> {
        return visitors.filter { it.exitDate == null }
    }
    
    /**
     * Filtra visitantes que ya salieron
     */
    fun filterExitedVisitors(visitors: List<Visitor>): List<Visitor> {
        return visitors.filter { it.exitDate != null }
    }
    
    /**
     * Comparte datos específicos de un edificio
     */
    fun shareBuildingData(context: Context, building: Building, visitors: List<Visitor>) {
        val report = StringBuilder()
        report.append("=== REPORTE DE EDIFICIO ===\n")
        report.append("Edificio: ${building.name}\n")
        report.append("Dirección: ${building.address}\n")
        report.append("Generado: ${java.text.SimpleDateFormat("yyyy-MM-dd HH:mm", java.util.Locale.getDefault()).format(java.util.Date())}\n")
        report.append("Total visitantes: ${visitors.size}\n")
        
        val activeVisitors = visitors.filter { it.exitDate == null }
        val exitedVisitors = visitors.filter { it.exitDate != null }
        
        report.append("Visitantes activos: ${activeVisitors.size}\n")
        report.append("Visitantes que salieron: ${exitedVisitors.size}\n\n")
        
        if (activeVisitors.isNotEmpty()) {
            report.append("--- VISITANTES ACTIVOS ---\n")
            activeVisitors.forEachIndexed { index, visitor ->
                report.append("${index + 1}. ${visitor.name} ${visitor.lastName}\n")
                report.append("   RUT: ${visitor.rut}\n")
                report.append("   Departamento: ${visitor.department}\n")
                report.append("   Entrada: ${visitor.entryDate}\n\n")
            }
        }
        
        if (exitedVisitors.isNotEmpty()) {
            report.append("--- VISITANTES QUE SALIERON ---\n")
            exitedVisitors.forEachIndexed { index, visitor ->
                report.append("${index + 1}. ${visitor.name} ${visitor.lastName}\n")
                report.append("   RUT: ${visitor.rut}\n")
                report.append("   Departamento: ${visitor.department}\n")
                report.append("   Entrada: ${visitor.entryDate}\n")
                report.append("   Salida: ${visitor.exitDate}\n\n")
            }
        }
        
        shareVisitorsData(context, report.toString(), "Reporte ${building.name}")
    }
}
