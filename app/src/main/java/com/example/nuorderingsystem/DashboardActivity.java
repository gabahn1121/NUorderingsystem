package com.example.nuorderingsystem;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.content.Intent;

import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    TextView txtWelcome;
    Button btnShare;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        txtWelcome = findViewById(R.id.txtWelcome);
        btnShare = findViewById(R.id.btnShare);

        String username = getIntent().getStringExtra("username");

        if (username == null || username.isEmpty()) {
            username = "Guest";
        }

        txtWelcome.setText("Welcome, " + username + "!");

        btnShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent share = new Intent(Intent.ACTION_SEND);

                share.setType("text/plain");

                share.putExtra(Intent.EXTRA_TEXT,
                        "My order: Burger and Fries");

                startActivity(Intent.createChooser(
                        share, "Share Order"));
            }
        });
    }
}