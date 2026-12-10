package org.college_labs.meTrying.justTest;

public class test {
    public static void main(String[] args) {
        String[] headers = {"ID", "Name", "Age", "Academic Year", "Status"};

        // مصفوفة ثنائية الأبعاد تمثل عدة طلاب (أو صف واحد)
        String[][] rows = {
                {"101", "Ali", "20", "2026-2027", "Active"},
                {"102", "mohamed salam almurshidy fadihel", "22", "2026-2027", "Active"}
        };

        printTable(headers, rows, 2);
    }

    public static void printTable(String[] headers, String[][] rows, int padding) {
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