package Before_Final.ThatOneQuestion;

public class Student {
    static final int PASS_MARK = 50;
    private String name;
    private double score;

    public Student(String n, double s) {
        this.name = n;
        if (s > 0 && s <= 100) {
            this.score = s;

        } else {
            this.score = 0;
        }
    }

    public Student(String name) {
        this(name, 0);
    }

    public Student(Student st) {
        this(st.name, st.score);
    }

    public boolean addBonus(int point) {
        if (point > 0 && (point + score) <= 100) {
            score += point;
            return true;
        }
        //اذا تحقق الشرط الفوق ما راح يوصل الى هنا
        // بس اذا ما تحقق راح يوصل الى فولس و هو الهدف
        return false;
    }

    public boolean addBonus() {
        //بالسؤال كان لازم نسوي اوفر لود للمثود بحيث اذا ما عطيناها نقاط
        // هيه تزود بشكل تلقائي 5 نقاط
        // هاي الدالة راح تسوي نفس الشكل بدال ما نرجع نكتب نفس اللوجك بس نستدعيها و ننطيها القيمة الي نريدها
        return addBonus(5);
    }

    public boolean isPass() {
        if (score >= PASS_MARK) {
            return true;
        }
        return false;
    }

    public void printInfo() {
        System.out.println(name + ": " + score + " - " + (isPass() ? "Pass" : "Fail"));
    }
}
