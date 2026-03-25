package com.example.carrentalapp.ui.booking;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.carrentalapp.R;
import com.example.carrentalapp.data.entities.Booking;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class BookingAdapter extends RecyclerView.Adapter<BookingAdapter.VH> {

    private final List<Booking> list = new ArrayList<>();
    private final SimpleDateFormat fmt = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault());

    public void setList(List<Booking> newList) {
        list.clear();
        if (newList != null) list.addAll(newList);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_booking, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        Booking b = list.get(position);

        h.txtCar.setText("Car: " + b.getCarName());
        h.txtStart.setText("Start: " + fmt.format(new Date(b.getStartMillis())));
        h.txtEnd.setText("End: " + fmt.format(new Date(b.getEndMillis())));
        h.txtDays.setText("Days: " + b.getDays());
        h.txtTotal.setText("Total: $" + b.getTotalPrice());
        h.txtStatus.setText("Status: " + b.getStatus());
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class VH extends RecyclerView.ViewHolder {
        TextView txtCar, txtStart, txtEnd, txtDays, txtTotal, txtStatus;

        VH(@NonNull View itemView) {
            super(itemView);
            txtCar = itemView.findViewById(R.id.txtBookingCar);
            txtStart = itemView.findViewById(R.id.txtBookingStart);
            txtEnd = itemView.findViewById(R.id.txtBookingEnd);
            txtDays = itemView.findViewById(R.id.txtBookingDays);
            txtTotal = itemView.findViewById(R.id.txtBookingTotal);
            txtStatus = itemView.findViewById(R.id.txtBookingStatus);
        }
    }
}