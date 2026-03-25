package com.example.carrentalapp.data.entities;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "cars")
public class Car {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private String name;        // اسم السيارة
    private String model;       // الموديل
    private String category;    // التصنيف (SUV, اقتصادي...)
    private double pricePerDay; // السعر اليومي
    private int year;           // سنة الصنع
    private String gear;        // اوتوماتيك / عادي
    private int seats;          // عدد الركاب
    private boolean available;  // متوفرة ولا لا
    private String imageUrl;    // رابط/اسم صورة (لاحقاً)

    public Car(String name, String model, String category, double pricePerDay,
               int year, String gear, int seats, boolean available, String imageUrl) {
        this.name = name;
        this.model = model;
        this.category = category;
        this.pricePerDay = pricePerDay;
        this.year = year;
        this.gear = gear;
        this.seats = seats;
        this.available = available;
        this.imageUrl = imageUrl;
    }

    // ===== Getters & Setters =====

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public double getPricePerDay() { return pricePerDay; }
    public void setPricePerDay(double pricePerDay) { this.pricePerDay = pricePerDay; }

    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }

    public String getGear() { return gear; }
    public void setGear(String gear) { this.gear = gear; }

    public int getSeats() { return seats; }
    public void setSeats(int seats) { this.seats = seats; }

    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
}