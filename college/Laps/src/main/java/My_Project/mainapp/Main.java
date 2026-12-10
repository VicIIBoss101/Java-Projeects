package My_Project.mainapp;

import My_Project.controller.ModeManager.ModeController;
import My_Project.controller.StudentController;
import My_Project.model.Student;

import java.util.Scanner;

public class Main {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        Student st = new Student("Ali", 20, "2027 - 2026", true);
        Student st2 = new Student("Sami", 22, "2027 - 2026", true);
        StudentController cont = new StudentController();
        cont.assignNewStudent(st);
        cont.assignNewStudent(st2);
        ModeController.startSystem();

    }
}