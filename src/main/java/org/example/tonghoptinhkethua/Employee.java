package org.example.tonghoptinhkethua;

public class Employee extends Person {
    private String employeeID;
    private double salary;

    public Employee(String name, int age, String employeeID, double salary) {
        super(name, age);
        this.employeeID = employeeID;
        this.salary = salary;
    }

    public String getEmployeeID() {
        return employeeID;
    }

    public void setEmployeeID(String employeeID) {
        this.employeeID = employeeID;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public void introduce() {
    System.out.println("Ten la: " + super.getName() + "Tuoi: " + super.getAge() + "Ma nhan vien: " + this.employeeID);
    }
    public double calculateSalary() {
        return salary;
    }

    public double calculateSalary(int bonus) {
        return salary + bonus;
    }
}