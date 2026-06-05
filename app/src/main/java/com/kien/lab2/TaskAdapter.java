package com.kien.lab2;

import android.graphics.Color;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class TaskAdapter extends RecyclerView.Adapter<TaskAdapter.TaskViewHolder> {
    private List<Task> taskList;

    public TaskAdapter(List<Task> taskList) {
        this.taskList = taskList;
    }

    @NonNull
    @Override
    public TaskViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_task, parent, false);
        return new TaskViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TaskViewHolder holder, int position) {
        Task task = taskList.get(position);

        holder.txtTask.setText(task.getTitle());
        holder.checkTask.setOnCheckedChangeListener(null);
        holder.checkTask.setChecked(task.isCompleted());
        updateUI(holder, task);

        holder.checkTask.setOnCheckedChangeListener((btn, isChecked) -> {
            task.setCompleted(isChecked);
            updateUI(holder, task);
        });

        holder.btnDelete.setOnClickListener(v -> {
            int pos = holder.getAdapterPosition();
            if (pos == RecyclerView.NO_POSITION) return;
            taskList.remove(pos);
            notifyItemRemoved(pos);
        });
    }

    @Override
    public int getItemCount() {
        return taskList.size();
    }

    private void updateUI(TaskViewHolder holder, Task task) {
        if (task.isCompleted()) {
            holder.txtTask.setTextColor(Color.GRAY);
            holder.txtTask.setPaintFlags(holder.txtTask.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
            holder.itemView.setBackgroundColor(Color.rgb(232, 245, 233));
        } else {
            holder.txtTask.setTextColor(Color.BLACK);
            holder.txtTask.setPaintFlags(holder.txtTask.getPaintFlags() & ~Paint.STRIKE_THRU_TEXT_FLAG);
            holder.itemView.setBackgroundColor(Color.WHITE);
        }
    }

    static class TaskViewHolder extends RecyclerView.ViewHolder {
        TextView txtTask;
        CheckBox checkTask;
        Button btnDelete;

        public TaskViewHolder(@NonNull View itemView) {
            super(itemView);
            txtTask = itemView.findViewById(R.id.txtTask);
            checkTask = itemView.findViewById(R.id.checkTask);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}
