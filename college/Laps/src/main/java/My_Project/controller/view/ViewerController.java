package My_Project.controller.view;

public class ViewerController {

    public static void mainSystemMenu() {
        String[] menu = {"Student mode", "Teacher mode", "Manager mode"};
    }

    public static void studentSearchMenu() {
        String[] menu = {"search by name", "search by id", "Apply in the system"};
    }

    public static void studentMainMenu() {
        String[] menu = {"Show your grades", "Show Your information", "check if you pass"};
    }


    // print method
    //==================================
    public static void printInfoTable(String[] headers, String[][] rows, int padding) {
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

}
