package com.example.carrentalapp.ui.booking;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.carrentalapp.R;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class BookingActivity extends AppCompatActivity {

    private TextView txtCarInfo, txtPricePerDay, txtStart, txtEnd, txtDays, txtTotal;
    private Button btnPickStart, btnPickEnd, btnConfirm;

    private String carName;
    private double pricePerDay;

    private Calendar startCal = null;
    private Calendar endCal = null;

    private long calculatedDays = 0;
    private double calculatedTotal = 0;

    private final SimpleDateFormat fmt =
            new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking);

        txtCarInfo = findViewById(R.id.txtCarInfo);
        txtPricePerDay = findViewById(R.id.txtPricePerDay);
        txtStart = findViewById(R.id.txtStart);
        txtEnd = findViewById(R.id.txtEnd);
        txtDays = findViewById(R.id.txtDays);
        txtTotal = findViewById(R.id.txtTotal);

        btnPickStart = findViewById(R.id.btnPickStart);
        btnPickEnd = findViewById(R.id.btnPickEnd);
        btnConfirm = findViewById(R.id.btnConfirm);

        // استقبال بيانات السيارة
        carName = getIntent().getStringExtra("name");
        pricePerDay = getIntent().getDoubleExtra("price", 0);

        txtCarInfo.setText("Car: " + carName);
        txtPricePerDay.setText("Price per day: $" + pricePerDay);

        btnPickStart.setOnClickListener(v -> pickDateTime(true));
        btnPickEnd.setOnClickListener(v -> pickDateTime(false));

        btnConfirm.setOnClickListener(v -> {

            if (startCal == null || endCal == null) {
                Toast.makeText(this, "Please select start and end date",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            if (!endCal.after(startCal)) {
                Toast.makeText(this,
                        "End date must be after start date",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            Intent intent =
                    new Intent(BookingActivity.this, ConfirmBookingActivity.class);

            intent.putExtra("name", carName);
            intent.putExtra("pricePerDay", pricePerDay);
            intent.putExtra("startMillis", startCal.getTimeInMillis());
            intent.putExtra("endMillis", endCal.getTimeInMillis());
            intent.putExtra("days", calculatedDays);
            intent.putExtra("total", calculatedTotal);

            startActivity(intent);
        });
    }

    private void pickDateTime(boolean isStart) {

        Calendar now = Calendar.getInstance();

        DatePickerDialog dp = new DatePickerDialog(
                this,
                (view, year, month, dayOfMonth) -> {

                    Calendar picked = Calendar.getInstance();
                    picked.set(Calendar.YEAR, year);
                    picked.set(Calendar.MONTH, month);
                    picked.set(Calendar.DAY_OF_MONTH, dayOfMonth);

                    TimePickerDialog tp = new TimePickerDialog(
                            this,
                            (timeView, hourOfDay, minute) -> {

                                picked.set(Calendar.HOUR_OF_DAY, hourOfDay);
                                picked.set(Calendar.MINUTE, minute);

                                if (isStart) {
                                    startCal = picked;
                                    txtStart.setText(
                                            "Start: " +
                                                    fmt.format(startCal.getTime()));
                                } else {
                                    endCal = picked;
                                    txtEnd.setText(
                                            "End: " +
                                                    fmt.format(endCal.getTime()));
                                }

                                updateTotal();
                            },
                            now.get(Calendar.HOUR_OF_DAY),
                            now.get(Calendar.MINUTE),
                            true
                    );

                    tp.show();
                },
                now.get(Calendar.YEAR),
                now.get(Calendar.MONTH),
                now.get(Calendar.DAY_OF_MONTH)
        );

        dp.show();
    }

    private void updateTotal() {

        if (startCal == null || endCal == null) return;

        long diffMillis =
                endCal.getTimeInMillis() - startCal.getTimeInMillis();

        if (diffMillis <= 0) return;

        long hours = diffMillis / (1000 * 60 * 60);
        long days = hours / 24;

        if (hours % 24 != 0) days++;

        calculatedDays = days;
        calculatedTotal = days * pricePerDay;

        txtDays.setText("Days: " + days);
        txtTotal.setText("Total: $" + calculatedTotal);
    }
}