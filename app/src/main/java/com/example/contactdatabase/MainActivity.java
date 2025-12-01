package com.example.contactdatabase;



import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;

import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.contactdatabase.data.AppDatabase;
import com.example.contactdatabase.data.AvatarUtils;
import com.example.contactdatabase.data.Contact;
import com.example.contactdatabase.data.ContactDao;
import com.example.contactdatabase.databinding.ActivityMainBinding;

import java.util.Calendar;
import java.util.concurrent.Executors;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private ContactDao dao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        dao = AppDatabase.getInstance(this).contactDao();

        // Spinner avatar
        ArrayAdapter<CharSequence> ad = ArrayAdapter.createFromResource(
                this, R.array.avatar_names, android.R.layout.simple_spinner_item);
        ad.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.spnAvatar.setAdapter(ad);

        // Date picker
        binding.edtDob.setOnClickListener(v -> showDatePicker());

        // Save
        binding.btnSave.setOnClickListener(v -> saveContact());

        // View list
        binding.btnView.setOnClickListener(v ->
                startActivity(new Intent(this, ContactListActivity.class)));
    }

    private void showDatePicker() {
        Calendar c = Calendar.getInstance();
        int y = c.get(Calendar.YEAR), m = c.get(Calendar.MONTH), d = c.get(Calendar.DAY_OF_MONTH);
        new DatePickerDialog(this, (view, yy, mm, dd) -> {
            String s = String.format("%02d/%02d/%04d", dd, mm + 1, yy);
            binding.edtDob.setText(s);
        }, y, m, d).show();
    }

    private void saveContact() {
        String name  = binding.edtName.getText().toString().trim();
        String dob   = binding.edtDob.getText().toString().trim();
        String email = binding.edtEmail.getText().toString().trim();
        String avatarName = (String) binding.spnAvatar.getSelectedItem();
        int avatarRes = AvatarUtils.toResId(avatarName);

        if (name.isEmpty() || dob.isEmpty() || email.isEmpty()) {
            Toast.makeText(this, "Please input Name / DoB / Email", Toast.LENGTH_SHORT).show();
            return;
        }

        Contact c = new Contact(name, dob, email, avatarRes);

        // Ghi DB trên background thread
        Executors.newSingleThreadExecutor().execute(() -> {
            dao.insert(c);
            runOnUiThread(() ->
                    Toast.makeText(this, "Saved!", Toast.LENGTH_SHORT).show());
        });
    }
}
