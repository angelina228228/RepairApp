package com.example.repairapp;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.repairapp.model.Application;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class CreateApplicationActivity extends AppCompatActivity {

    private EditText etFirstName, etLastName, etEmail, etMessage;
    private Button btnSubmit, btnBack;
    private boolean applicationCreated = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_application);

        initViews();
        setupClickListeners();
    }

    private void initViews() {
        etFirstName = findViewById(R.id.etFirstName);
        etLastName = findViewById(R.id.etLastName);
        etEmail = findViewById(R.id.etEmail);
        etMessage = findViewById(R.id.etMessage);
        btnSubmit = findViewById(R.id.btnSubmit);
        btnBack = findViewById(R.id.btnBack);
    }

    private void setupClickListeners() {
        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (applicationCreated) {
                    Toast.makeText(CreateApplicationActivity.this,
                            "Заявка уже создана", Toast.LENGTH_SHORT).show();
                    return;
                }

                String firstName = etFirstName.getText().toString().trim();
                String lastName = etLastName.getText().toString().trim();
                String email = etEmail.getText().toString().trim();
                String message = etMessage.getText().toString().trim();

                if (firstName.isEmpty() || lastName.isEmpty() || email.isEmpty() || message.isEmpty()) {
                    Toast.makeText(CreateApplicationActivity.this,
                            "Заполните все поля", Toast.LENGTH_SHORT).show();
                    return;
                }

                Application application = new Application(
                        generateApplicationId(),
                        "repair",
                        firstName,
                        lastName,
                        email,
                        message,
                        getCurrentDate()
                );

                com.example.repairapp.ApplicationManager.getInstance().addApplication(application);
                applicationCreated = true;

                Toast.makeText(CreateApplicationActivity.this,
                        "Заявка создана!", Toast.LENGTH_SHORT).show();

                clearForm();
            }
        });

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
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
        return sdf.
                format(new Date());
    }

    private void clearForm() {
        etFirstName.setText("");
        etLastName.setText("");
        etEmail.setText("");
        etMessage.setText("");
        etFirstName.requestFocus();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        applicationCreated = false;
    }
}
