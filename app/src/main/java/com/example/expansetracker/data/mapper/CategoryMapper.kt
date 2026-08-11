package com.example.expansetracker.data.mapper

import com.example.expansetracker.data.local.entity.CategoryEntity
import com.example.expansetracker.domain.model.Category

fun CategoryEntity.toDomainModel(): Category {
    return Category(
        id = id,
        name = name,
        type = type,
        iconName = iconName,
        colorHex = colorHex,
        isDefault = isDefault
    )
}

fun Category.toEntity(): CategoryEntity {
    return CategoryEntity(
        id = id,
        name = name,
        type = type,
        iconName = iconName,
        colorHex = colorHex,
        isDefault = isDefault
    )
}
