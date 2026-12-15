package My_Project.controller.ModeManager;

import My_Project.controller.view.ViewerController;
import My_Project.model.Student;

public class TeacherModeController {
    protected void start() {
        while (true) {
            ViewerController.teachMainMenu();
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
                    Student tar = ModeController.searchStudent();
                    if (tar != null) {
                        ModeController.printBasicInfo(tar);
                        ModeController.printStudentGrades(tar);
                    }
                    break;
                case 3:
                    Student editTar = ModeController.searchStudent();
                    if (editTar != null) {
                        System.out.print("Enter subject Name: ");
                        String tarSubject = ModeController.readStr();
                        System.out.print("Enter The new Grade: ");
                        float newGrade = ModeController.raedFloat();
                        ModeController.stController.updateStudentGrade(editTar, tarSubject, newGrade);
                        ModeController.printStudentGrades(editTar);
                    }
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
