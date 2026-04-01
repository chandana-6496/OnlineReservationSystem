package reservation;

import java.util.Scanner;

public class OnlineReservationSystem {
		    static String username = "admin";
		    static String password = "1234";
		    static String passengerName;
		    static int trainNumber;
		    static String from;
		    static String to;
		    static int pnr = 1001; // simple PNR generator

		    public static void main(String[] args) {

		        Scanner sc = new Scanner(System.in);

		        System.out.println("===== ONLINE RESERVATION SYSTEM =====");

		        // Login System
		        System.out.print("Enter Username: ");
		        String user = sc.next();

		        System.out.print("Enter Password: ");
		        String pass = sc.next();

		        if (user.equals(username) && pass.equals(password)) {

		            System.out.println(" Login Successful!");

		            int choice;

		            do {
		                System.out.println("\n===== MENU =====");
		                System.out.println("1. Book Ticket");
		                System.out.println("2. View Ticket");
		                System.out.println("3. Cancel Ticket");
		                System.out.println("4. Exit");
		                System.out.print("Enter your choice: ");
		                choice = sc.nextInt();

		                switch (choice) {

		                    case 1:
		                        bookTicket(sc);
		                        break;

		                    case 2:
		                        viewTicket();
		                        break;

		                    case 3:
		                        cancelTicket();
		                        break;

		                    case 4:
		                        System.out.println(" Thank you for using the system!");
		                        break;

		                    default:
		                        System.out.println(" Invalid choice!");
		                }

		            } while (choice != 4);

		        } else {
		            System.out.println(" Invalid Login Credentials!");
		        }

		        sc.close();
		    }

		    // Booking Function
		    public static void bookTicket(Scanner sc) {

		        System.out.println("\n--- Ticket Booking ---");

		        System.out.print("Enter Passenger Name: ");
		        passengerName = sc.next();

		        System.out.print("Enter Train Number: ");
		        trainNumber = sc.nextInt();

		        System.out.print("From: ");
		        from = sc.next();

		        System.out.print("To: ");
		        to = sc.next();

		        System.out.println("\n Ticket Booked Successfully!");
		        System.out.println("Your PNR Number: " + pnr);
		    }

		    // View Ticket
		    public static void viewTicket() {

		        if (passengerName != null) {
		            System.out.println("\n--- Ticket Details ---");
		            System.out.println("Passenger Name: " + passengerName);
		            System.out.println("Train Number: " + trainNumber);
		            System.out.println("From: " + from);
		            System.out.println("To: " + to);
		            System.out.println("PNR: " + pnr);
		        } else {
		            System.out.println(" No ticket found!");
		        }
		    }

		    // Cancel Ticket
		    public static void cancelTicket() {

		        if (passengerName != null) {
		            System.out.println("\nCancelling ticket for " + passengerName);
		            passengerName = null;
		            System.out.println(" Ticket Cancelled Successfully!");
		        } else {
		            System.out.println(" No ticket to cancel!");
		        }
		    }

	}


