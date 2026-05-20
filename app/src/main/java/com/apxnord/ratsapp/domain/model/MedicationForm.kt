package com.apxnord.ratsapp.domain.model

enum class MedicationForm(val displayName: String) {
    TABLET("Таблетка"),
    SUSPENSION("Суспензия"),
    INJECTION("Инъекция"),
    POWDER("Порошок"),
    DROP("Капли")
}