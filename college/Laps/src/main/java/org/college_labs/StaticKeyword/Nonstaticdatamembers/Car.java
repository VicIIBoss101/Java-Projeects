package org.college_labs.StaticKeyword.Nonstaticdatamembers;

class Car {
    String color; // Non-static data member

    Car(String color) {
        this.color = color; // Each instance can have a different color
    }

    void printCar() {
        System.out.println(color);
    }
}
