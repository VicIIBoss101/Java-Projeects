package org.college_labs.StaticKeyword.Cs;

public class Main {
    public static void main(String[] args) {
        Cs x = new Cs();
        Cs y = new Cs();
        Cs z = new Cs();
//***************************
        x.j = 5;
        y.j = 10;
        z.j = 15;
        System.out.println("x.j = " + x.j);
        System.out.println("y.j = " + y.j);
        System.out.println("z.j = " + z.j);
//***************************
        x.i = 0;
        y.i++;
        z.i += 3;
        System.out.println("x.i = " + x.i);
        System.out.println("y.i = " + y.i);
        System.out.println("z.i = " + z.i);
    }
}
