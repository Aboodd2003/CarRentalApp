package com.example.carrentalapp.ui.home;

import android.os.Bundle;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

import com.example.carrentalapp.R;

public class HomeActivity extends AppCompatActivity {

    private EditText etSearch;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        etSearch = findViewById(R.id.etSearch);

        etSearch.setOnEditorActionListener((v, actionId, event) -> {
            String text = etSearch.getText().toString().trim();
            return true;
        });
    }
}