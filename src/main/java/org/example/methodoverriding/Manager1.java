package org.example.methodoverriding;

public class Manager1 extends Employee1 {
    private String department;

    public Manager1(String name, int id, double salary, String department) {
        super(name, id, salary);
        this.department = department;

    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    @Override
    public double calculateSalary() {
        return super.getSalary() * 1.10;
    }
    public void bonus() {
        System.out.println("Muc luong moi: " + super.getSalary() * 1.10);
    }

    @Override
    public void display() {
        System.out.println("Ten: " + super.getName() + ", ID: " + super.getId() + ", Salary: " + super.getSalary() + ", Department: " + this.department);
    }
}
