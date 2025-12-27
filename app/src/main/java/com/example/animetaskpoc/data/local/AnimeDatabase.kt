package com.example.animetaskpoc.data.local

import android.content.Context
import androidx.room.Room
import com.example.animetaskpoc.data.model.AnimeEntity
import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [AnimeEntity::class],
    version = 1,
    exportSchema = false
)abstract class AnimeDatabase : RoomDatabase() {

    abstract fun animeDao(): AnimeDao

    companion object {
        fun get(context: Context) =
            Room.databaseBuilder(
                context,
                AnimeDatabase::class.java,
                "anime_db"
            ).build()
    }
}

