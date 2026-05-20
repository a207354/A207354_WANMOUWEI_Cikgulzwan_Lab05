package com.example.a207354_wanmouwei_cikgulzwan_lab05

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface SavedSongDao {

    @Insert
    suspend fun insert(song: SavedSongEntity)

    @Query("SELECT * FROM saved_songs ORDER BY id DESC")
    fun getAllSongs(): Flow<List<SavedSongEntity>>

    @Query("DELETE FROM saved_songs WHERE id = :songId")
    suspend fun deleteSong(songId: Int)
}