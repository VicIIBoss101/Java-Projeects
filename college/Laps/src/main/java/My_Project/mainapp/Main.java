package My_Project.mainapp;

import My_Project.controller.ModeManager.ModeController;
import My_Project.controller.StudentController;
import My_Project.model.Student;

public class Main {

    public static void main(String[] args) {
        Student st = new Student("Ali Ahmed", 20, true);
        Student st2 = new Student("Sajad Ali", 22, true);
        Student st3 = new Student("Hassan Abbas", 22, true);
        StudentController cont = new StudentController();
        cont.assignNewStudent(st);
        cont.assignNewStudent(st2);
        cont.assignNewStudent(st3);
        ModeController.startSystem();

    }
}