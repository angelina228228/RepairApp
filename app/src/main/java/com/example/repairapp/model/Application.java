package com.example.repairapp.model;

public class Application {
    private String id;
    private String type;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String carModel;
    private String message;
    private String problemDescription;
    private String date;
    private String appointmentDate;
    private String appointmentTime;

    public Application() {
    }

    public Application(String id, String type, String firstName, String lastName, String email, String message, String date) {
        this.id = id;
        this.type = type;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.message = message;
        this.date = date;
    }

    public Application(String id, String type, String firstName, String phone, String carModel, String problemDescription, String date, String appointmentDate, String appointmentTime) {
        this.id = id;
        this.type = type;
        this.firstName = firstName;
        this.phone = phone;
        this.carModel = carModel;
        this.problemDescription = problemDescription;
        this.date = date;
        this.appointmentDate = appointmentDate;
        this.appointmentTime = appointmentTime;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getCarModel() { return carModel; }
    public void setCarModel(String carModel) { this.carModel = carModel; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public String getProblemDescription() { return problemDescription; }
    public void setProblemDescription(String problemDescription) { this.problemDescription = problemDescription; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getAppointmentDate() { return appointmentDate; }
    public void setAppointmentDate(String appointmentDate) { this.appointmentDate = appointmentDate; }

    public String getAppointmentTime() { return appointmentTime; }
    public void setAppointmentTime(String appointmentTime) { this.appointmentTime = appointmentTime; }

    @Override
    public String toString() {
        if ("repair".equals(type)) {
            return "🔧 Заявка " + id + " - " + firstName + " " + lastName + " (" + date + ")";
        } else {
            return "🎨 Покраска " + id + " - " + firstName + " (" + appointmentDate + " " + appointmentTime + ")";
        }
    }
}
