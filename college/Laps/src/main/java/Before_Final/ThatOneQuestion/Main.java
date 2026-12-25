package Before_Final.ThatOneQuestion;

public class Main {
    public static void main(String[] args) {
        Student s1 = new Student("Ali", 60);
        Student s2 = new Student("Sami");
        Student s3 = new Student(s1);
        Student s4 = new Student("Hussain", 120);
        System.out.println("Exam system started");
        System.out.println("Add bonus:" + s1.addBonus(20));
        System.out.println("Add bonus:" + s2.addBonus());
        System.out.println("Add bonus:" + s4.addBonus(120));

        s1.printInfo();
        s2.printInfo();
        s3.printInfo();
        s4.printInfo();

    }
}
