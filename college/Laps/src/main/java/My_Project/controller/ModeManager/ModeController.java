package My_Project.controller.ModeManager;

import My_Project.controller.StudentController;
import My_Project.controller.TeacherController;
import My_Project.controller.view.ViewerController;

import java.util.Scanner;

public class ModeController {
    public static final StudentController stController = new StudentController();
    public static final Scanner input = new Scanner(System.in);

    public static void startSystem() {
        while (true) {
            ViewerController.mainSystemMenu();
            System.out.print("\nEnter your Choice: ");
            int choice = input.nextInt();

            switch (choice) {

                case 2:
                    TeacherController teacherMode = new TeacherController();
                    teacherMode.start();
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

    public static void searchStudent() {
        ViewerController.studentSearchMenu();

    }

}
