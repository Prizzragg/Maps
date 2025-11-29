package ru.netology.nmedia.ui.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import ru.netology.nmedia.ui.dao.MarkerDao
import ru.netology.nmedia.ui.entity.MarkerEntity

@Database(entities = [MarkerEntity::class], version = 1)
abstract class AppDb : RoomDatabase() {
    abstract val appDb: MarkerDao

    companion object {
        @Volatile
        private var INSTANCE: AppDb? = null

        fun getInstance(context: Context): AppDb =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(context, AppDb::class.java, "place_db")
                    .build()
                    .also {
                        INSTANCE = it
                    }
            }
    }
}