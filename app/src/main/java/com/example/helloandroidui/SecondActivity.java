package com.example.helloandroidui;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import android.os.Bundle;
import android.widget.TextView;

public class SecondActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        // Setup Toolbar
        Toolbar toolbar = findViewById(R.id.secondTopAppBar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Second Activity");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true); // back button
        }

        TextView textView = findViewById(R.id.secondText);
        textView.setText("This is the Second Activity!");
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
