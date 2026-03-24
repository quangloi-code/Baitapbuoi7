package org.example;

import org.example.methodoverloading.CustomerPrinter;
import org.example.methodoverriding.Manager1;
import org.example.tonghoptinhkethua.Manager;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
//Bai 1:
//        Manager manager = new Manager("Loi",20,"K24",20000,"Sinh vien");
//        manager.introduce();


//Bai 2:
//        Manager1 manager = new Manager1("Loi",254788,20000,"Sinh vien");
//        manager.display();
//Bai 3:
        CustomerPrinter cupr = new CustomerPrinter();
        System.out.println("Phuong thuc 1.");
        cupr.print("Loi");
        System.out.println("Phuong thuc 2.");
        cupr.print("Loi",20);
        System.out.println("Phuong thuc 3.");
        cupr.print("Loi",20,"HoChiMinh");


    }
}
