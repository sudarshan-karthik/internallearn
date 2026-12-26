package org.example;

public class day_1_runner {



    public static void main(String[] args) {
        employee employee1 = new employee(888L,"manu","manu@gmail.com");
        employee employee2 = new employee(900L,"palani","palani@com");

        System.out.println(employee1.getEmail());
               System.out.println(employee1.getEmail());
        employee1=employee2;
        System.out.println(employee1.getEmail());
        employee2.setEmail("vivky @ gmailcom");
        System.out.println(employee1.getEmail());
        System.out.println(employee2.getEmail());
        employee1.display();
        System.out.println("sudarshans");

    }
}
