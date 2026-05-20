package com.apxnord.ratsapp.presentation.treatment

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TreatmentSearchBar(
    query: String,
    onQueryChange: (String) -> Unit,
    categories: List<String>,
    selectedCategory: String?,
    onCategoryChange: (String?) -> Unit,
    showCategoryDropdown: Boolean,
    onToggleCategory: () -> Unit
) {
    Column {
        OutlinedTextField(
            value = query,
            onValueChange = onQueryChange,
            label = { Text("Поиск по названию") },
            placeholder = { Text("Напр. Ветмидин") },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
            trailingIcon = {
                if (query.isNotBlank()) {
                    IconButton(onClick = { onQueryChange("") }) {
                        Icon(Icons.Default.Close, contentDescription = "Очистить")
                    }
                }
            },
            modifier = Modifier.fillMaxWidth()
        )

        // Выпадающий список категорий (появляется по клику на фильтр)
        if (showCategoryDropdown) {
            ExposedDropdownMenuBox(
                expanded = true,
                onExpandedChange = { onToggleCategory() }
            ) {
                ExposedDropdownMenu(
                    expanded = true,
                    onDismissRequest = { onToggleCategory() }
                ) {
                    // "Все категории"
                    DropdownMenuItem(
                        text = { Text("Все категории") },
                        onClick = {
                            onCategoryChange(null)
                            onToggleCategory()
                        },
                        trailingIcon = {
                            if (selectedCategory == null) Icon(Icons.Default.Check, contentDescription = null)
                        }
                    )
                    // Категории
                    categories.forEach { category ->
                        DropdownMenuItem(
                            text = { Text(category) },
                            onClick = {
                                onCategoryChange(category)
                                onToggleCategory()
                            },
                            trailingIcon = {
                                if (selectedCategory == category) Icon(Icons.Default.Check, contentDescription = null)
                            }
                        )
                    }
                }
            }
        }
    }
}