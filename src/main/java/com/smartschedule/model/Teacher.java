package com.smartschedule.model;

public class Teacher extends Person {
    private final String department;

    public Teacher(String name, String id, String department) {
        super(name, id);
        this.department = department;
    }

    public String getDepartment() { return department; }

    @Override
    public String getDetails() {
        return "Teacher: " + name + " | ID: " + id + " | Department: " + department;
    }
}
