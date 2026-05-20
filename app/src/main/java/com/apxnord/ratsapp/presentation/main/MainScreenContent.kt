package com.apxnord.ratsapp.presentation.main

import android.graphics.drawable.Icon
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.draggable
import androidx.compose.foundation.gestures.rememberDraggableState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import kotlin.math.abs
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.material3.TextButton
import androidx.compose.material3.ButtonDefaults
import com.apxnord.ratsapp.presentation.add.AddRatUiState
import kotlinx.coroutines.launch
import kotlin.math.min
import kotlin.math.roundToInt

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreenContent(
    state: MainUiState,
    onAddClick: () -> Unit,
    onEditClick: (Int) -> Unit,
    onDeleteClick: (Int) -> Unit,
    onWeightClick: (Int) -> Unit,
    onTreatmentClick: (Int, Float) -> Unit
) {
    var showDeleteDialog by remember { mutableStateOf<Int?>(null) }

    // Диалог подтверждения удаления
    showDeleteDialog?.let { ratId ->
        AlertDialog(
            onDismissRequest = { showDeleteDialog = null },
            title = { Text("Удалить питомца?") },
            text = { Text("Это действие нельзя отменить.") },
            confirmButton = {
                TextButton(
                    onClick = {
                        onDeleteClick(ratId)
                        showDeleteDialog = null
                    }
                ) {
                    Text("Удалить", color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteDialog = null }) {
                    Text("Отмена")
                }
            }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("🐀 Крысятня") },
                actions = {
                    IconButton(onClick = { /* Настройки */ }) { Text("⚙️") }
                    IconButton(onClick = { /* Помощь */ }) { Text("❓") }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onAddClick) {
                Text("➕")
            }
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            item { SummaryWidget(state) }

            item {
                Text(
                    "Питомцы",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                )
            }

            items(
                items = state.rats,
                key = { it.id }
            ) { rat ->
                SwipeToDeleteContainer(
                    onDelete = { onDeleteClick(rat.id) }
                ) {
                    RatExpandableCard(
                        rat = rat,
                        onEditClick = { onEditClick(rat.id) },
                        onWeightClick = { onWeightClick(it) },
                        onTreatmentClick = { id, weight -> onTreatmentClick(id, weight) }
                    )
                }
            }

            if (state.rats.isEmpty() && !state.isLoading) {
                item {
                    Box(
                        modifier = Modifier.fillMaxWidth().padding(32.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            "Список пуст. Добавьте первого питомца!",
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}

// Компонент для свайпа удаления
//@OptIn(ExperimentalMaterial3Api::class)
//@Composable
//fun SwipeToDeleteContainer(
//    onDelete: () -> Unit,
//    content: @Composable () -> Unit
//) {
//    var showConfirmDialog by remember { mutableStateOf(false) }
//    var scope = rememberCoroutineScope()
//
//    val density = LocalDensity.current
//    val threshold = with(density) { 100.dp.toPx() }
//
//    val dismissState = rememberSwipeToDismissBoxState(
//        positionalThreshold = { threshold * 0.25f },
//        confirmValueChange = { value ->
//            if (value == SwipeToDismissBoxValue.EndToStart) {
//                true
//            } else {
//                false
//            }
//        }
//    )
//
//    LaunchedEffect(dismissState.targetValue) {
//        if (dismissState.targetValue == SwipeToDismissBoxValue.Settled &&
//            dismissState.currentValue == SwipeToDismissBoxValue.EndToStart) {
//
//        }
//    }
//
//    if (showConfirmDialog) {
//        AlertDialog(
//            onDismissRequest = {
//                showConfirmDialog = false
//                               scope.launch { dismissState.reset() } },
//            title = { Text("Удалить питомца?") },
//            text = { Text("Это действие нельзя отменить. Все даннын будут потеряны.") },
//            confirmButton = {
//                TextButton(
//                    onClick = {
//                        onDelete()
//                        showConfirmDialog = false
//                        scope.launch {
//                            dismissState.reset()
//                        }
//                    },
//                    colors = ButtonDefaults.textButtonColors(
//                        contentColor = MaterialTheme.colorScheme.error
//                    )
//                ) {
//                    Text("Удалить", fontWeight = FontWeight.Bold)
//                }
//            },
//            dismissButton = {
//                TextButton(onClick = {
//                    showConfirmDialog = false
//                    scope.launch {
//                        dismissState.reset()
//                    }
//                }) {
//                    Text("Отмена")
//                }
//            }
//        )
//    }
//
//    SwipeToDismissBox(
//        state = dismissState,
//        enableDismissFromStartToEnd = false,
//        enableDismissFromEndToStart = true,
//        backgroundContent = {
//            SwipeToDismissBackground(
//                dismissState = dismissState,
//                onConfirmDelete = { showConfirmDialog = true }
//            )
//        },
//        content = { content() }
//    )
//}
@Composable
fun SwipeToDeleteContainer(
    onDelete: () -> Unit,
    content: @Composable () -> Unit
) {
    val scope = rememberCoroutineScope()
    val density = LocalDensity.current

    // Максимальное смещение для свайпа (достаточно для показа иконки)
    val maxSwipeOffset = with(density) { 100.dp.toPx() }
    val deleteThreshold = with(density) { 70.dp.toPx() } // Порог для удаления

    var offsetX by remember { mutableFloatStateOf(0f) }
    var showDeleteDialog by remember { mutableStateOf(false) }
    var isSwiped by remember { mutableStateOf(false) }

    // Анимация для возврата карточки
    val animatedOffset = remember { Animatable(0f) }

    // Синхронизируем offset с анимированным значением
    LaunchedEffect(animatedOffset.value) {
        offsetX = animatedOffset.value
    }

    // Сброс позиции при изменении состояния диалога
    LaunchedEffect(showDeleteDialog) {
        if (!showDeleteDialog) {
            scope.launch {
                animatedOffset.animateTo(
                    targetValue = 0f,
                    animationSpec = tween(durationMillis = 300)
                )
            }
        }
    }

    if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = {
                showDeleteDialog = false
            },
            title = { Text("Удалить питомца?") },
            text = { Text("Это действие нельзя отменить. Все данные будут потеряны.") },
            confirmButton = {
                TextButton(
                    onClick = {
                        onDelete()
                        showDeleteDialog = false
//                        scope.launch {
//                            animatedOffset.snapTo(0f)
//                        }
                    },
                    colors = ButtonDefaults.textButtonColors(
                        contentColor = MaterialTheme.colorScheme.error
                    )
                ) {
                    Text("Удалить", color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = {
                TextButton(onClick = {
                    showDeleteDialog = false
                    scope.launch {
                        animatedOffset.animateTo(
                            targetValue = 0f,
                            animationSpec = tween(durationMillis = 300)
                        )
                        isSwiped = false
                    }
                }) {
                    Text("Отмена")
                }
            }
        )
    }

    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        // Фоновый элемент с иконкой удаления
        Box(
            modifier = Modifier
                .matchParentSize()
                .background(
                    if (offsetX < -deleteThreshold)
                        MaterialTheme.colorScheme.error.copy(alpha = 0.3f)
                    else Color.Transparent
                )
        ) {
            // Иконка удаления появляется при свайпе
            if (isSwiped) {
                val alpha = (abs(offsetX) / maxSwipeOffset).coerceIn(0.2f, 1f)
                Box(
                    modifier = Modifier
                        .matchParentSize()
                        .padding(end = 16.dp),
                    contentAlignment = Alignment.CenterEnd
                ) {
                    Surface(
                        onClick = { showDeleteDialog = true },
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.errorContainer.copy(alpha = alpha),
                        contentColor = MaterialTheme.colorScheme.onErrorContainer,
                        modifier = Modifier.size(40.dp)
                    ) {
                        Icon(
                            Icons.Default.Delete,
                            contentDescription = "Удалить",
                            tint = MaterialTheme.colorScheme.error,
                            modifier = Modifier.padding(8.dp)
                        )
                    }
                }
            }
        }

        // Карточка с возможностью свайпа
        Box(
            modifier = Modifier
                .offset { IntOffset(offsetX.roundToInt(), 0) }
                .clickable(enabled = isSwiped) {
                    scope.launch {
                        animatedOffset.animateTo(
                            targetValue = 0f,
                            animationSpec = tween(durationMillis = 200)
                        )
                        isSwiped = false
                    }
                }
                .draggable(
                    orientation = Orientation.Horizontal,
                    state = rememberDraggableState { delta ->
                        scope.launch {
                            // Ограничиваем свайп только влево (отрицательные значения)
                            val newOffset = (offsetX + delta).coerceIn(-maxSwipeOffset, 0f)
                            animatedOffset.snapTo(newOffset)
                        }
                    },
                    onDragStarted = {
                        // Прерываем текущую анимацию при начале нового свайпа
                        scope.launch {
                            animatedOffset.stop()
                        }
                    },
                    onDragStopped = { velocity ->
                        scope.launch {
                            // Если свайпнули достаточно далеко - показываем диалог
                            if (abs(offsetX) > deleteThreshold && velocity < 100f) {
                                animatedOffset.animateTo(
                                    targetValue = -maxSwipeOffset,
                                    animationSpec = tween(durationMillis = 150)
                                )
                                isSwiped = true
                            } else {
                                // Иначе возвращаем обратно
                                animatedOffset.animateTo(
                                    targetValue = 0f,
                                    animationSpec = tween(durationMillis = 200)
                                )
                                isSwiped = false
                            }
                        }
                    }
                )
        ) {
            content()
        }
    }
}

@Composable
private fun SwipeToDismissBackground(
    dismissState: SwipeToDismissBoxState,
    onConfirmDelete: () -> Unit
) {
    val color = if (dismissState.dismissDirection == SwipeToDismissBoxValue.EndToStart) {
        MaterialTheme.colorScheme.error
    } else {
        Color.Transparent
    }
    val alignment = if (dismissState.dismissDirection == SwipeToDismissBoxValue.EndToStart) {
        Alignment.CenterEnd
    } else {
        Alignment.CenterStart
    }

    Box(
        Modifier
            .fillMaxSize()
            .background(color)
            .padding(horizontal = 20.dp),
        contentAlignment = alignment
    ) {
        if (dismissState.dismissDirection == SwipeToDismissBoxValue.EndToStart) {
            Surface(
                onClick = onConfirmDelete,
                shape = CircleShape,
                color = MaterialTheme.colorScheme.errorContainer,
                contentColor = MaterialTheme.colorScheme.onErrorContainer,
                modifier = Modifier
                    .padding(end = 16.dp)
                    .size(40.dp)
            ) {
                Icon(
                    Icons.Default.Delete,
                    contentDescription = "Удалить",
                    tint = MaterialTheme.colorScheme.onError,
                )
            }
        }
    }
}