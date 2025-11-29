package ru.netology.nmedia.ui.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import ru.netology.nmedia.ui.dto.Marker

@Entity
data class MarkerEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int,
    val latitude: Double,
    val longitude: Double,
    val text: String
) {
    fun toDto() = Marker(id, latitude, longitude, text)

    companion object {
        fun fromDto(dto: Marker) = MarkerEntity(dto.id, dto.latitude, dto.longitude, dto.text)
    }
}