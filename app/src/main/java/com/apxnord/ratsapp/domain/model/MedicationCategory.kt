package com.apxnord.ratsapp.domain.model

enum class MedicationCategory(val displayName: String) {
    ANTIBIOTIC("Антибиотики"),
    ANALGESIC("Обезболивающие"),
    GASTROPROTECTOR("Гастропротекторы"),
    ANTHELMINTIC("Антигельминтики"),
    ANTIPARASITIC("Противопаразитарные"),
    ANTIINFLAMMATORY("Противовоспалительные"),
    OTHER("Другие")
}