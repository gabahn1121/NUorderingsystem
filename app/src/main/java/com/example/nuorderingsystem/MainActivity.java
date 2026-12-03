package com.example.nuorderingsystem;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import android.content.Intent;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText username, password;
    Button btnlogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        username = findViewById(R.id.username);
        password = findViewById(R.id.password);
        btnlogin = findViewById(R.id.btnlogin);

        btnlogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String user = username.getText().toString().trim();
                String pass = password.getText().toString();

                if (user.equals("student") && pass.equals("12345")) {

                    Toast.makeText(MainActivity.this,
                            "Login Successful!",
                            Toast.LENGTH_SHORT).show();

                    Intent intent = new Intent(
                            MainActivity.this,
                            DashboardActivity.class);

                    intent.putExtra("username", user);

                    startActivity(intent);

                } else {

                    Toast.makeText(MainActivity.this,
                            "Invalid username or password!",
                            Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
