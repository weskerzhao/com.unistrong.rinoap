package com.unistrong.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.unistrong.database.dao.NtripDAO
import com.unistrong.database.entity.Ntrip

@Database(entities = [Ntrip::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {

    abstract fun ntripDAO(): NtripDAO

    companion object {

        private var instance: AppDatabase? = null

        @Synchronized
        fun getInstance(context: Context): AppDatabase {
            instance?.let {
                return it
            }

            return Room.databaseBuilder(
                context.applicationContext,
                AppDatabase::class.java,
                "app_database"
            )
                .allowMainThreadQueries()
                .fallbackToDestructiveMigration()
                .build().apply {
                    instance = this
                }
        }
    }
}