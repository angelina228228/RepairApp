package com.example.repairapp;

import com.example.repairapp.model.Application;
import java.util.ArrayList;
import java.util.List;

public class ApplicationManager {
    private static ApplicationManager instance;
    private List<Application> applications;

    private ApplicationManager() {
        applications = new ArrayList<>();
    }

    public static ApplicationManager getInstance() {
        if (instance == null) {
            instance = new ApplicationManager();
        }
        return instance;
    }

    public void addApplication(Application application) {
        applications.add(application);
    }
    public List<Application> getApplications() {
        return new ArrayList<>(applications);
    }

    public List<Application> getRepairApplications() {
        List<Application> repairApps = new ArrayList<>();
        for (Application app : applications) {
            if ("repair".equals(app.getType())) {
                repairApps.add(app);
            }
        }
        return repairApps;
    }

    public List<Application> getPaintingApplications() {
        List<Application> paintingApps = new ArrayList<>();
        for (Application app : applications) {
            if ("painting".equals(app.getType())) {
                paintingApps.add(app);
            }
        }
        return paintingApps;
    }

    public int getApplicationCount() {
        return applications.size();
    }

    public int getRepairApplicationCount() {
        return getRepairApplications().size();
    }

    public int getPaintingApplicationCount() {
        return getPaintingApplications().size();
    }
}
