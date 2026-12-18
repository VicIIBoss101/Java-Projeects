package My_Project.controller.view;

import My_Project.controller.ModeManager.ModeController;
import My_Project.model.Student;
import My_Project.model.Subject;

import java.util.ArrayList;

public class ViewerController {

    public static void mainSystemMenu() {
        String[] menu = {"Student mode", "Teacher mode", "Manager mode", "Exit"};
        printMenu(menu, " Main Menu ");
    }

    public static void studentSearchMenu() {
        String[] menu = {"search by name", "search by id", "Back"};
        printMenu(menu, " Search For Student ");
    }

    public static void studentStartMenu() {
        String[] menu = {"Sign in", "Exit"};
        printMenu(menu, " Student Main Menu ");
    }

    public static void studentOptionMenu() {
        String[] menu = {"Show your grades", "Show Your information", "check if you pass", "Back"};
        printMenu(menu, " Student Menu ");
    }

    public static void teachMainMenu() {
        String[] menu = {"Show All Students", "Show Specific Student", "Edit Student Grades", "Exit"};
        printMenu(menu, " Teacher Menu ");
    }

    public static void managerMenu() {
        String[] menu = {"Show All Students", "Edit Student Info", "Set Academic Subjects", "Add / Delete Student", "Exit"};
        printMenu(menu, " Manager Menu ");
    }

    private static void printMenu(String[] menuOption, String menuName) {
        System.out.println();
        int border = menuName.length();
        System.out.println("=".repeat(border) + menuName + "=".repeat(border));
        for (int i = 0; i < menuOption.length; i++) {
            System.out.println((i + 1) + ". " + menuOption[i]);
        }
        System.out.println("=".repeat(border * 3));
    }

    // print method
    //==================================
    private static void printInfoTable(String[] headers, String[][] rows, int padding) {
        // 1. حساب العرض المناسب لكل عمود (الأكبر بين العنوان وجميع الصفوف)
        int[] colWidths = getColumnWidths(headers, rows);
        String border = buildBorder(colWidths, padding);

        // 2. طباعة رأس الجدول
        System.out.println(border);
        printCells(headers, colWidths, padding, '+');
        System.out.println(border);

        // 3. طباعة جميع الصفوف بنفس محاذاة الرأس تماماً
        for (String[] row : rows) {
            printCells(row, colWidths, padding, '|');
        }
        System.out.println(border);
    }

    // دالة تحدد العرض الفعلي لكل عمود بناءً على أطول نص فيه
    private static int[] getColumnWidths(String[] headers, String[][] rows) {
        int[] widths = new int[headers.length];

        // البداية بطول العناوين
        for (int i = 0; i < headers.length; i++) {
            widths[i] = headers[i].length();
        }

        // مقارنة كل خلية في الصفوف مع العرض الحالي للعمود
        for (String[] row : rows) {
            for (int i = 0; i < headers.length; i++) {
                if (row[i] != null && row[i].length() > widths[i]) {
                    widths[i] = row[i].length();
                }
            }
        }
        return widths;
    }

    // بناء الإطار العلوي والسفلي بناءً على العروض المحسوبة
    private static String buildBorder(int[] widths, int padding) {
        StringBuilder sb = new StringBuilder();
        for (int w : widths) {
            int totalWidth = w + (padding * 2) + 2; // العرض + الهوامش + علامتي الطرف
            sb.append("+".repeat(totalWidth)).append(" ");
        }
        return sb.toString();
    }

    // دالة موحدة لطباعة أي صف (سواء كان عنواناً أو بيانات)
    private static void printCells(String[] values, int[] widths, int padding, char edgeChar) {
        String sideSpace = " ".repeat(padding);
        for (int i = 0; i < values.length; i++) {
            String val = (values[i] == null) ? "" : values[i];
            // تنسيق النص ليملأ العرض الكامل للعمود بمحاذاة لليسار
            String paddedText = String.format("%-" + widths[i] + "s", val);
            System.out.print(edgeChar + sideSpace + paddedText + sideSpace + edgeChar + " ");
        }
        System.out.println();
    }

