package org.example.tonghoptinhkethua;

public class Manager extends Employee {
    private String department;
    public Manager(String name, int age, String employeeID, double salary, String department) {
        super(name, age, employeeID, salary);
        this.department = department;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    @Override
    public void introduce() {
        System.out.println("Ten la: " + super.getName() + ", Tuoi: " + super.getAge() + ", Ma nhan vien: " + super.getEmployeeID() + ", thuoc phong: " + this.department);
    }
}
