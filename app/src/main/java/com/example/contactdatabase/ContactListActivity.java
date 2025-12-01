package com.example.contactdatabase;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.contactdatabase.databinding.ActivityContactListBinding;
import com.example.contactdatabase.ui.ContactAdapter;

public class ContactListActivity extends AppCompatActivity {

    private ActivityContactListBinding binding;
    private ContactViewModel vm;
    private final ContactAdapter adapter = new ContactAdapter();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityContactListBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.rvContacts.setLayoutManager(new LinearLayoutManager(this));
        binding.rvContacts.setAdapter(adapter);

        vm = new ViewModelProvider(this).get(ContactViewModel.class);
        vm.contacts.observe(this, list -> adapter.submit(list));
    }
}
