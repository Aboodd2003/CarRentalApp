package com.example.carrentalapp.data.entities;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "bookings")
public class Booking {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private String carName;
    private double pricePerDay;

    private long startMillis;
    private long endMillis;

    private long days;
    private double totalPrice;

    private String status; // ACTIVE / ENDED (مبدئياً)

    public Booking(String carName, double pricePerDay, long startMillis, long endMillis,
                   long days, double totalPrice, String status) {
        this.carName = carName;
        this.pricePerDay = pricePerDay;
        this.startMillis = startMillis;
        this.endMillis = endMillis;
        this.days = days;
        this.totalPrice = totalPrice;
        this.status = status;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getCarName() { return carName; }
    public void setCarName(String carName) { this.carName = carName; }

    public double getPricePerDay() { return pricePerDay; }
    public void setPricePerDay(double pricePerDay) { this.pricePerDay = pricePerDay; }

    public long getStartMillis() { return startMillis; }
    public void setStartMillis(long startMillis) { this.startMillis = startMillis; }

    public long getEndMillis() { return endMillis; }
    public void setEndMillis(long endMillis) { this.endMillis = endMillis; }

    public long getDays() { return days; }
    public void setDays(long days) { this.days = days; }

    public double getTotalPrice() { return totalPrice; }
    public void setTotalPrice(double totalPrice) { this.totalPrice = totalPrice; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}