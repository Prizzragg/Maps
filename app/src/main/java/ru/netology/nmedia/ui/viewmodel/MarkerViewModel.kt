package ru.netology.nmedia.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel

import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import ru.netology.nmedia.ui.db.AppDb
import ru.netology.nmedia.ui.dto.Marker
import ru.netology.nmedia.ui.entity.MarkerEntity

class MarkerViewModel(context: Application) : AndroidViewModel(context) {
    private val dao = AppDb.getInstance(context = context).appDb
    val markers = dao.getAll().map {
        it.map(MarkerEntity::toDto)
    }

    fun insertMarkers(marker: Marker) {
        viewModelScope.launch {
            dao.insert(MarkerEntity.fromDto(marker))
        }
    }

    fun deleteMarkerById(id: Int) {
        viewModelScope.launch {
            dao.removeById(id)
        }
    }
}