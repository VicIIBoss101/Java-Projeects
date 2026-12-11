package My_Project.controller.ModeManager;

import My_Project.controller.view.ViewerController;

public class ManagerModeController {
    private final int password = 4455;

    protected void start(int enteredPass) {
        if (enteredPass != password) {
            return;
        }

        while (true) {
            ViewerController.managerMenu();
            System.out.print("Enter Your choice: ");
            int choice = ModeController.raedInt();
            switch (choice) {
                case 1:
                    System.out.println("1. Show Basic Info\n2. Show Grades ");
                    System.out.print("Enter your choice: ");
                    int showType = ModeController.raedInt();
                    if (showType == 1) {
                        ModeController.stController.printAllStudents();
                    } else if (showType == 2) {
                        ModeController.stController.printStudentsGrades();
                    } else {
                        System.out.println("!! Wrong choice entered!!");
                    }
                    break;
                case 2:

                    break;

                default:
                    System.out.println("Wrong choice entered!!");
                    break;
            }
        }
    }
}
