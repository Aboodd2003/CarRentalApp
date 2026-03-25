package com.example.carrentalapp.ui.home;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.carrentalapp.R;
import com.example.carrentalapp.data.entities.Car;
import com.example.carrentalapp.ui.details.CarDetailsActivity;

import java.util.ArrayList;
import java.util.List;

public class CarAdapter extends RecyclerView.Adapter<CarAdapter.CarVH> {

    private final List<Car> carList = new ArrayList<>();

    public void setCars(List<Car> list) {
        carList.clear();
        if (list != null) {
            carList.addAll(list);
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public CarVH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_car, parent, false);
        return new CarVH(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CarVH holder, int position) {
        Car car = carList.get(position);

        holder.txtCarName.setText(car.getName() + " " + car.getModel());
        holder.txtPrice.setText("$" + car.getPricePerDay() + " / day");

        String carName = car.getName().toLowerCase();

        if (carName.contains("bmw")) {
            holder.imgCar.setImageResource(R.drawable.car_blue);
        } else if (carName.contains("audi")) {
            holder.imgCar.setImageResource(R.drawable.car_red);
        } else if (carName.contains("toyota")) {
            holder.imgCar.setImageResource(R.drawable.car_black);
        } else {
            holder.imgCar.setImageResource(R.drawable.car_red);
        }

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(v.getContext(), CarDetailsActivity.class);
            intent.putExtra("name", car.getName());
            intent.putExtra("model", car.getModel());
            intent.putExtra("price", car.getPricePerDay());
            intent.putExtra("year", car.getYear());
            intent.putExtra("gear", car.getGear());
            intent.putExtra("seats", car.getSeats());
            intent.putExtra("available", car.isAvailable());

            if (carName.contains("bmw")) {
                intent.putExtra("imageRes", R.drawable.car_blue);
            } else if (carName.contains("audi")) {
                intent.putExtra("imageRes", R.drawable.car_red);
            } else if (carName.contains("toyota")) {
                intent.putExtra("imageRes", R.drawable.car_black);
            } else {
                intent.putExtra("imageRes", R.drawable.car_red);
            }

            v.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return carList.size();
    }

    static class CarVH extends RecyclerView.ViewHolder {
        ImageView imgCar;
        TextView txtCarName, txtPrice;

        public CarVH(@NonNull View itemView) {
            super(itemView);
            imgCar = itemView.findViewById(R.id.imgCar);
            txtCarName = itemView.findViewById(R.id.txtCarName);
            txtPrice = itemView.findViewById(R.id.txtPrice);
        }
    }
}