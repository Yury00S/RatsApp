package com.apxnord.ratsapp.data.seed

import com.apxnord.ratsapp.data.local.entity.MedicationEntity

object MedicationSeedData {

    val medications: List<MedicationEntity> = listOf(
        // Антибиотики широкого спектра
        MedicationEntity(
            name = "Азитромицин/Суммамед",
            activeIngredient = "Азитромицин",
            activeIngredientMg = 100f,  // 100 мг в 5 мл
            dosePer100g = 2.5f,  // 0.2-0.3 мл на 100г (среднее)
            dosePerKg = 45f,  // 40-50 мг/кг
            unit = "мл",
            notes = "Суспензия 100мг/5мл. Доза: 0.2-0.3 мл на 100 г веса"
        ),

        MedicationEntity(
            name = "Амикацин",
            activeIngredient = "Амикацин",
            activeIngredientMg = 0f,  // Инъекция, доза считается по мг/кг
            dosePer100g = 0f,
            dosePerKg = 15f,  // 15 мг/кг
            unit = "мл",
            notes = "Инъекция. Хранится в холодильнике не более 24 часов после вскрытия"
        ),

        MedicationEntity(
            name = "Амоксициллин",
            activeIngredient = "Амоксициллин",
            activeIngredientMg = 0f,
            dosePer100g = 0f,
            dosePerKg = 125f,  // 100-150 мг/кг (среднее)
            unit = "мл",
            notes = "Суспензия или инъекция. Доза: 100-150 мг/кг"
        ),

        MedicationEntity(
            name = "Бисептол",
            activeIngredient = "Ко-тримоксазол",
            activeIngredientMg = 240f,  // 240 мг в 5 мл
            dosePer100g = 0.07f,  // 0.07 мл на 100 г
            dosePerKg = 30f,  // 30 мг/кг
            unit = "мл",
            notes = "Суспензия 240 мг/5 мл. Доза: 0.07 мл на 100 г веса"
        ),

        MedicationEntity(
            name = "Верафлокс",
            activeIngredient = "Прадофлоксацин",
            activeIngredientMg = 0f,
            dosePer100g = 0f,
            dosePerKg = 10f,  // 10 мг/кг
            unit = "мл",
            notes = "Суспензия. Доза: 10 мг/кг"
        ),

        MedicationEntity(
            name = "Доксициклин",
            activeIngredient = "Доксициклин",
            activeIngredientMg = 0f,
            dosePer100g = 0f,
            dosePerKg = 15f,  // 10-20 мг/кг (среднее)
            unit = "мл",
            notes = "⚠️ Не рекомендуется крысятам до 4-х месяцев. Доза: 10-20 мг/кг"
        ),

        MedicationEntity(
            name = "Кларитромицин",
            activeIngredient = "Кларитромицин",
            activeIngredientMg = 0f,
            dosePer100g = 0f,
            dosePerKg = 10f,  // 10 мг/кг
            unit = "мл",
            notes = "Суспензия. Доза: 10 мг/кг"
        ),

        MedicationEntity(
            name = "Кобактан 2.5%",
            activeIngredient = "Цефкином",
            activeIngredientMg = 25f,  // 2.5% = 25 мг/мл
            dosePer100g = 0.02f,  // 0.02 мл на 100 г
            dosePerKg = 5f,  // 5 мг/кг
            unit = "мл",
            notes = "2.5% раствор для инъекций. Доза: 0.02 мл на 100 г веса"
        ),

        MedicationEntity(
            name = "Конвения",
            activeIngredient = "Цефовецин",
            activeIngredientMg = 0f,
            dosePer100g = 0.02f,  // 0.02 мл на 100 г
            dosePerKg = 0f,  // Доза указывается в мл, не в мг
            unit = "мл",
            notes = "Инъекция пролонгированного действия. 1 укол раз в 7-10 дней. Готовый раствор хранится 28 дней"
        ),

        MedicationEntity(
            name = "Левофлоксацин",
            activeIngredient = "Левофлоксацин",
            activeIngredientMg = 5f,  // 5 мг/мл = 0.5%
            dosePer100g = 0.2f,  // 0.2 мл на 100 г
            dosePerKg = 10f,  // 10 мг/кг
            unit = "мл",
            notes = "Раствор 5мг/мл (0.5%), не разбавлять. ⚠️ Не рекомендуется до 4-х месяцев"
        ),

        MedicationEntity(
            name = "Линкомицин/Интерспектин 30%",
            activeIngredient = "Линкомицин",
            activeIngredientMg = 300f,  // 30% = 300 мг/мл
            dosePer100g = 0.01f,  // 0.01 мл на 100 г для 30%
            dosePerKg = 30f,  // 30 мг/кг
            unit = "мл",
            notes = "30%: 0.01мл/100г | 10%: 0.03мл/100г | 5%: 0.06мл/100г"
        ),

        MedicationEntity(
            name = "Марбофлоксацин",
            activeIngredient = "Марбофлоксацин",
            activeIngredientMg = 0f,
            dosePer100g = 0f,
            dosePerKg = 10f,  // 10 мг/кг
            unit = "мл",
            notes = "2%: 0.05мл/100г | 5%: 0.02мл/100г. ⚠️ Не рекомендуется до 4-х месяцев"
        ),

        MedicationEntity(
            name = "Тилозин/Фармазин",
            activeIngredient = "Тилозин",
            activeIngredientMg = 50f,  // 50 мг/мл
            dosePer100g = 0.02f,  // 0.02 мл на 100 г для 50 мг
            dosePerKg = 15f,  // 10-20 мг/кг (среднее)
            unit = "мл",
            notes = "50 мг/мл. Доза: 0.02 мл на 100 г веса"
        ),

        MedicationEntity(
            name = "Цефиксим/Супракс/Панцеф",
            activeIngredient = "Цефиксим",
            activeIngredientMg = 0f,
            dosePer100g = 0f,
            dosePerKg = 30f,  // 30 мг/кг
            unit = "мл",
            notes = "Суспензия. Доза: 30 мг/кг"
        ),

        MedicationEntity(
            name = "Цефтриаксон",
            activeIngredient = "Цефтриаксон",
            activeIngredientMg = 0f,
            dosePer100g = 0f,
            dosePerKg = 50f,  // 50 мг/кг
            unit = "мл",
            notes = "Порошок. Разводить: 2мл Лидокаина 2% + 2мл физраствора на флакон. Хранить в холодильнике ≤24 часов"
        ),

        MedicationEntity(
            name = "Цефепим",
            activeIngredient = "Цефепим",
            activeIngredientMg = 1000f,  // 1 г = 1000 мг
            dosePer100g = 0.02f,  // 0.02 мл на 100 г для 1 г
            dosePerKg = 50f,  // 50 мг/кг
            unit = "мл",
            notes = "Порошок 1г. Разводить: 2мл Лидокаина 2% + 2мл физраствора. Хранить в холодильнике ≤2 недель"
        ),

        MedicationEntity(
            name = "Ципрофлоксацин",
            activeIngredient = "Ципрофлоксацин",
            activeIngredientMg = 0f,
            dosePer100g = 0f,
            dosePerKg = 15f,  // 10-20 мг/кг (среднее)
            unit = "мл",
            notes = "⚠️ Не рекомендуется крысятам до 4-х месяцев. Доза: 10-20 мг/кг"
        ),

        MedicationEntity(
            name = "Энрофлоксацин",
            activeIngredient = "Энрофлоксацин",
            activeIngredientMg = 25f,  // 2.5% = 25 мг/мл
            dosePer100g = 0.04f,  // 0.04 мл на 100 г для 2.5%
            dosePerKg = 15f,  // 10-20 мг/кг (среднее)
            unit = "мл",
            notes = "2.5% раствор. Доза: 0.04 мл на 100 г веса. ⚠️ Не рекомендуется до 4-х месяцев"
        )
    )
}