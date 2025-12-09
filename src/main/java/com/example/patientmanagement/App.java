package com.example.patientmanagement;

import java.util.Scanner;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext ctx =
                new AnnotationConfigApplicationContext(DatabaseConfig.class);

        PatientDAO dao = ctx.getBean(PatientDAO.class);

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n==== Patient Management System ====");
            System.out.println("1. Add Patient");
            System.out.println("2. Delete Patient");
            System.out.println("3. Update Patient");
            System.out.println("4. View All Patients");
            System.out.println("5. View Patient by ID");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine(); 
            switch (choice) {
                case 1:
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Disease: ");
                    String disease = sc.nextLine();
                    dao.addPatient(new Patient(0, name, age, disease));
                    System.out.println(" Patient Added!");
                    break;

                case 2:
                    System.out.print("Enter Patient ID to Delete: ");
                    int delId = sc.nextInt();
                    dao.deletePatient(delId);
                    System.out.println(" Patient Deleted!");
                    break;

                case 3:
                    System.out.print("Enter Patient ID to Update: ");
                    int updId = sc.nextInt();
                    sc.nextLine();
                    Patient updPatient = dao.getPatient(updId);
                    if (updPatient != null) {
                        System.out.print("Enter New Name: ");
                        updPatient.setName(sc.nextLine());
                        System.out.print("Enter New Age: ");
                        updPatient.setAge(sc.nextInt());
                        sc.nextLine();
                        System.out.print("Enter New Disease: ");
                        updPatient.setDisease(sc.nextLine());
                        dao.updatePatient(updPatient);
                        System.out.println(" Patient Updated!");
                    } else {
                        System.out.println(" Patient not found.");
                    }
                    break;

                case 4:
                    System.out.println(" All Patients:");
                    System.out.println("---------------------------------------------------------------");
                    System.out.printf("%-5s | %-20s | %-5s | %-20s%n", "ID", "Name", "Age", "Disease");
                    System.out.println("---------------------------------------------------------------");
                    dao.getAllPatients().forEach(patient ->
                        System.out.printf("%-5d | %-20s | %-5d | %-20s%n",
                            patient.getId(),
                            patient.getName(),
                            patient.getAge(),
                            patient.getDisease()
                        )
                    );
                    System.out.println("---------------------------------------------------------------");
                    break;

                case 5:
                    System.out.print("Enter Patient ID: ");
                    int viewId = sc.nextInt();
                    Patient p = dao.getPatient(viewId);

                    if (p != null) {
                        System.out.println(" Patient Details:");
                        System.out.println("---------------------------------------------------------------");
                        System.out.printf("%-5s | %-20s | %-5s | %-20s%n", "ID", "Name", "Age", "Disease");
                        System.out.println("---------------------------------------------------------------");
                        System.out.printf("%-5d | %-20s | %-5d | %-20s%n",
                            p.getId(),
                            p.getName(),
                            p.getAge(),
                            p.getDisease()
                        );
                        System.out.println("---------------------------------------------------------------");
                    } else {
                        System.out.println(" Patient not found.");
                    }
                    break;

                case 0:
                    System.out.println(" Exiting...");
                    break;

                default:
                    System.out.println(" Invalid choice. Try again.");
            }
        } while (choice != 0);

        sc.close();
        ctx.close();
    }
}