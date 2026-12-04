package com.example.nuorderingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        TextView txtWelcome = findViewById(R.id.txtWelcome);

        String username = getIntent().getStringExtra("username");

        if (username == null || username.isEmpty()) {
            username = "Guest";
        }

        txtWelcome.setText("Welcome, " + username + "!");

        CheckBox sisig = findViewById(R.id.sisigbox);
        CheckBox adobo = findViewById(R.id.adobobox);
        CheckBox chicken = findViewById(R.id.chickenbox);
        CheckBox siomai = findViewById(R.id.siomaibox);
        CheckBox chopsuey = findViewById(R.id.chopsueybox);
        CheckBox bacsilog = findViewById(R.id.bacsilogbox);

        Button btnViewOrder = findViewById(R.id.btnViewOrder);

        String finalUsername = username;
        btnViewOrder.setOnClickListener(v -> {
            int total = 0;

            String order = "";

            if (sisig.isChecked()) {
                order += "Sisig - ₱80\n";
                total += 80;
            }

            if (adobo.isChecked()) {
                order += "Adobo - ₱70\n";
                total += 70;
            }

            if (chicken.isChecked()) {
                order += "Chicken - ₱60\n";
                total += 60;
            }

            if (siomai.isChecked()) {
                order += "Siomai - ₱45\n";
                total += 45;
            }

            if (chopsuey.isChecked()) {
                order += "Chopsuey - ₱65\n";
                total += 65;
            }

            if (bacsilog.isChecked()) {
                order += "BacSilog - ₱90\n";
                total += 90;
            }

            if (order.isEmpty()) {

                Toast.makeText(this,
                        "Please select your food!",
                        Toast.LENGTH_SHORT).show();

            } else {

                Intent intent = new Intent(
                        DashboardActivity.this,
                        Ordersummary.class
                );

                intent.putExtra("username", finalUsername);
                intent.putExtra("order", order);
                intent.putExtra("total", total);

                startActivity(intent);
            }
        });
    }
}