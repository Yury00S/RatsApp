package com.apxnord.ratsapp.presentation.main

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DividerDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.apxnord.ratsapp.domain.model.Rat
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

@Composable
fun SummaryWidget(state: MainUiState) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                "Обзор стаи",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text("${state.totalRats}", fontSize = 24.sp, fontWeight = FontWeight.Bold)
                    Text("Питомцев", fontSize = 12.sp)
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        "${state.sumWeight.toInt()}г",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text("Сум. вес", fontSize = 12.sp)
                }
                if (state.nextBirthday != null) {
                    Column(horizontalAlignment = Alignment.End) {
                        Text(
                            "${state.nextBirthday.daysUntil} дн.",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text("ДР ${state.nextBirthday.ratName}", fontSize = 12.sp, maxLines = 1)
                    }
                }
            }
        }
    }
}

@Composable
fun RatExpandableCard(
    rat: Rat,
    onEditClick: () -> Unit,
    onWeightClick: (Int) -> Unit,
    onTreatmentClick: (Int, Float) -> Unit,
    modifier: Modifier = Modifier
) {
    var isExpanded by remember { mutableStateOf(false) }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp),
        onClick = { isExpanded = !isExpanded },
        shape = RoundedCornerShape(12.dp)
    ) {
        Column {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Место для фото (заглушка)
                AsyncImage(
                    model = rat.photoUri,  // Путь к файлу или null
                    contentDescription = "Фото: ${rat.name}",
                    modifier = Modifier
                        .size(60.dp)
                        .clip(RoundedCornerShape(50)),
                    //transform = coil.transform.CircleCropTransformation(),
                    contentScale = ContentScale.Crop,
                    //placeholder = MaterialTheme.colorScheme.surfaceVariant,  // Заглушка при загрузке
                    //error = MaterialTheme.colorScheme.errorContainer,        // Если фото не найдено
                    onLoading = { /* Можно добавить индикатор загрузки */ },
                    onSuccess = { /* Фото загружено */ },
                    onError = { /* Обработка ошибки */ }
                )

                Spacer(modifier = Modifier.width(12.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        rat.name,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        maxLines = 1
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        "${rat.color} • ${rat.weight}г",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1
                    )
                }

                // 🖊️ Кнопка редактирования (не перекрывается кликом по карточке)
                IconButton(
                    onClick = onEditClick,  // ✅ Переход на редактирование
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                ) {
                    Icon(
                        Icons.Default.Edit,
                        contentDescription = "Редактировать",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
            // 📋 Раскрывающиеся детали
            AnimatedVisibility(
                visible = isExpanded,
                enter = fadeIn() + expandVertically(),
                exit = fadeOut() + shrinkVertically()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 8.dp)
                        .padding(top = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    // Разделитель
                    HorizontalDivider(
                        modifier = Modifier.padding(vertical = 4.dp),
                        thickness = DividerDefaults.Thickness,
                        color = DividerDefaults.color
                    )
                    OutlinedButton(
                        onClick = { onWeightClick(rat.id) },  // Или специальный onWeightClick
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("📊 История веса")
                    }
                    OutlinedButton(
                        onClick = { onTreatmentClick(rat.id, rat.weight) },  // Передаём ID и вес
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("💊 Лечение")
                    }
                    // Описание
                    if (rat.description.isNotBlank()) {
                        Text(
                            "Описание:",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Medium,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            rat.description,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

//                    if (currentActivePrescription != null) {
//                        Card(
//                            modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
//                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer)
//                        ) {
//                            Column(modifier = Modifier.padding(12.dp)) {
//                                Text("🩺 Текущее лечение", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
//                                Text("${currentActivePrescription.medicationName}: ${currentActivePrescription.dosage}", style = MaterialTheme.typography.bodyMedium)
//                                Text("до ${formatDate(currentActivePrescription.endDate)}", style = MaterialTheme.typography.bodySmall)
//                            }
//                        }
//                    }
                    // Дата рождения
                    Text(
                        "Дата рождения:",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    val formattedDate = SimpleDateFormat("dd.MM.yyyy", Locale.getDefault())
                        .format(Date(rat.birthDate))
                    Text(
                        formattedDate,
                        style = MaterialTheme.typography.bodyMedium
                    )

                    // Возраст (опционально)
                    val age = calculateAge(rat.birthDate)
                    Text(
                        "Возраст: $age",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Индикатор раскрытия (стрелка)
            AnimatedVisibility(
                visible = !isExpanded,
                modifier = Modifier
                    .align(Alignment.End)
                    .padding(end = 12.dp, bottom = 8.dp)
            ) {
                Text(
                    "▼",
                    fontSize = 10.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)
                )
            }
        }
    }
}

// Вспомогательная функция для расчёта возраста
private fun calculateAge(birthDate: Long): String {
    val birth = Calendar.getInstance().apply { timeInMillis = birthDate }
    val now = Calendar.getInstance()

    val years = now.get(Calendar.YEAR) - birth.get(Calendar.YEAR)
    val months = now.get(Calendar.MONTH) - birth.get(Calendar.MONTH)

    return when {
        years > 0 -> "$years г. ${if (months > 0) "$months мес." else ""}"
        months > 0 -> "$months мес."
        else -> "${now.get(Calendar.DAY_OF_MONTH) - birth.get(Calendar.DAY_OF_MONTH)} дн."
    }.trim()
}