package com.example.repairapp;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.repairapp.model.Application;
import java.util.ArrayList;
import java.util.List;

public class StatisticsActivity extends AppCompatActivity {

    private ListView lvApplications;
    private Button btnBack;
    private TextView tvStatsInfo;
    private ArrayAdapter<String> adapter;
    private List<String> applicationStrings;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_statistics);

        initViews();
        setupApplicationsList();
        setupClickListeners();
    }

    private void initViews() {
        lvApplications = findViewById(R.id.lvApplications);
        btnBack = findViewById(R.id.btnBack);
        tvStatsInfo = findViewById(R.id.tvStatsInfo);
        applicationStrings = new ArrayList<>();
    }

    private void setupApplicationsList() {
        List<Application> applications = com.example.repairapp.ApplicationManager.getInstance().getApplications();

        applicationStrings.clear();
        for (Application app : applications) {
            applicationStrings.add(app.toString());
        }

        if (applicationStrings.isEmpty()) {
            applicationStrings.add("Заявок пока нет");
            tvStatsInfo.setText("Всего заявок: 0\nРемонтов: 0\nПокрасок: 0");
        } else {
            // Обновляем информацию о количестве заявок
            int totalCount = com.example.repairapp.ApplicationManager.getInstance().getApplicationCount();
            int repairCount = com.example.repairapp.ApplicationManager.getInstance().getRepairApplicationCount();
            int paintingCount = com.example.repairapp.ApplicationManager.getInstance().getPaintingApplicationCount();

            tvStatsInfo.setText("Всего заявок: " + totalCount +
                    "\nРемонтов: " + repairCount +
                    "\nПокрасок: " + paintingCount);
        }

        adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                applicationStrings
        );
        lvApplications.setAdapter(adapter);
    }

    private void setupClickListeners() {
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        setupApplicationsList();
    }
}
