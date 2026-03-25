package com.example.carrentalapp.ui.details;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.carrentalapp.R;
import com.example.carrentalapp.ui.booking.BookingActivity;
import com.google.android.material.button.MaterialButton;

public class CarDetailsActivity extends AppCompatActivity {

    private ImageView imgCarTop;
    private TextView txtTitle, txtPrice;
    private MaterialButton btnBook;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_car_details);

        imgCarTop = findViewById(R.id.imgCarTop);
        txtTitle = findViewById(R.id.txtTitle);
        txtPrice = findViewById(R.id.txtPrice);
        btnBook = findViewById(R.id.btnBook);

        String name = getIntent().getStringExtra("name");
        String model = getIntent().getStringExtra("model");
        double price = getIntent().getDoubleExtra("price", 0);
        int imageRes = getIntent().getIntExtra("imageRes", R.drawable.car_blue);

        txtTitle.setText(name + " " + model);
        txtPrice.setText("$" + price);
        imgCarTop.setImageResource(imageRes);

        btnBook.setOnClickListener(v -> {
            Intent intent = new Intent(CarDetailsActivity.this, BookingActivity.class);
            intent.putExtra("name", name + " " + model);
            intent.putExtra("price", price);
            startActivity(intent);
        });
    }
}