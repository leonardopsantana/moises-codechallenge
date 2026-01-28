package com.onepercentbetter.database.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.onepercentbetter.database.data.dao.CategoryDao
import com.onepercentbetter.database.data.dao.FavoriteDao
import com.onepercentbetter.database.domain.model.CategoryEntity
import com.onepercentbetter.database.domain.model.MovieEntity

@Database(entities = [MovieEntity::class, CategoryEntity::class], version = 1)
abstract class OPBDatabase : RoomDatabase() {

    abstract fun favoriteDao(): FavoriteDao
    
    abstract fun categoryDao(): CategoryDao

    companion object {

        private var instance: OPBDatabase? = null

        fun getInstance(context: Context): OPBDatabase {
            if (instance == null) {
                synchronized(this) {
                    instance = Room.databaseBuilder(
                        context.applicationContext,
                        OPBDatabase::class.java,
                        DATABASE_NAME
                    )
                    .build()
                }
            }
            return instance!!
        }

        const val DATABASE_NAME = "app-database.db"
    }
}
