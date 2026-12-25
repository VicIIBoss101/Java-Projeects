package My_Project.controller;

import My_Project.controller.ModeManager.ModeController;
import My_Project.controller.view.ViewerController;
import My_Project.model.Student;
import My_Project.model.Subject;

import java.util.ArrayList;

public class StudentController {
    private static ArrayList<Student> studentsList = new ArrayList<>();

    private ArrayList<Student> appending = new ArrayList<>();

    public ArrayList<Student> getStudentsList() {
        try {
            return studentsList;

        } catch (Exception e) {
            System.out.println("The list is empty!!");
            return null;
        }
    }

    public void signNewStudent(String name, int age) {
        Student newSt = new Student(name, age);
        appending.add(newSt);
    }

    public void assignNewStudent(Student newSt) {
        studentsList.add(newSt);
    }

    public Student searchStudent(String name, int Id) {
        if (name != null) {
            ArrayList<Student> similarity = new ArrayList<>();
            int length = name.length();
            for (Student target : studentsList) {
                String targetName = target.getStudentName();
                int maxLength = Math.min(length, targetName.length());
                if (name.equalsIgnoreCase(targetName.substring(0, maxLength))) {
                    similarity.add(target);
                }
            }
            if (similarity.size() > 1) {
                ViewerController.selectStudent(similarity);
                System.out.print("\nThere are similar names\nEnter the number of the student: ");
                while (true) {

                    try {
                        int index = ModeController.raedInt();
                        return similarity.get(index - 1);

                    } catch (Exception e) {
                        System.out.println("Wrong number Entered!!");
                        System.out.print("Try again: ");
                    }
                }
            } else if (similarity.size() == 1) {
                return similarity.get(0);
            }

        }
        if (Id != 0) {
            for (Student tar : studentsList) {
                if (Id == tar.getID()) {
                    return tar;
                }
            }
        }
        return null;
    }

    public ArrayList<Student> advancedSearch(String name, int iD) {
        ArrayList<Student> similarity = new ArrayList<>();
        if (name != null) {
            int length = name.length();
            for (Student target : studentsList) {
                String targetName = target.getStudentName();
                int maxLength = Math.min(length, targetName.length());
                if (name.equalsIgnoreCase(targetName.substring(0, maxLength))) {
                    similarity.add(target);
                }
            }
        }
        if (iD != 0) {
            for (Student tar : studentsList) {
                if (iD == tar.getID()) {
                    similarity.add(tar);
                }
            }
        }
        return similarity;
    }

    public void editInfo(Student tar, String nameUpdate, int ageUpdate, int statusUpdate) {
        if (tar == null) return;

        if (nameUpdate != null) {
            tar.editStudentInfo(nameUpdate);
        }
        if (ageUpdate != 0) {
            tar.editStudentInfo(ageUpdate);
        }
        if (statusUpdate == 0) {
            tar.editStudentInfo(true);  // 1 -> Active
        } else if (statusUpdate == 1) {
            tar.editStudentInfo(false); // 2 -> Inactive
        }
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
        if (!(studentsList.isEmpty())) {
            ViewerController.printStudentsBasicInfo(studentsList);
        } else {
            System.out.println("The list is empty!!");
        }
    }

    public void printStudentsGrades() {
        if (!(studentsList.isEmpty())) {
            ViewerController.printStudentsGrades(studentsList);
        } else {
            System.out.println("The list is empty!!");
        }
    }

    public boolean setAcademicYear(String[] subs, String year) {
        Subject s = new Subject(true);
        if (subs.length <= 2) {
            System.out.println("The number of subjects at least 3!!");
            return false;
        } else {
            s.setAcademicYear(subs, year);
            for (Student st : studentsList) {
                st.resetStudentGrades();
            }
            return true;
        }
    }

    public boolean addNewStudent(String name, int age, boolean status, boolean isNew) {
        Student newSt = new Student(name, age, status, isNew);
        try {
            studentsList.add(newSt);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean deleteStudent(Student tarStudent) {
        for (Student tar : studentsList) {
            if (tar.getStudentName().equalsIgnoreCase(tarStudent.getStudentName())) {
                studentsList.remove(tarStudent);
                return true;
            }
        }
        return false;
    }


}