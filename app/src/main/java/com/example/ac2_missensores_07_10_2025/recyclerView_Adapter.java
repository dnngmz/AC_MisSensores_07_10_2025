package com.example.ac2_missensores_07_10_2025;

import android.content.Context;
import android.hardware.Sensor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class recyclerView_Adapter extends RecyclerView.Adapter<recyclerView_Adapter.ViewHolder>{
    private List<Sensor> listaSensores;
    private LayoutInflater mInflater;
    private ItemClickListener mClickListener;

    // data is passed into the constructor
    recyclerView_Adapter(Context context, List<Sensor> listaSensores) {
        this.mInflater = LayoutInflater.from(context);
        this.listaSensores = listaSensores;
    }

    // inflates the row layout from xml when needed
    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = mInflater.inflate(R.layout.recyclerview_item, parent, false);
        return new ViewHolder(view);
    }

    // binds the data to the TextView in each row
    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        Sensor sensor = listaSensores.get(position);
        holder.tvSensorName.setText(sensor.getName());
        holder.tvSensorType.setText("Tipo: " + sensor.getType());
        holder.tvSensorVendor.setText("Fabricante: " + sensor.getVendor());
        holder.tvSensorPotencia.setText("Potencia: " + sensor.getPower());
    }

    // total number of rows
    @Override
    public int getItemCount() {
        return listaSensores.size();
    }


    // stores and recycles views as they are scrolled off screen
    public class ViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        TextView tvSensorName;
        TextView tvSensorType;
        TextView tvSensorVendor;
        TextView tvSensorPotencia;

        ViewHolder(View itemView) {
            super(itemView);
            tvSensorName = itemView.findViewById(R.id.tvSensorName);
            tvSensorType = itemView.findViewById(R.id.tvSensorType);
            tvSensorVendor = itemView.findViewById(R.id.tvSensorVendor);
            tvSensorPotencia = itemView.findViewById(R.id.tvSensorPotencia);
            itemView.setOnClickListener(this);
        }

        @Override
        public void onClick(View view) {
            if (mClickListener != null) mClickListener.onItemClick(view, getAdapterPosition());
        }
    }

    // convenience method for getting data at click position
    //String getItem(int id) {
        //return listaSensores.get(id);
    //}

    // allows clicks events to be caught
    void setClickListener(ItemClickListener itemClickListener) {
        this.mClickListener = itemClickListener;
    }

    // parent activity will implement this method to respond to click events
    public interface ItemClickListener {
        void onItemClick(View view, int position);
    }
}
