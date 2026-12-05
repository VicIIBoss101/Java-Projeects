package My_Project.model;

import java.util.ArrayList;

public class Subject {
    static int numberOfSubjects;
    static ArrayList<String> subjectsName = new ArrayList<>();
    private static String studyYear;
    ArrayList<Float> subjectsGrades = new ArrayList<>();


    public Subject() {
        subjectsName.add("OOP");
        for (int i = 0; i < subjectsName.size(); i++) {
            subjectsGrades.add(0.0f);
        }
    }

    public void setCourse(String studyYear, int subNum) {
        this.subjectsName = new ArrayList<>(subNum);
        this.subjectsGrades = new ArrayList<>(subNum);
        this.studyYear = studyYear;
    }

    public boolean setGrade(float grade, String subject) {
        for (int i = 0; i < subjectsName.size(); i++) {
            if (subject.equalsIgnoreCase(subjectsName.get(i))) {
                subjectsGrades.set(i, grade);
                return true;
            }
        }
        return false;
    }


    public void getGrades() {
        for (int i = 0; i < subjectsName.size() - 1; i++) {
            System.out.println(subjectsName.get(i) + ": " + subjectsGrades.get(i));
        }
    }

}
