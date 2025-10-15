package com.JobPortalSystem;
import java.io.Serializable;

public class User implements Serializable {
    private String userId,name,email;
    private boolean isEmployer;

    //Constructor to initialize values.
    public User(String userId, String name, String email, boolean isEmployer) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.isEmployer = isEmployer;
    }

    public String getUserId() { return userId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public boolean isEmployer() { return isEmployer; }

    @Override
    public String toString() {
        return "User ID: " + userId + ", Name: " + name + ", Email: " + email + ", Type: " + (isEmployer ? "Employer" : "Candidate");
    }
}

