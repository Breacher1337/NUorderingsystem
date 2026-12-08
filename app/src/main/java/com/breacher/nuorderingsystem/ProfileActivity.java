package com.breacher.nuorderingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        TextView txtName = findViewById(R.id.txtName);
        TextView txtAddress = findViewById(R.id.txtAddress);
        TextView txtEmail = findViewById(R.id.txtEmail);
        TextView txtContact = findViewById(R.id.txtContact);
        Button btnConfirm = findViewById(R.id.btnConfirm);

        Bundle b = getIntent().getExtras();
        if (b == null) {
            finish();
            return;
        }

        String name = b.getString("name", "");
        String address = b.getString("address", "");
        String email = b.getString("email", "");
        String contact = b.getString("contact", "");

        txtName.setText(name);
        txtAddress.setText(address);
        txtEmail.setText(email);
        txtContact.setText(contact);

        btnConfirm.setOnClickListener(v -> {
            Intent i = new Intent(this, ConfirmationActivity.class);
            i.putExtra("name", name);
            startActivity(i);
        });
    }
}
