package com.example.nuorderingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class Ordersummary extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ordersummary);

        TextView txtCustomer = findViewById(R.id.txtCustomer);
        TextView txtOrder = findViewById(R.id.txtOrder);

        String username = getIntent().getStringExtra("username");
        String order = getIntent().getStringExtra("order");
        int total = getIntent().getIntExtra("total", 0);

        if (username == null || username.isEmpty()) {
            username = "Guest";
        }

        if (order == null) {
            order = "";
        }

        txtCustomer.setText("Customer: " + username);
        txtOrder.setText(order);
        TextView txtTotal = findViewById(R.id.txtTotal);
        txtTotal.setText("Total: ₱" + total);

        Button btnShare = findViewById(R.id.btnShare);

        String finalOrder = order;
        String finalUsername = username;
        btnShare.setOnClickListener(v -> {

            Intent share = new Intent(Intent.ACTION_SEND);

            share.setType("text/plain");

            share.putExtra(Intent.EXTRA_TEXT,
                    "Order Summary\n" +
                            "Customer: " + finalUsername + "\n\n" +
                            finalOrder
            );
            share.putExtra(Intent.EXTRA_TEXT,
                    "Order Summary\n" +
                            "Customer: " +finalUsername  + "\n\n" +
                            finalOrder +
                            "\nTotal: ₱" + total
            );

            startActivity(Intent.createChooser(
                    share, "Share Order"
            ));
        });
    }
}