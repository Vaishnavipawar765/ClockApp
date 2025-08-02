package com.example.clockapp;



import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class AlarmAdapter extends RecyclerView.Adapter<AlarmAdapter.AlarmViewHolder> {

    private Context context;
    private List<AlarmItem> alarmList;

    public AlarmAdapter(Context context, List<AlarmItem> alarmList) {
        this.context = context;
        this.alarmList = alarmList;
    }

    @NonNull
    @Override
    public AlarmViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.alarm_item, parent, false);
        return new AlarmViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AlarmViewHolder holder, int position) {
        AlarmItem alarm = alarmList.get(position);
        holder.alarmText.setText(alarm.getTime());

        // Set toggle icon based on state
        if (alarm.isOn()) {
            holder.toggleIcon.setImageResource(R.drawable.ic_toggle_on);
        } else {
            holder.toggleIcon.setImageResource(R.drawable.ic_toggle_off);
        }

        // Toggle state on icon click
        holder.toggleIcon.setOnClickListener(v -> {
            boolean currentState = alarm.isOn();
            alarm.setOn(!currentState); // Toggle state
            notifyItemChanged(position); // Refresh this item
        });
    }

    @Override
    public int getItemCount() {
        return alarmList.size();
    }

    public static class AlarmViewHolder extends RecyclerView.ViewHolder {
        TextView alarmText;
        ImageView toggleIcon;

        public AlarmViewHolder(@NonNull View itemView) {
            super(itemView);
            alarmText = itemView.findViewById(R.id.alarmText);
            toggleIcon = itemView.findViewById(R.id.toggleIcon);
        }
    }
}
