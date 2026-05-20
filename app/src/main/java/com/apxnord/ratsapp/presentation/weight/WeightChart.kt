package com.apxnord.ratsapp.presentation.weight

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.apxnord.ratsapp.domain.model.WeightEntry
import java.text.SimpleDateFormat
import java.util.*
import kotlin.math.max
import kotlin.math.min

@Composable
fun WeightChart(
    entries: List<WeightEntry>,
    modifier: Modifier = Modifier
) {
    if (entries.isEmpty()) {
        Text(
            text = "Нет данных для отображения",
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(16.dp)
        )
        return
    }

    // ✅ ИЗВЛЕКАЕМ ЦВЕТА ЗДЕСЬ (в @Composable контексте)
    val primaryColor = MaterialTheme.colorScheme.primary
    val surfaceColor = MaterialTheme.colorScheme.surface
    val surfaceVariantColor = MaterialTheme.colorScheme.surfaceVariant
    val onSurfaceVariantColor = MaterialTheme.colorScheme.onSurfaceVariant

    // ✅ Подготовка данных
    val weights = entries.map { it.weight }
    val minWeight = weights.minOrNull() ?: 0f
    val maxWeight = weights.maxOrNull() ?: 0f
    val weightRange = max(10f, maxWeight - minWeight)

    // ✅ Форматирование дат
    val dateFormatter = remember { SimpleDateFormat("dd.MM", Locale.getDefault()) }
    val dateLabels = remember(entries) {
        entries.map { dateFormatter.format(Date(it.date)) }
    }

    // ✅ Компонент для измерения текста
    val textMeasurer = rememberTextMeasurer()
    val axisStyle = TextStyle(
        color = onSurfaceVariantColor,  // ✅ Используем извлечённую переменную
        fontSize = 10.sp
    )

    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(200.dp)
            .padding(horizontal = 8.dp, vertical = 16.dp)
    ) {
        val chartWidth = size.width - 40f
        val chartHeight = size.height - 30f
        val paddingLeft = 35f
        val paddingBottom = 25f

        // ✅ Рисуем сетку — используем извлечённые цвета
        val gridLines = 4
        val gridStep = weightRange / gridLines
        for (i in 0..gridLines) {
            val y = chartHeight - (i * chartHeight / gridLines) + paddingBottom
            drawLine(
                color = surfaceVariantColor,  // ✅ Переменная, не @Composable вызов
                start = Offset(paddingLeft, y),
                end = Offset(paddingLeft + chartWidth, y),
                strokeWidth = 1f
            )
            val weightValue = minWeight + i * gridStep
            val textLayout = textMeasurer.measure(
                text = "${weightValue.toInt()}г",
                style = axisStyle
            )
            drawText(
                textLayoutResult = textLayout,
                topLeft = Offset(5f, y - textLayout.size.height / 2)
            )
        }

        // ✅ Рисуем линию графика
        if (entries.size > 1) {
            val path = Path()
            val stepX = chartWidth / (entries.size - 1)

            entries.forEachIndexed { index, entry ->
                val x = paddingLeft + index * stepX
                val normalizedWeight = (entry.weight - minWeight) / weightRange
                val y = chartHeight - (normalizedWeight * chartHeight) + paddingBottom

                if (index == 0) {
                    path.moveTo(x, y)
                } else {
                    path.lineTo(x, y)
                }
            }

            drawPath(
                path = path,
                color = primaryColor,  // ✅ Переменная
                style = Stroke(
                    width = 3f,
                    cap = StrokeCap.Round
                )
            )

            // ✅ Рисуем точки
            entries.forEachIndexed { index, entry ->
                val x = paddingLeft + index * stepX
                val normalizedWeight = (entry.weight - minWeight) / weightRange
                val y = chartHeight - (normalizedWeight * chartHeight) + paddingBottom

                drawCircle(
                    color = primaryColor,  // ✅ Переменная
                    radius = 4f,
                    center = Offset(x, y)
                )
                drawCircle(
                    color = surfaceColor,  // ✅ Переменная
                    radius = 2f,
                    center = Offset(x, y)
                )
            }
        }

        // ✅ Подписи оси X
        val labelIndices = when {
            dateLabels.size <= 3 -> dateLabels.indices.toList()
            else -> listOf(0, dateLabels.size / 2, dateLabels.size - 1)
        }

        labelIndices.forEach { index ->
            val x = paddingLeft + index * (chartWidth / (entries.size - 1))
            val textLayout = textMeasurer.measure(
                text = dateLabels[index],
                style = axisStyle
            )
            drawText(
                textLayoutResult = textLayout,
                topLeft = Offset(x - textLayout.size.width / 2, chartHeight + paddingBottom + 5f)
            )
        }
    }
}