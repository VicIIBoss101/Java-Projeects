package My_Project.controller.ModeManager;

import My_Project.controller.view.ViewerController;
import My_Project.model.Student;

public class StudentModeController {
    protected void start() {
        while (true) {
            ViewerController.studentStartMenu();
            System.out.print("Enter Number: ");
            int decide = ModeController.raedInt();
            switch (decide) {
                case 1:

                    Student tar = ModeController.searchStudent();
                    if (tar != null) {
                        signedIn(tar);
                    }
                    break;
                case 2:
                    return;
                default:
                    System.out.println("Wrong number entered!!");
                    break;
            }
        }
    }

    private void signedIn(Student signedStudent) {
        while (true) {

            ViewerController.studentOptionMenu();
            System.out.print("Enter Your choice: ");
            int choice = ModeController.raedInt();

            switch (choice) {

                case 1:
                    ModeController.printStudentGrades(signedStudent);
                    break;
                case 2:
                    ModeController.printBasicInfo(signedStudent);
                    break;
                case 3:
                    checkPassFail(signedStudent);
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Wrong number entered!!");
                    break;
            }
        }
    }

    private void checkPassFail(Student st) {
        ViewerController.printEvaluation(st);
    }
}
