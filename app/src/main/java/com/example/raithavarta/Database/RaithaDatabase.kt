package com.raithavarta.database

import android.content.Context
import androidx.room.*
import com.raithavarta.model.FarmingTip

@Database(entities = [FarmingTip::class], version = 1, exportSchema = false)
abstract class RaithaDatabase : RoomDatabase() {
    abstract fun farmingTipDao(): FarmingTipDao

    companion object {
        @Volatile private var INSTANCE: RaithaDatabase? = null

        fun getDatabase(context: Context): RaithaDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    RaithaDatabase::class.java,
                    "raitha_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}