package com.example.carrentalapp.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.example.carrentalapp.data.entities.Booking;

import java.util.List;

@Dao
public interface BookingDao {

    @Insert
    void insert(Booking booking);

    @Query("SELECT * FROM bookings ORDER BY id DESC")
    LiveData<List<Booking>> getAllBookings();

    @Query("UPDATE bookings SET status='ENDED' WHERE endMillis < :now AND status='ACTIVE'")
    void markEnded(long now);
}