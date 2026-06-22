package com.apxnord.ratsapp.data.seed

import com.apxnord.ratsapp.data.local.entity.MedicationEntity

object MedicationSeedData {
    val medications: List<MedicationEntity> = listOf(
        MedicationEntity(
            name = "Азитромицин/Суммамед",
            activeIngredient = "Азитромицин",
            activeIngredientMg = 100f,
            dosePer100g = 2.5f,
            dosePerKg = 45f,
            unit = "мл",
            notes = "Суспензия 100мг/5мл. Доза: 0.2-0.3 мл на 100 г веса",
            category = "Антибиотики",
            form = "Суспензия"
        ),
        MedicationEntity(
            name = "Амикацин",
            activeIngredient = "Амикацин",
            activeIngredientMg = 0f,
            dosePer100g = 0f,
            dosePerKg = 15f,
            unit = "мл",
            notes = "Инъекция. Хранится в холодильнике не более 24 часов после вскрытия",
            category = "Антибиотики",
            form = "Инъекция"
        ),
        MedicationEntity(
            name = "Амоксициллин",
            activeIngredient = "Амоксициллин",
            activeIngredientMg = 0f,
            dosePer100g = 0f,
            dosePerKg = 125f,
            unit = "мл",
            notes = "Суспензия или инъекция. Доза: 100-150 мг/кг",
            category = "Антибиотики",
            form = "Суспензия"
        ),
        MedicationEntity(
            name = "Бисептол",
            activeIngredient = "Ко-тримоксазол",
            activeIngredientMg = 240f,
            dosePer100g = 0.07f,
            dosePerKg = 30f,
            unit = "мл",
            notes = "Суспензия 240 мг/5 мл. Доза: 0.07 мл на 100 г веса",
            category = "Антибиотики",
            form = "Суспензия"
        ),
        MedicationEntity(
            name = "Верафлокс",
            activeIngredient = "Прадофлоксацин",
            activeIngredientMg = 0f,
            dosePer100g = 0f,
            dosePerKg = 10f,
            unit = "мл",
            notes = "Суспензия. Доза: 10 мг/кг",
            category = "Антибиотики",
            form = "Суспензия"
        ),
        MedicationEntity(
            name = "Доксициклин",
            activeIngredient = "Доксициклин",
            activeIngredientMg = 0f,
            dosePer100g = 0f,
            dosePerKg = 15f,
            unit = "мл",
            notes = "⚠️ Не рекомендуется крысятам до 4-х месяцев. Доза: 10-20 мг/кг",
            category = "Антибиотики",
            form = "Суспензия"
        ),
        MedicationEntity(
            name = "Кларитромицин",
            activeIngredient = "Кларитромицин",
            activeIngredientMg = 0f,
            dosePer100g = 0f,
            dosePerKg = 10f,
            unit = "мл",
            notes = "Суспензия. Доза: 10 мг/кг",
            category = "Антибиотики",
            form = "Суспензия"
        ),
        MedicationEntity(
            name = "Кобактан 2.5%",
            activeIngredient = "Цефкином",
            activeIngredientMg = 25f,
            dosePer100g = 0.02f,
            dosePerKg = 5f,
            unit = "мл",
            notes = "2.5% раствор для инъекций. Доза: 0.02 мл на 100 г веса",
            category = "Антибиотики",
            form = "Инъекция"
        ),
        MedicationEntity(
            name = "Конвения",
            activeIngredient = "Цефовецин",
            activeIngredientMg = 0f,
            dosePer100g = 0.02f,
            dosePerKg = 0f,
            unit = "мл",
            notes = "Инъекция пролонгированного действия. 1 укол раз в 7-10 дней. Готовый раствор хранится 28 дней",
            category = "Антибиотики",
            form = "Инъекция"
        ),
        MedicationEntity(
            name = "Левофлоксацин",
            activeIngredient = "Левофлоксацин",
            activeIngredientMg = 5f,
            dosePer100g = 0.2f,
            dosePerKg = 10f,
            unit = "мл",
            notes = "Раствор 5мг/мл (0.5%), не разбавлять. ⚠️ Не рекомендуется до 4-х месяцев",
            category = "Антибиотики",
            form = "Раствор"
        ),
        MedicationEntity(
            name = "Линкомицин/Интерспектин 30%",
            activeIngredient = "Линкомицин",
            activeIngredientMg = 300f,
            dosePer100g = 0.01f,
            dosePerKg = 30f,
            unit = "мл",
            notes = "30%: 0.01мл/100г | 10%: 0.03мл/100г | 5%: 0.06мл/100г",
            category = "Антибиотики",
            form = "Инъекция"
        ),
        MedicationEntity(
            name = "Марбофлоксацин",
            activeIngredient = "Марбофлоксацин",
            activeIngredientMg = 0f,
            dosePer100g = 0f,
            dosePerKg = 10f,
            unit = "мл",
            notes = "2%: 0.05мл/100г | 5%: 0.02мл/100г. ⚠️ Не рекомендуется до 4-х месяцев",
            category = "Антибиотики",
            form = "Инъекция"
        ),
        MedicationEntity(
            name = "Тилозин/Фармазин",
            activeIngredient = "Тилозин",
            activeIngredientMg = 50f,
            dosePer100g = 0.02f,
            dosePerKg = 15f,
            unit = "мл",
            notes = "50 мг/мл. Доза: 0.02 мл на 100 г веса",
            category = "Антибиотики",
            form = "Инъекция"
        ),
        MedicationEntity(
            name = "Цефиксим/Супракс/Панцеф",
            activeIngredient = "Цефиксим",
            activeIngredientMg = 0f,
            dosePer100g = 0f,
            dosePerKg = 30f,
            unit = "мл",
            notes = "Суспензия. Доза: 30 мг/кг",
            category = "Антибиотики",
            form = "Суспензия"
        ),
        MedicationEntity(
            name = "Цефтриаксон",
            activeIngredient = "Цефтриаксон",
            activeIngredientMg = 0f,
            dosePer100g = 0f,
            dosePerKg = 50f,
            unit = "мл",
            notes = "Порошок. Разводить: 2мл Лидокаина 2% + 2мл физраствора на флакон. Хранить в холодильнике ≤24 часов",
            category = "Антибиотики",
            form = "Порошок"
        ),
        MedicationEntity(
            name = "Цефепим",
            activeIngredient = "Цефепим",
            activeIngredientMg = 1000f,
            dosePer100g = 0.02f,
            dosePerKg = 50f,
            unit = "мл",
            notes = "Порошок 1г. Разводить: 2мл Лидокаина 2% + 2мл физраствора. Хранить в холодильнике ≤2 недель",
            category = "Антибиотики",
            form = "Порошок"
        ),
        MedicationEntity(
            name = "Ципрофлоксацин",
            activeIngredient = "Ципрофлоксацин",
            activeIngredientMg = 0f,
            dosePer100g = 0f,
            dosePerKg = 15f,
            unit = "мл",
            notes = "⚠️ Не рекомендуется крысятам до 4-х месяцев. Доза: 10-20 мг/кг",
            category = "Антибиотики",
            form = "Раствор"
        ),
        MedicationEntity(
            name = "Энрофлоксацин",
            activeIngredient = "Энрофлоксацин",
            activeIngredientMg = 25f,
            dosePer100g = 0.04f,
            dosePerKg = 15f,
            unit = "мл",
            notes = "2.5% раствор. Доза: 0.04 мл на 100 г веса. ⚠️ Не рекомендуется до 4-х месяцев",
            category = "Антибиотики",
            form = "Раствор"
        )
    )
}