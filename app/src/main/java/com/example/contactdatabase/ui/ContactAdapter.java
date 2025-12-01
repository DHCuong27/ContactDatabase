package com.example.contactdatabase.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.contactdatabase.R;
import com.example.contactdatabase.data.Contact;

import java.util.ArrayList;
import java.util.List;

public class ContactAdapter extends RecyclerView.Adapter<ContactAdapter.VH> {

    private final List<Contact> data = new ArrayList<>();

    public void submit(List<Contact> items) {
        data.clear();
        if (items != null) data.addAll(items);
        notifyDataSetChanged();
    }

    @NonNull @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_contact, parent, false);
        return new VH(v);
    }

    @Override public void onBindViewHolder(@NonNull VH h, int pos) {
        Contact c = data.get(pos);
        h.img.setImageResource(c.avatarResId);
        h.name.setText(c.name);
        h.dob.setText(c.dob);
        h.email.setText(c.email);
    }

    @Override public int getItemCount() { return data.size(); }

    static class VH extends RecyclerView.ViewHolder {
        ImageView img; TextView name, dob, email;
        VH(View v) {
            super(v);
            img = v.findViewById(R.id.imgAvatar);
            name = v.findViewById(R.id.txtName);
            dob = v.findViewById(R.id.txtDob);
            email = v.findViewById(R.id.txtEmail);
        }
    }
}
