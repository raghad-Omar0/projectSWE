package projectswe;

import java.util.Scanner;

public class ProjectSWE {

    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        while (true) {  

            System.out.println("********************************");
            System.out.println(" Event Scheduling System ");
            System.out.println("********************************");
            System.out.println("1- Login");
            System.out.println("2- Create Event");
            System.out.println("3- Exit");
            System.out.print("Enter your choice: ");

            int choice = s.nextInt();
            s.nextLine(); 

            switch (choice) {
                case 1:
                    login.login();
                    break;

                case 2:
                    CreateEvent.CreateEvent();
                    break;

                case 3:
                    System.out.println("Goodbye:)");
                    System.exit(0); 
                    break;
                default:
                    System.out.println("Invalid choice, try again!");
            }
        }
    }
}

