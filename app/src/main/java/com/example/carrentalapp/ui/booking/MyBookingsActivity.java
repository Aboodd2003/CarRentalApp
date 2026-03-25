package com.example.carrentalapp.ui.booking;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.carrentalapp.R;
import com.example.carrentalapp.data.db.AppDatabase;

public class MyBookingsActivity extends AppCompatActivity {

    private BookingAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_bookings);

        RecyclerView rv = findViewById(R.id.rvBookings);
        rv.setLayoutManager(new LinearLayoutManager(this));
        adapter = new BookingAdapter();
        rv.setAdapter(adapter);

        // ✅ تحديث الحالات: أي حجز انتهى وقته => ENDED
        new Thread(() -> AppDatabase.getInstance(this)
                .bookingDao()
                .markEnded(System.currentTimeMillis())
        ).start();

        // ✅ عرض الحجوزات (LiveData)
        AppDatabase.getInstance(this)
                .bookingDao()
                .getAllBookings()
                .observe(this, bookings -> adapter.setList(bookings));
    }
}