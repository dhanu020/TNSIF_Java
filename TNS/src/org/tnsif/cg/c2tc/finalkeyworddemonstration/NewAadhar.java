package org.tnsif.cg.c2tc.finalkeyworddemonstration;

final class FinalOnClass {

    long aadharNumber = 235263748L;
    String name = "Ravi Kumar";
    String dob = "15-08-2026";

    void display() {
        System.out.println("Aadhar: " + aadharNumber);
        System.out.println("Name: " + name);
        System.out.println("DOB: " + dob);
    }
}


public class NewAadhar {

    public static void main(String[] args) {

        FinalOnClass obj = new FinalOnClass();

        obj.display();
    }
}
