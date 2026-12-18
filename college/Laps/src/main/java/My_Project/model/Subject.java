package My_Project.model;

import java.util.ArrayList;

public class Subject {
    static int numberOfSubjects;
    static ArrayList<String> subjectsName = new ArrayList<>(5);
    private static String studyYear;

    static {
        subjectsName.add("Math");
        subjectsName.add("Java");
        subjectsName.add("Database");
        subjectsName.add("Networks");
        subjectsName.add("OS");
        studyYear = "2027 - 2026";
    }

    ArrayList<Float> subjectsGrades = new ArrayList<>(1);

    {
        subjectsGrades.add(77.3f);
        subjectsGrades.add(88.3f);
        subjectsGrades.add(85.3f);
        subjectsGrades.add(95.3f);
        subjectsGrades.add(78.6f);
    }


    public Subject(boolean isNew) {
        if (isNew) {
            for (int i = 0; i < subjectsName.size(); i++) {
                subjectsGrades.set(i, 0.0f);
            }
        }
    }

    public static String getStudyYear() {
        return studyYear;
    }

    public static int getNumberOfSubjects() {
        if (numberOfSubjects == 0) {
            return subjectsName.size();
        } else {
            return numberOfSubjects;
        }
    }

    public static String[] getSubjectsArray() {
        return subjectsName.toArray(new String[0]);
    }

    public void setCourse(String studyYear, int subNum) {
        subjectsName = new ArrayList<>(subNum);
        this.subjectsGrades = new ArrayList<>(subNum);
        Subject.studyYear = studyYear;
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

    public void setAcademicYear(String[] subs, String year) {
        studyYear = year;
        subjectsName.clear();
        subjectsGrades.clear();
        for (String sub : subs) {
            subjectsName.add(sub);
            subjectsGrades.add(0.0f);
        }
    }

    public String getAcademicYear() {
        return studyYear;
    }

    protected void resetGrades() {
        subjectsGrades.clear();
        for (int i = 0; i < subjectsName.size(); i++) {
            subjectsGrades.add(0.0f);
        }
    }
}

