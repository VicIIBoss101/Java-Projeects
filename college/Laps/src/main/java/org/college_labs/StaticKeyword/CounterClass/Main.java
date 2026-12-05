package org.college_labs.StaticKeyword.CounterClass;

public class Main {
    public static void main(String[] args) {
// Create several Counter objects
        Counter c1 = new Counter();
        Counter c2 = new Counter();
        Counter c3 = new Counter();
        System.out.println("Count: " + Counter.getCount());
    }
}