package com.workmanagerroomretrofit.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.workmanagerroomretrofit.data.local.dao.PostDao
import com.workmanagerroomretrofit.data.local.entities.PostEntity

@Database(version = 1 , entities = [PostEntity::class])
abstract class AppDatabase: RoomDatabase() {

    abstract fun postDao() : PostDao

    companion object
    {
        @Volatile
        private var INSTANCE : AppDatabase?=null

        fun getDatabase(context: Context) : AppDatabase
        {
            return INSTANCE?:synchronized(this){
                val instance = Room.databaseBuilder(context, AppDatabase::class.java , "mydb").build()
                INSTANCE = instance
                instance
            }
        }
    }
}