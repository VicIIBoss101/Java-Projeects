package My_Project.controller;

import My_Project.controller.ModeManager.ModeController;
import My_Project.controller.view.ViewerController;

public class TeacherController {


    public void start() {
        while (true) {
            ViewerController.teachMainMenu();
            System.out.print("Enter Your choice: ");
            int choice = ModeController.input.nextInt();
            switch (choice) {
                case 1:
                    ModeController.stController.printAllStudents();
                    break;
                case 2:
                    ModeController.searchStudent();
                    break;
                case 3:
                    ModeController.searchStudent();
                    break;
                case 4:
                    System.out.println("Back to Main menu");
                    return;
                default:
                    System.out.println("Wrong choice Entered!!");
                    break;
            }
        }
    }


}
