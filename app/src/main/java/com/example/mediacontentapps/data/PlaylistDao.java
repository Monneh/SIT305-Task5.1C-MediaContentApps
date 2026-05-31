package com.example.mediacontentapps.data;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface PlaylistDao {
    @Insert
    void insertPlaylistItem(PlaylistItem item);

    @Query("SELECT * FROM playlist_items WHERE userId = :userId ORDER BY id DESC")
    List<PlaylistItem> getPlaylistForUser(int userId);

    @Query("SELECT COUNT(*) FROM playlist_items WHERE userId = :userId AND videoUrl = :videoUrl")
    int checkDuplicate(int userId, String videoUrl);

    @Query("DELETE FROM playlist_items WHERE id = :itemId")
    void deletePlaylistItem(int itemId);

    @Query("DELETE FROM playlist_items WHERE userId = :userId")
    void clearPlaylistForUser(int userId);
}
