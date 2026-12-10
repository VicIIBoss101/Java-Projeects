package My_Project.model;

import java.util.ArrayList;

public class Student {
    private static String regYear;
    ArrayList<Subject> subjects = new ArrayList<>();
    private String name;
    private int age;
    private boolean status = false;
    private Subject stgr;

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public Student(String name, int age, String regYear, boolean status) {
        this(name, age);
        this.regYear = regYear;
        this.status = status;
        stgr = new Subject();
    }

    public void setGrade(float grade, String subject) {
        if (stgr.setGrade(grade, subject)) {
            System.out.println("added");
        } else {
            System.out.println("Something went wrong!!");
        }

    }

    public void editStudentInfo(String name) {
        this.name = name;
    }

    public void editStudentInfo(int age) {
        this.age = age;
    }

    public void editStudentInfo(boolean status) {
        this.status = status;
    }

    public String getStudentName() {
        return name;
    }

    public void printInfo() {
        System.out.println("Name: " + name + "\ngrade");
        stgr.getGrades();

    }


}
