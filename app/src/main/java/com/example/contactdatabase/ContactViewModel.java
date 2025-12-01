package com.example.contactdatabase;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.example.contactdatabase.data.AppDatabase;
import com.example.contactdatabase.data.Contact;
import com.example.contactdatabase.data.ContactDao;

import java.util.List;

public class ContactViewModel extends AndroidViewModel {
    public LiveData<List<Contact>> contacts;

    public ContactViewModel(@NonNull Application app) {
        super(app);
        ContactDao dao = AppDatabase.getInstance(app).contactDao();
        contacts = dao.getAll();
    }
}
