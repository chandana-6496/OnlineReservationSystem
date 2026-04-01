package reservation;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Book {
    int id;
    String name;
    String author;
    boolean issued;

    Book(int id, String name, String author) {
        this.id = id;
        this.name = name;
        this.author = author;
        this.issued = false;
    }
}


public class Libary {
		    static Scanner sc = new Scanner(System.in);
		    static List<Book> books = new ArrayList<>();

		    public static void main(String[] args) {

		        while (true) {
		            System.out.println("\n DIGITAL LIBRARY ");
		            System.out.println("1. Admin Login");
		            System.out.println("2. User");
		            System.out.println("3. Exit");
		            System.out.print("Enter choice: ");

		            int choice = sc.nextInt();

		            switch (choice) {
		                case 1:
		                    adminModule();
		                    break;
		                case 2:
		                    userModule();
		                    break;
		                case 3:
		                    System.out.println("Thank you!");
		                    return;
		                default:
		                    System.out.println("Invalid choice!");
		            }
		        }
		    }

		   
		    static void adminModule() {
		        System.out.print("Enter Admin Password: ");
		        String pass = sc.next();

		        if (!pass.equals("admin123")) {
		            System.out.println("Wrong Password!");
		            return;
		        }

		        while (true) {
		            System.out.println("\n--- Admin Menu ---");
		            System.out.println("1. Add Book");
		            System.out.println("2. View Books");
		            System.out.println("3. Delete Book");
		            System.out.println("4. Back");

		            int choice = sc.nextInt();

		            switch (choice) {
		                case 1:
		                    addBook();
		                    break;
		                case 2:
		                    viewBooks();
		                    break;
		                case 3:
		                    deleteBook();
		                    break;
		                case 4:
		                    return;
		            }
		        }
		    }

		   
		    static void addBook() {
		        System.out.print("Enter Book ID: ");
		        int id = sc.nextInt();

		        System.out.print("Enter Book Name: ");
		        String name = sc.next();

		        System.out.print("Enter Author: ");
		        String author = sc.next();

		        books.add(new Book(id, name, author));
		        System.out.println("Book added successfully!");
		    }

		  
		    static void deleteBook() {
		        System.out.print("Enter Book ID to delete: ");
		        int id = sc.nextInt();

		        books.removeIf(b -> b.id == id);  
		        System.out.println("Book deleted!");
		    }

		   
		    static void userModule() {
		        while (true) {
		            System.out.println("\n--- User Menu ---");
		            System.out.println("1. View Books");
		            System.out.println("2. Search Book");
		            System.out.println("3. Issue Book");
		            System.out.println("4. Return Book");
		            System.out.println("5. Back");

		            int choice = sc.nextInt();

		            switch (choice) {
		                case 1:
		                    viewBooks();
		                    break;
		                case 2:
		                    searchBook();
		                    break;
		                case 3:
		                    issueBook();
		                    break;
		                case 4:
		                    returnBook();
		                    break;
		                case 5:
		                    return;
		            }
		        }
		    }

		    // 📚 View Books
		    static void viewBooks() {
		        if (books.isEmpty()) {
		            System.out.println("No books available.");
		            return;
		        }

		        for (Book b : books) {
		            System.out.println("ID: " + b.id +
		                    ", Name: " + b.name +
		                    ", Author: " + b.author +
		                    ", Issued: " + (b.issued ? "Yes" : "No"));
		        }
		    }

		    // 🔍 Search Book
		    static void searchBook() {
		        System.out.print("Enter book name: ");
		        String name = sc.next();

		        for (Book b : books) {
		            if (b.name.equalsIgnoreCase(name)) {
		                System.out.println("Found: " + b.name + " by " + b.author);
		                return;
		            }
		        }
		        System.out.println("Book not found!");
		    }

		    // 📖 Issue Book
		    static void issueBook() {
		        System.out.print("Enter Book ID: ");
		        int id = sc.nextInt();

		        for (Book b : books) {
		            if (b.id == id && !b.issued) {
		                b.issued = true;
		                System.out.println("Book issued!");
		                return;
		            }
		        }
		        System.out.println("Book not available!");
		    }

		    // 🔁 Return Book
		    static void returnBook() {
		        System.out.print("Enter Book ID: ");
		        int id = sc.nextInt();

		        for (Book b : books) {
		            if (b.id == id && b.issued) {
		                b.issued = false;
		                System.out.println("Book returned!");
		                return;
		            }
		        }
		        System.out.println("Invalid Book ID!");
		    }
		}

	
