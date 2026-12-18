package My_Project.model;

import java.util.ArrayList;

public class Student {
    private static String regYear;
    private static int IDCounter = 100;
    private static int password = 001;
    ArrayList<Subject> subjects = new ArrayList<>();
    private int ID;
    private String name;
    private int age;
    private boolean status = false;
    private Subject stgr;

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
        this.ID = IDCounter + 1;
        IDCounter += 1;
    }

    public Student(String name, int age, boolean status, boolean isNew) {
        this(name, age);
        this.status = status;
        stgr = new Subject(isNew);
        regYear = stgr.getAcademicYear();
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

    public int getID() {
        return ID;
    }

    public int getAge() {
        return age;
    }

    public boolean getStatus() {
        return status;
    }


    public float getGrade(int index) {
        if (index >= 0 && index < stgr.getGradesSize()) {
            return stgr.getGrades(index);
        }
        return -1f;
    }

    public void resetStudentGrades() {
        if (stgr != null) {
            stgr.resetGrades();
        }
    }
}
