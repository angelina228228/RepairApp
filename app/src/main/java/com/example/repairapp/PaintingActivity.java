package com.example.repairapp;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.repairapp.model.Application;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class PaintingActivity extends AppCompatActivity {

    private EditText etFirstName, etPhone, etCarModel, etProblemDescription;
    private Button btnSubmit, btnBack, btnSelectDate, btnSelectTime;
    private String selectedDate = "";
    private String selectedTime = "";
    private boolean applicationCreated = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_painting);

        initViews();
        setupClickListeners();
    }

    private void initViews() {
        etFirstName = findViewById(R.id.etFirstName);
        etPhone = findViewById(R.id.etPhone);
        etCarModel = findViewById(R.id.etCarModel);
        etProblemDescription = findViewById(R.id.etProblemDescription);
        btnSubmit = findViewById(R.id.btnSubmit);
        btnBack = findViewById(R.id.btnBack);
        btnSelectDate = findViewById(R.id.btnSelectDate);
        btnSelectTime = findViewById(R.id.btnSelectTime);
    }

    private void setupClickListeners() {
        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (applicationCreated) {
                    Toast.makeText(PaintingActivity.this,
                            "Заявка уже создана", Toast.LENGTH_SHORT).show();
                    return;
                }

                String firstName = etFirstName.getText().toString().trim();
                String phone = etPhone.getText().toString().trim();
                String carModel = etCarModel.getText().toString().trim();
                String problemDescription = etProblemDescription.getText().toString().trim();

                if (firstName.isEmpty() || phone.isEmpty() || carModel.isEmpty() || problemDescription.isEmpty() ||
                        selectedDate.isEmpty() || selectedTime.isEmpty()) {
                    Toast.makeText(PaintingActivity.this,
                            "Заполните все поля и выберите дату/время", Toast.LENGTH_SHORT).show();
                    return;
                }

                Application application = new Application(
                        generateApplicationId(),
                        "painting",
                        firstName,
                        phone,
                        carModel,
                        problemDescription,
                        getCurrentDate(),
                        selectedDate,
                        selectedTime
                );

                com.example.repairapp.ApplicationManager.getInstance().addApplication(application);
                applicationCreated = true;

                Toast.makeText(PaintingActivity.this,
                        "Заявка на покраску создана!", Toast.LENGTH_SHORT).show();

                clearForm();
            }
        });

        btnSelectDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDatePicker();
            }
        });

        btnSelectTime.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showTimePicker();
            }
        });

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    private void showDatePicker() {
        final Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(
                this,
                new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(android.widget.DatePicker view, int year, int month, int dayOfMonth) {
                        selectedDate = String.format(Locale.getDefault(), "%02d.%02d.%d", dayOfMonth, month + 1, year);
                        btnSelectDate.setText("Дата: " + selectedDate);
                    }
                },
                year, month, day
        );
        datePickerDialog.show();
    }

    private void showTimePicker() {
        final Calendar calendar = Calendar.getInstance();
        int hour = calendar.get(Calendar.HOUR_OF_DAY);
        int minute = calendar.get(Calendar.MINUTE);

        TimePickerDialog timePickerDialog = new TimePickerDialog(
                this,
                new TimePickerDialog.OnTimeSetListener() {
                    @Override
                    public void onTimeSet(android.widget.TimePicker view, int hourOfDay, int minute) {
                        selectedTime = String.format(Locale.getDefault(), "%02d:%02d", hourOfDay, minute);
                        btnSelectTime.setText("Время: " + selectedTime);
                    }
                },
                hour, minute, true
        );
        timePickerDialog.show();
    }

    private String generateApplicationId() {
        SharedPreferences sharedPref = getSharedPreferences("app_prefs", MODE_PRIVATE);
        int lastId = sharedPref.getInt("last_application_id", 0);
        int newId = lastId + 1;
        sharedPref.edit().putInt("last_application_id", newId).apply();
        return String.format("%06d", newId);
    }

    private String getCurrentDate() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy HH:mm", Locale.getDefault());
        return sdf.format(new Date());
    }

    private void clearForm() {
        etFirstName.setText("");
        etPhone.setText("");
        etCarModel.setText("");
        etProblemDescription.setText("");
        btnSelectDate.setText("Выберите дату");
        btnSelectTime.setText("Выберите время");
        selectedDate = "";
        selectedTime = "";
        etFirstName.requestFocus();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        applicationCreated = false;
    }
}
