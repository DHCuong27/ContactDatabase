package com.example.contactdatabase.data;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "contacts")
public class Contact {
    @PrimaryKey(autoGenerate = true)
    public int id;

    public String name;
    public String dob;      // lưu chuỗi dd/MM/yyyy cho đơn giản
    public String email;
    public int avatarResId; // lưu id resource của ảnh (R.drawable.xxx)

    public Contact(String name, String dob, String email, int avatarResId) {
        this.name = name;
        this.dob = dob;
        this.email = email;
        this.avatarResId = avatarResId;
    }
}