    public static void printStudentsBasicInfo(ArrayList<Student> stList) {
        String[] headers = {"ID", "Name", "Age", "Academic Year", "Status"};
        String[][] rows = new String[stList.size()][headers.length];
        for (int i = 0; i < stList.size(); i++) {
            Student st = stList.get(i);
            rows[i][0] = String.valueOf(st.getID());
            rows[i][1] = st.getStudentName();
            rows[i][2] = String.valueOf(st.getAge());
            rows[i][3] = Subject.getStudyYear(); // السنة الدراسية المشتركة
            rows[i][4] = st.getStatus() ? "Active" : "Inactive";
        }
        printInfoTable(headers, rows, 2);
    }

    public static void printStudentsBasicInfo(Student tar) {
        String[] headers = {"ID", "Name", "Age", "Academic Year", "Status"};
        String[][] rows = new String[1][headers.length];

        rows[0][0] = String.valueOf(tar.getID());
        rows[0][1] = tar.getStudentName();
        rows[0][2] = String.valueOf(tar.getAge());
        rows[0][3] = Subject.getStudyYear(); // السنة الدراسية المشتركة
        rows[0][4] = tar.getStatus() ? "Active" : "Inactive";

        printInfoTable(headers, rows, 2);
    }

    public static void printStudentsGrades(ArrayList<Student> stList) {
        int subCount = Subject.getNumberOfSubjects();
        String[] headers = new String[2 + subCount];
        headers[0] = "ID";
        headers[1] = "Name";
        String[] temp = Subject.getSubjectsArray();

        for (int i = 0; i < subCount; i++) {
            headers[i + 2] = temp[i];
        }
        String[][] rows = new String[stList.size()][headers.length];
        for (int r = 0; r < stList.size(); r++) {
            Student st = stList.get(r);
            rows[r][0] = String.valueOf(st.getID());
            rows[r][1] = st.getStudentName();

            for (int c = 0; c < subCount; c++) {
                float grade = st.getGrade(c); // حسب اسم دالتك لجلب الدرجة
                rows[r][c + 2] = (grade >= 0) ? String.valueOf(grade) : "N/A";
            }
        }
        printInfoTable(headers, rows, 2);
    }

    public static void printStudentsGrades(Student st) {
        int subCount = Subject.getNumberOfSubjects();
        String[] headers = new String[2 + subCount];
        headers[0] = "ID";
        headers[1] = "Name";
        String[] temp = Subject.getSubjectsArray();

        for (int i = 0; i < subCount; i++) {
            headers[i + 2] = temp[i];
        }
        String[][] rows = new String[1][headers.length];

        rows[0][0] = String.valueOf(st.getID());
        rows[0][1] = st.getStudentName();

        for (int c = 0; c < subCount; c++) {
            float grade = st.getGrade(c); // حسب اسم دالتك لجلب الدرجة
            rows[0][c + 2] = (grade >= 0) ? String.valueOf(grade) : "N/A";
        }

        printInfoTable(headers, rows, 2);
    }

    public static void printEvaluation(Student st) {
        int subCount = Subject.getNumberOfSubjects();
        String[] headers = new String[4 + subCount];
        headers[0] = "ID";
        headers[1] = "Name";
        headers[headers.length - 2] = "Pass/Fail";
        headers[headers.length - 1] = "Evaluation";

        String[] temp = Subject.getSubjectsArray();

        for (int i = 0; i < subCount; i++) {
            headers[i + 2] = temp[i];
        }
        String[][] rows = new String[1][headers.length];

        rows[0][0] = String.valueOf(st.getID());
        rows[0][1] = st.getStudentName();
        float sum = 0;

        for (int c = 0; c < subCount; c++) {
            float grade = st.getGrade(c);
            sum += grade;
            rows[0][c + 2] = (grade >= 0) ? String.valueOf(grade) : "N/A";
        }
        float avg = sum / subCount;
        String passFail = (avg >= 50) ? "Pass" : "Fail";

        rows[0][rows[0].length - 1] = ModeController.stController.studentEvaluation(avg);
        rows[0][rows[0].length - 2] = passFail;

        printInfoTable(headers, rows, 2);
    }

    public static void selectStudent(ArrayList<Student> stList) {
        String[] headers = {"NO.", "ID", "Name"};
        String[][] rows = new String[stList.size()][headers.length];
        for (int i = 0; i < stList.size(); i++) {
            Student st = stList.get(i);
            rows[i][0] = String.valueOf(i + 1);
            rows[i][1] = String.valueOf(st.getID());
            rows[i][2] = st.getStudentName();
        }
        printInfoTable(headers, rows, 2);
    }

}
