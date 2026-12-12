package My_Project.controller.ModeManager;

import My_Project.controller.view.ViewerController;
import My_Project.model.Student;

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
                    Student tar = ModeController.searchStudent();
                    String nameUpdate = null;
                    int ageUpdate = 0;
                    int statusUpdate;
                    System.out.print("Enter Student Name / Enter 0 to skip\n: ");

                    nameUpdate = ModeController.readStr();
                    System.out.print("Enter Student Age / Enter 0 to skip\n: ");
                    ageUpdate = ModeController.raedInt();
                    System.out.print("Enter Student \n1. Active\n2. Inactive\n or Enter 0 to skip\n: ");
                    statusUpdate = ModeController.raedInt();
                    try {
                        int tempInt = Integer.parseInt(nameUpdate);
                        if (tempInt == 0) {
                            nameUpdate = null;
                        }
                    } catch (NumberFormatException e) {
                    }

                    if (statusUpdate == 1) {
                        ModeController.stController.editInfo(tar, nameUpdate, ageUpdate, 0);
                    } else if ((statusUpdate == 2)) {
                        ModeController.stController.editInfo(tar, nameUpdate, ageUpdate, 1);
                    } else {
                        ModeController.stController.editInfo(tar, nameUpdate, ageUpdate, -1);
                    }

                    ModeController.stController.editInfo(tar, nameUpdate, ageUpdate, statusUpdate);
                    ModeController.printBasicInfo(tar);
                    break;
                case 3:
                    setAcademicYear();
                    break;
                case 4:
                    addOrDeleteStudent();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Wrong choice entered!!");
                    break;
            }
        }
    }

    private void addOrDeleteStudent() {
        System.out.println("1. Add new student\n2. Delete Student\n3. back");
        System.out.print("Enter your choice: ");
        int choice = ModeController.raedInt();
        Student tar = null;
        if (choice == 1) {
            System.out.print("Enter Student Name: ");
            String name = ModeController.readStr();
            System.out.print("Enter Student Age: ");
            int age = ModeController.raedInt();
            System.out.print("Enter Student \n1. Active\n2. Inactive : ");
            int status = ModeController.raedInt();
            boolean addingTack = false;
            if (status == 1) {
                addingTack = ModeController.stController.addNewStudent(name, age, true);
            } else {
                addingTack = ModeController.stController.addNewStudent(name, age, false);
            }
            System.out.println(addingTack ? "The new student added" : "Error while adding the new student!!");
        } else if (choice == 2) {
            tar = ModeController.searchStudent();
            ModeController.printBasicInfo(tar);
            System.out.println("Are You Sure want to delete this student?\n1. yes\n2.no");
            System.out.print("Enter Your choice:");
            int decide = ModeController.raedInt();
            if (decide == 1) {
                boolean processTrack = ModeController.stController.deleteStudent(tar);
                if (processTrack) {
                    System.out.println("The Student removed form the system");
                } else {
                    System.out.println("Error while removing the student!!");
                }
            }

        }
    }

    private void setAcademicYear() {
        System.out.print("Enter The Year: ");
        String year = ModeController.readStr();
        System.out.print("How Many Subject You will add: ");
        int subNumber = ModeController.raedInt();
        String[] subs = new String[subNumber];
        for (int i = 0; i < subNumber; i++) {
            System.out.println((i + 1) + ". Enter the subject name: ");
            subs[i] = ModeController.readStr();
        }
        ModeController.stController.setAcademicYear(subs, year);
    }
}
