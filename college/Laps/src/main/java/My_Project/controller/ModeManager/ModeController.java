package My_Project.controller.ModeManager;

import My_Project.controller.StudentController;
import My_Project.controller.view.ViewerController;
import My_Project.model.Student;

import java.util.Scanner;

public class ModeController {
    public static final StudentController stController = new StudentController();
    public static final Scanner input = new Scanner(System.in);

    public static void startSystem() {
        while (true) {
            ViewerController.mainSystemMenu();
            System.out.print("\nEnter your Choice: ");
            int choice = raedInt();

            switch (choice) {
                case 1:
                    StudentModeController studentMode = new StudentModeController();
                    studentMode.start();
                    break;
                case 2:
                    TeacherModeController teacherMode = new TeacherModeController();
                    teacherMode.start();
                    break;
                case 3:
                    System.out.print("Enter The Manager Password: ");
                    int pass = raedInt();
                    ManagerModeController manager = new ManagerModeController();
                    manager.start(pass);
                    break;
                case 4:
                    System.out.println("Shutdown The System");
                    return;
                default:
                    System.out.println("Wrong Number Entered!!");
                    break;
            }
        }
    }

    public static Student searchStudent() {
        ViewerController.studentSearchMenu();
        String name = null;
        int id = 0;
        System.out.print("Enter The Search Type: ");
        int type = raedInt();
        switch (type) {
            case 1:
                System.out.print("Enter Student Name: ");
                name = readStr();
                break;
            case 2:
                System.out.print("Enter Student ID: ");
                id = raedInt();
                break;
            default:
                System.out.println("Wrong number Entered!!");
                break;
        }
        Student target = stController.searchStudent(name, id);
        if (target != null) {
            return target;
        } else {
            System.out.println("\n!! The Student not Found !!");
        }
        return null;
    }

    public static void printBasicInfo(Student tar) {
        if (tar == null) {
            stController.printAllStudents();
        } else {
            ViewerController.printStudentsBasicInfo(tar);
        }
    }

    public static void printStudentGrades(Student tar) {
        if (tar == null) {
            stController.printStudentsGrades();
        } else {
            ViewerController.printStudentsGrades(tar);

        }
    }

    public static String readStr() {
        while (true) {
            String text = input.nextLine();
            if (text != null && !text.trim().isEmpty()) {
                return text.trim();
            } else {
                System.out.println("Please Enter Valid text!!");
                System.out.print("Try Again: ");
            }
        }
    }

    public static int raedInt() {
        while (true) {
            try {
                int num = input.nextInt();
                input.nextLine();
                if (num < 0) {
                    System.out.println("Enter Number bigger than 0!!");
                    continue;
                }
                return num;
            } catch (Exception e) {
                System.out.println("please enter only numbers");
                input.nextLine();
                System.out.print("Try Again: ");
            }

        }
    }

    public static float raedFloat() {
        while (true) {
            try {
                float num = input.nextFloat();
                input.nextLine();
                if (num < 0) {
                    System.out.println("Enter Number bigger than 0!!");
                    continue;
                }
                return num;
            } catch (Exception e) {
                System.out.println("please enter only numbers");
                input.nextLine();
                System.out.print("Try Again: ");
            }
        }
    }
}
