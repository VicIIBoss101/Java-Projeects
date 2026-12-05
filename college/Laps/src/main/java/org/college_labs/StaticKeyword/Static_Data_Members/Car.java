package org.college_labs.StaticKeyword.Static_Data_Members;

class Car {
    static int numberOfCars = 0; // Static data member

    Car() {
        numberOfCars++; // Increment the count for each new instance
    }
}