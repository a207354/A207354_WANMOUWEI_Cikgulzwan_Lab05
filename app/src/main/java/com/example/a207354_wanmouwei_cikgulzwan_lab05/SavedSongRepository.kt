package com.example.a207354_wanmouwei_cikgulzwan_lab05

import kotlinx.coroutines.flow.Flow

class SavedSongRepository(
    private val dao: SavedSongDao
) {

    val allSongs: Flow<List<SavedSongEntity>> =
        dao.getAllSongs()

    suspend fun insert(song: SavedSongEntity) {
        dao.insert(song)
    }

    suspend fun delete(songId: Int) {
        dao.deleteSong(songId)
    }
}