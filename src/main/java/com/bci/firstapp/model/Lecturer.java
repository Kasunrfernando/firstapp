package com.bci.firstapp.model;

public class Lecturer {
    private int id;
    private String name;
    private String department;
    private String email;

    public Lecturer(int id, String name, String department, String email) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.email = email;
    }

    public int getId() { 
        return id; 
    }
    
    public String getName() { 
        return name; 
    }
    
    public String getDepartment() { 
        return department; 
    }
    
    public String getEmail() { 
        return email; 
    }
}