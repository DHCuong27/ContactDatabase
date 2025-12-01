package com.example.contactdatabase.data;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface ContactDao {
    @Insert
    void insert(Contact c);

    @Query("SELECT * FROM contacts ORDER BY id DESC")
    LiveData<List<Contact>> getAll();
}
