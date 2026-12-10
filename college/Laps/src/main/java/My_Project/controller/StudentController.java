package My_Project.controller;

import My_Project.controller.view.ViewerController;
import My_Project.model.Student;
import My_Project.model.Subject;

import java.util.ArrayList;

public class StudentController {
    private static ArrayList<Student> studentsList = new ArrayList<>();
    private static ArrayList<Subject> studentGrades = new ArrayList<>();

    private ArrayList<Student> appending = new ArrayList<>();

    public ArrayList<Student> getStudentsList() {
        return studentsList;
    }

    public void signNewStudent(String name, int age) {
        Student newSt = new Student(name, age);
        appending.add(newSt);
    }

    public void assignNewStudent(Student newSt) {
        studentsList.add(newSt);
    }

    public Student selectStudent(String name) {
        Student tar;
        for (Student indexLike : studentsList) {
            if (name.equalsIgnoreCase(indexLike.getStudentName())) {
                tar = indexLike;
                return tar;
            }
        }
        return null;
    }

    public void editInfo(Student tar, String nameUpdate, int ageUpdate, int statusUpdate) {
        if (tar == null) return;

        if (nameUpdate != null) {
            tar.editStudentInfo(nameUpdate);
        }
        if (ageUpdate != 0) {
            tar.editStudentInfo(ageUpdate);
        }
        if (statusUpdate != -1) {
            if (statusUpdate == 1) tar.editStudentInfo(true);
            else tar.editStudentInfo(false);
        }
    }

    public Student selectStudent(int index) {
        return studentsList.get(index);
    }

    public void updateStudentGrade(Student tar, String subject, float grade) {
        if (tar != null) tar.setGrade(grade, subject);
        else System.out.println("This student not int the system!!");
    }

    public String studentEvaluation(float grade) {
        if (grade >= 90)
            return "Excellent";
        if (grade >= 80)
            return "Very Good";
        if (grade >= 70)
            return "Good";
        if (grade >= 60)
            return "average";
        if (grade >= 50)
            return "Acceptable";
        else
            return "Failed";
    }

    public void printAllStudents() {
        ViewerController.printStudentsBasicInfo(studentsList);
    }
    public void printStudentsGrades(){
        ViewerController.printStudentsGrades(studentsList);
    }
}