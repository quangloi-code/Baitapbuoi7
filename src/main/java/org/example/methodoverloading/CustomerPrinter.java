package org.example.methodoverloading;

public class CustomerPrinter {
    public void print(String name) {
        System.out.println("Ten: " + name);
    }
    public void print(String name, int age) {
        System.out.println("Ten: " + name);
        System.out.println("Tuoi: " + age);
    }
    public void print(String name, int age, String city) {
        System.out.println("Ten: " + name);
        System.out.println("Tuoi: " + age);
        System.out.println("Thanh pho: " + city);
    }
}
