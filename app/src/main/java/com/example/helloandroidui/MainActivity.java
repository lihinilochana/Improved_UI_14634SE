package com.example.helloandroidui;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    EditText nameInput;
    Button clickMeBtn, openSecondBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Setup Toolbar
        Toolbar toolbar = findViewById(R.id.topAppBar);
        setSupportActionBar(toolbar);

        nameInput = findViewById(R.id.nameInput);
        clickMeBtn = findViewById(R.id.clickMeBtn);
        openSecondBtn = findViewById(R.id.openSecondBtn);

        // Toast button
        clickMeBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String name = nameInput.getText().toString().trim();
                if (name.isEmpty()) name = "Guest";
                Toast.makeText(MainActivity.this,
                        "Hello Welcome, " + name + "!", Toast.LENGTH_SHORT).show();
            }
        });

        // Open second activity
        openSecondBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this, SecondActivity.class);
                startActivity(intent);
            }
        });
    }
}

