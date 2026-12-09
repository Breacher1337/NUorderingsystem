package com.breacher.nuorderingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ConfirmationActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_confirmation);

        TextView txtConfirmation = findViewById(R.id.txtConfirmation);
        TextView txtName = findViewById(R.id.txtName);

        String received = getIntent().getStringExtra("name");
        String name = received == null ? "Unknown" : received;

        txtConfirmation.setText(R.string.msg_registration_complete);
        txtName.setText(name);

        String summary = getString(R.string.msg_share_summary, name);

        findViewById(R.id.btnShare).setOnClickListener(v -> {
            Intent share = new Intent(Intent.ACTION_SEND);
            share.setType("text/plain");
            share.putExtra(Intent.EXTRA_TEXT, summary);
            startActivity(Intent.createChooser(share, getString(R.string.share_chooser_title)));
        });

        findViewById(R.id.btnHome).setOnClickListener(v -> {
            Intent home = new Intent(this, RegistrationActivity.class);
            home.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(home);
            finish();
        });
    }
}
