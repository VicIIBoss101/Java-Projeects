package My_Project.model;

import java.util.ArrayList;

public class Subject {
    static int numberOfSubjects;
    static ArrayList<String> subjectsName = new ArrayList<>();
    private static String studyYear;
    ArrayList<Float> subjectsGrades = new ArrayList<>();


    public Subject() {
        studyYear = "2027 - 2026";
        for (int i = 0; i < 5; i++) {
            subjectsName.add("Java Man");
            subjectsGrades.add(0.0f);
        }
    }

    public static String getStudyYear() {
        return studyYear;
    }

    public static int getNumberOfSubjects() {
        if (numberOfSubjects == 0) {
            int num = subjectsName.size();
            return num;
        } else {
            return numberOfSubjects;
        }
    }

    public static String[] getSubjectsArray() {
        return subjectsName.toArray(new String[0]);
    }

    public void setCourse(String studyYear, int subNum) {
        this.subjectsName = new ArrayList<>(subNum);
        this.subjectsGrades = new ArrayList<>(subNum);
        this.studyYear = studyYear;
    }

    public boolean setGrade(float grade, String subject) {
        for (int i = 0; i < subjectsName.size(); i++) {
            String tarSub = subjectsName.get(i).replace(" ", "");
            subject = subject.replace(" ", "");
            if (subject.equalsIgnoreCase(tarSub)) {
                subjectsGrades.set(i, grade);
                return true;
            }
        }
        return false;
    }


    public float getGrades(int index) {
        return subjectsGrades.get(index);
    }

    public int getGradesSize() {
        return subjectsGrades.size();
    }

}
