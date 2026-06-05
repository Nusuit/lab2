package com.kien.lab2;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import android.view.animation.Animation;
import android.view.animation.AnimationUtils;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.snackbar.Snackbar;

import java.util.ArrayList;
import java.util.Calendar;

public class MainActivity extends AppCompatActivity implements FirstFragment.OnMessageSendListener {

    EditText edtTask;
    Button btnAdd, btnAddFragment, btnReplace, btnBack;
    RecyclerView recyclerTasks;

    TaskAdapter adapter;
    ArrayList<Task> taskList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtTask = findViewById(R.id.edtTask);
        btnAdd = findViewById(R.id.btnAdd);
        btnAddFragment = findViewById(R.id.btnAddFragment);
        btnReplace = findViewById(R.id.btnReplace);
        btnBack = findViewById(R.id.btnBack);
        recyclerTasks = findViewById(R.id.recyclerTasks);

        taskList = new ArrayList<>();
        adapter = new TaskAdapter(taskList);

        recyclerTasks.setLayoutManager(new LinearLayoutManager(this));
        recyclerTasks.setAdapter(adapter);

        // ADD TASK
        btnAdd.setOnClickListener(v -> {
            String name = edtTask.getText().toString().trim();
            if (!name.isEmpty()) {
                taskList.add(new Task(name));
                adapter.notifyItemInserted(taskList.size() - 1);
                edtTask.setText("");
                Snackbar.make(recyclerTasks, "Task added", Snackbar.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Please enter a task", Toast.LENGTH_SHORT).show();
            }
        });

        // ADD FRAGMENT
        btnAddFragment.setOnClickListener(v -> {
            FirstFragment fragment = FirstFragment.newInstance("Hello from Activity");
            getSupportFragmentManager().beginTransaction()
                    .add(R.id.fragmentContainer, fragment)
                    .addToBackStack(null)
                    .commit();
        });

        btnReplace.setOnClickListener(v -> {
            getSupportFragmentManager().beginTransaction()
                    .setCustomAnimations(android.R.anim.fade_in, android.R.anim.fade_out)
                    .replace(R.id.fragmentContainer, new SecondFragment())
                    .addToBackStack(null)
                    .commit();
        });


        Button btnFade = findViewById(R.id.btnFade);
        Button btnScale = findViewById(R.id.btnScale);
        Button btnRotate = findViewById(R.id.btnRotate);
        Button btnTranslate = findViewById(R.id.btnTranslate);

        Animation fade = AnimationUtils.loadAnimation(this, R.anim.fade_in);
        Animation scale = AnimationUtils.loadAnimation(this, R.anim.scale);
        Animation rotate = AnimationUtils.loadAnimation(this, R.anim.rotate);
        Animation translate = AnimationUtils.loadAnimation(this, R.anim.translate);

        btnFade.setOnClickListener(v -> recyclerTasks.startAnimation(fade));
        btnScale.setOnClickListener(v -> recyclerTasks.startAnimation(scale));
        btnRotate.setOnClickListener(v -> recyclerTasks.startAnimation(rotate));
        btnTranslate.setOnClickListener(v -> recyclerTasks.startAnimation(translate));

        findViewById(R.id.btnToast).setOnClickListener(v ->
                Toast.makeText(this, "This is a Toast message", Toast.LENGTH_SHORT).show());

        findViewById(R.id.btnSnackbar).setOnClickListener(v ->
                Snackbar.make(v, "Task list Snackbar", Snackbar.LENGTH_LONG)
                        .setAction("Undo", actionView ->
                                Toast.makeText(this, "Undo clicked", Toast.LENGTH_SHORT).show())
                        .show());

        findViewById(R.id.btnDialog).setOnClickListener(v ->
                new AlertDialog.Builder(this)
                        .setTitle("Confirmation")
                        .setMessage("Do you want to clear all tasks?")
                        .setPositiveButton("Yes", (dialog, which) -> {
                            taskList.clear();
                            adapter.notifyDataSetChanged();
                            Toast.makeText(this, "All tasks cleared", Toast.LENGTH_SHORT).show();
                        })
                        .setNegativeButton("No", null)
                        .show());

        findViewById(R.id.btnDatePicker).setOnClickListener(v -> {
            Calendar calendar = Calendar.getInstance();
            new DatePickerDialog(this,
                    (view, year, month, dayOfMonth) ->
                            Toast.makeText(this,
                                    dayOfMonth + "/" + (month + 1) + "/" + year,
                                    Toast.LENGTH_SHORT).show(),
                    calendar.get(Calendar.YEAR),
                    calendar.get(Calendar.MONTH),
                    calendar.get(Calendar.DAY_OF_MONTH))
                    .show();
        });

        findViewById(R.id.btnTimePicker).setOnClickListener(v -> {
            Calendar calendar = Calendar.getInstance();
            new TimePickerDialog(this,
                    (view, hourOfDay, minute) ->
                            Toast.makeText(this,
                                    hourOfDay + ":" + String.format("%02d", minute),
                                    Toast.LENGTH_SHORT).show(),
                    calendar.get(Calendar.HOUR_OF_DAY),
                    calendar.get(Calendar.MINUTE),
                    true)
                    .show();
        });

        findViewById(R.id.btnDialogFragment).setOnClickListener(v ->
                new MyDialogFragment().show(getSupportFragmentManager(), "my_dialog"));

        // BACK
        btnBack.setOnClickListener(v ->
                getSupportFragmentManager().popBackStack());
    }


    // RECEIVE FROM FRAGMENT
    @Override
    public void onMessageSend(String message) {
        SecondFragment fragment = new SecondFragment();
        Bundle bundle = new Bundle();
        bundle.putString("data", message);
        fragment.setArguments(bundle);

        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragmentContainer, fragment)
                .addToBackStack(null)
                .commit();
    }
}
