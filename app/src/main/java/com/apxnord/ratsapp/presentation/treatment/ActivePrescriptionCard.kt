package com.apxnord.ratsapp.presentation.treatment

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.apxnord.ratsapp.domain.model.TreatmentPrescription
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun ActivePrescriptionCard(
    prescription: TreatmentPrescription,
    onEdit: () -> Unit,
    onStop: () -> Unit,
    onDelete: () -> Unit
) {
    val isFinished = prescription.endDate < System.currentTimeMillis()

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = if (isFinished)
                MaterialTheme.colorScheme.surfaceVariant
            else MaterialTheme.colorScheme.primaryContainer
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        prescription.medicationName,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        prescription.dosage,
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                Row {
                    IconButton(onClick = onEdit) {
                        Icon(Icons.Default.Edit, contentDescription = "Редактировать")
                    }
                    IconButton(onClick = if (isFinished) onDelete else onStop) {
                        Icon(
                            if (isFinished) Icons.Default.Delete else Icons.Default.Stop,
                            contentDescription = if (isFinished) "Удалить" else "Остановить"
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Даты
            Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                Text(
                    "Начало: ${formatDate(prescription.startDate)}",
                    style = MaterialTheme.typography.bodySmall
                )
                Text(
                    "До: ${formatDate(prescription.endDate)}",
                    style = MaterialTheme.typography.bodySmall,
                    color = if (isFinished) MaterialTheme.colorScheme.error
                    else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // Заметка о дозировке
            prescription.dosageNote?.takeIf { it.isNotBlank() }?.let { note ->
                Spacer(modifier = Modifier.height(4.dp))
                Text("📝 $note", style = MaterialTheme.typography.bodySmall)
            }

            // Метка "Завершено"
            if (isFinished) {
                Spacer(modifier = Modifier.height(8.dp))
                AssistChip(
                    onClick = {},
                    label = { Text("✅ Завершено", style = MaterialTheme.typography.labelSmall) },
                    enabled = false
                )
            }
        }
    }
}

private fun formatDate(timestamp: Long): String {
    return SimpleDateFormat("dd.MM.yyyy", Locale.getDefault()).format(Date(timestamp))
}