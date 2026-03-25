package com.example.carrentalapp.ui.booking;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.carrentalapp.R;
import com.example.carrentalapp.data.dao.BookingDao;
import com.example.carrentalapp.data.db.AppDatabase;
import com.example.carrentalapp.data.entities.Booking;
import com.example.carrentalapp.utils.NotificationHelper;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.Executors;

public class ConfirmBookingActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_confirm_booking);

        // إنشاء قناة الإشعارات (مرة واحدة)
        NotificationHelper.createChannel(this);

        TextView txtCar = findViewById(R.id.txtCar);
        TextView txtStart = findViewById(R.id.txtStart);
        TextView txtEnd = findViewById(R.id.txtEnd);
        TextView txtDays = findViewById(R.id.txtDays);
        TextView txtTotal = findViewById(R.id.txtTotal);
        Button btnConfirm = findViewById(R.id.btnConfirm);

        String carName = getIntent().getStringExtra("name");
        double pricePerDay = getIntent().getDoubleExtra("pricePerDay", 0);
        long startMillis = getIntent().getLongExtra("startMillis", 0);
        long endMillis = getIntent().getLongExtra("endMillis", 0);
        long days = getIntent().getLongExtra("days", 0);
        double total = getIntent().getDoubleExtra("total", 0);

        SimpleDateFormat fmt = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault());

        txtCar.setText("Car: " + carName);
        txtStart.setText("Start: " + fmt.format(new Date(startMillis)));
        txtEnd.setText("End: " + fmt.format(new Date(endMillis)));
        txtDays.setText("Days: " + days);
        txtTotal.setText("Total: $" + total);

        BookingDao bookingDao = AppDatabase.getInstance(this).bookingDao();

        btnConfirm.setOnClickListener(v -> {
            Booking booking = new Booking(
                    carName, pricePerDay, startMillis, endMillis, days, total, "ACTIVE"
            );

            Executors.newSingleThreadExecutor().execute(() -> {
                bookingDao.insert(booking);

                runOnUiThread(() -> {
                    // جدولة الإشعارات بعد حفظ الحجز
                    scheduleNotifications(carName, endMillis);

                    Toast.makeText(this, "Booking confirmed ✅", Toast.LENGTH_SHORT).show();
                    finish();
                });
            });
        });
    }

    private void scheduleNotifications(String carName, long endMillis) {
        AlarmManager am = (AlarmManager) getSystemService(Context.ALARM_SERVICE);
        if (am == null) return;

        // 1) قبل النهاية بساعة
        long oneHourBefore = endMillis - (60 * 60 * 1000);

        if (oneHourBefore > System.currentTimeMillis()) {
            Intent i1 = new Intent(this, BookingNotificationReceiver.class);
            i1.putExtra("title", "Booking Reminder");
            i1.putExtra("message", "Your booking for " + carName + " ends in 1 hour.");

            PendingIntent p1 = PendingIntent.getBroadcast(
                    this,
                    (int) (oneHourBefore % 100000),
                    i1,
                    PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
            );

            am.setExact(AlarmManager.RTC_WAKEUP, oneHourBefore, p1);
        }

        // 2) عند النهاية
        if (endMillis > System.currentTimeMillis()) {
            Intent i2 = new Intent(this, BookingNotificationReceiver.class);
            i2.putExtra("title", "Booking Ended");
            i2.putExtra("message", "Your booking for " + carName + " has ended.");

            PendingIntent p2 = PendingIntent.getBroadcast(
                    this,
                    (int) (endMillis % 100000),
                    i2,
                    PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
            );

            am.setExact(AlarmManager.RTC_WAKEUP, endMillis, p2);
        }
    }
}