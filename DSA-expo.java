import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Random;

public class HospitalQueueSystem {

    // Patient class
    static class Patient {
        String id;
        int token;
        String name;

        Patient(String id, int token, String name) {
            this.id = id;
            this.token = token;
            this.name = name;
        }

        public String toString() {
            return "ID: " + id + " | Token: " + token + " | Name: " + name;
        }
    }

    public static void main(String[] args) {

        Queue<Patient> queue = new LinkedList<>();
        Queue<Patient> history = new LinkedList<>();

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int token = 1;
        int choice;

        do {

            System.out.println("\n===== Hospital Patient Queue Management System =====");
            System.out.println("1. Add Patient");
            System.out.println("2. Serve Next Patient");
            System.out.println("3. Display Waiting Queue");
            System.out.println("4. Display Served Patients History");
            System.out.println("5. Show Queue Count");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch(choice) {

                case 1:

                    if(queue.size() >= 10){
                        System.out.println("Queue is full. Please wait.");
                        break;
                    }

                    System.out.print("Enter Patient Name: ");
                    String name = sc.nextLine();

                    String id = "PAT" + rand.nextInt(1000);

                    Patient p = new Patient(id, token++, name);

                    queue.add(p);

                    System.out.println("Patient Added Successfully!");
                    System.out.println(p);

                    break;

                case 2:

                    if(queue.isEmpty()){
                        System.out.println("No patients waiting.");
                    }
                    else{

                        Patient served = queue.remove();

                        history.add(served);

                        System.out.println("Now Serving:");
                        System.out.println("Token " + served.token + " - " + served.name);
                    }

                    break;

                case 3:

                    if(queue.isEmpty()){
                        System.out.println("Queue is empty.");
                    }
                    else{

                        System.out.println("\nWaiting Patients:");

                        for(Patient patient : queue){
                            System.out.println(patient);
                        }
                    }

                    break;

                case 4:

                    if(history.isEmpty()){
                        System.out.println("No served patients yet.");
                    }
                    else{

                        System.out.println("\nServed Patients History:");

                        for(Patient patient : history){
                            System.out.println(patient);
                        }
                    }

                    break;

                case 5:

                    System.out.println("Total Waiting Patients: " + queue.size());

                    break;

                case 6:

                    System.out.println("Exiting system...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while(choice != 6);

        sc.close();
    }
}