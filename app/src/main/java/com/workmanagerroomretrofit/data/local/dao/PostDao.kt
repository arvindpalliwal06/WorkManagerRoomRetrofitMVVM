package com.workmanagerroomretrofit.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.workmanagerroomretrofit.data.local.entities.PostEntity
import com.workmanagerroomretrofit.data.models.PostX

@Dao
interface PostDao {

    @Query("Select * from posts")
    suspend fun getAllPosts(): List<PostEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPost(post : PostEntity)

    @Query("Select * from posts WHERE isSynced = 0")
    suspend fun getUnSyncedPosts() : List<PostEntity>

    @Query("Update posts SET isSynced = 1 WHERE id = :mId")
    suspend fun markPostSync(mId : Int)
}