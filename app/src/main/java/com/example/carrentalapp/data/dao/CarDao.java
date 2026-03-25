package com.example.carrentalapp.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.carrentalapp.data.entities.Car;

import java.util.List;

@Dao
public interface CarDao {

    @Insert
    void insert(Car car);

    @Insert
    void insertAll(List<Car> cars);

    @Update
    void update(Car car);

    @Delete
    void delete(Car car);

    @Query("SELECT * FROM cars ORDER BY id DESC")
    LiveData<List<Car>> getAllCars();

    @Query("SELECT * FROM cars WHERE category = :category")
    LiveData<List<Car>> getCarsByCategory(String category);

    @Query("SELECT * FROM cars WHERE name LIKE '%' || :q || '%' OR model LIKE '%' || :q || '%'")
    LiveData<List<Car>> searchCars(String q);
    @Query("SELECT COUNT(*) FROM cars")
    int countCars();



}