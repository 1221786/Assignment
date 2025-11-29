package com.example.trip;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class TripAdapter extends RecyclerView.Adapter<TripAdapter.TripViewHolder> {

    private List<Trip> tripList;
    private OnTripItemClickListener mListener;

    public TripAdapter(List<Trip> tripList, OnTripItemClickListener listener) {
        this.tripList = tripList;
        this.mListener = listener;
    }

    @Override
    public TripViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.trip_item, parent, false);
        return new TripViewHolder(view);
    }


    @Override
    public void onBindViewHolder(TripViewHolder holder, int position) {
        Trip trip = tripList.get(position);

        if (trip != null) {
            holder.tripName.setText(trip.getFrom() + " → " + trip.getTo());
            holder.tripDate.setText(trip.getDate());
            holder.tripTime.setText(trip.getTime());

            // تأكد من أن الصورة موجودة قبل التعيين
            if (trip.getImageResource() != 0) {
                holder.tripImage.setImageResource(trip.getImageResource());
            }

            // إضافة الـ tripType
            if (trip.getTripType() != null) {
                holder.tripType.setText(trip.getTripType());
            } else {
                holder.tripType.setText("Busines");
            }

            holder.editIcon.setOnClickListener(v -> mListener.onEditClick(position));
            holder.deleteIcon.setOnClickListener(v -> mListener.onDeleteClick(position));
            holder.itemView.setOnClickListener(v -> mListener.onTripClick(position));
        }
    }


    @Override
    public int getItemCount() {
        return tripList.size();
    }

    public static class TripViewHolder extends RecyclerView.ViewHolder {

        public TextView tripName;
        public TextView tripDate;
        public TextView tripTime;
        public TextView tripType;
        public ImageView tripImage;
        public ImageView editIcon;
        public ImageView deleteIcon;

        public TripViewHolder(View itemView) {
            super(itemView);
            tripName = itemView.findViewById(R.id.tripName);
            tripDate = itemView.findViewById(R.id.tripDate);
            tripTime = itemView.findViewById(R.id.tripTime);
            tripType = itemView.findViewById(R.id.tripType);
            tripImage = itemView.findViewById(R.id.tripImage);
            editIcon = itemView.findViewById(R.id.editIcon);
            deleteIcon = itemView.findViewById(R.id.deleteIcon);
        }
    }

    public interface OnTripItemClickListener {
        void onEditClick(int position);
        void onDeleteClick(int position);
        void onTripClick(int position);
    }
}
