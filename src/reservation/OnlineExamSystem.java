package reservation;

import java.util.Scanner;

public class OnlineExamSystem {
		    static Scanner sc = new Scanner(System.in);
		    static String username = "admin";
		    static String password = "1234";

		    public static void main(String[] args) {

		        if (login()) {
		            while (true) {
		                System.out.println("\n1. Update Profile & Password");
		                System.out.println("2. Start Exam");
		                System.out.println("3. Logout");
		                System.out.print("Enter choice: ");

		                int choice = sc.nextInt();

		                switch (choice) {
		                    case 1:
		                        updateProfile();
		                        break;
		                    case 2:
		                        startExam();
		                        break;
		                    case 3:
		                        System.out.println("Logged out successfully!");
		                        return;
		                    default:
		                        System.out.println("Invalid choice");
		                }
		            }
		        } else {
		            System.out.println("Invalid login!");
		        }
		    }

		    static boolean login() {
		        System.out.println("===== Login =====");
		        System.out.print("Username: ");
		        String user = sc.next();

		        System.out.print("Password: ");
		        String pass = sc.next();

		        return user.equals(username) && pass.equals(password);
		    }

	
		    static void updateProfile() {
		        System.out.print("Enter new username: ");
		        username = sc.next();

		        System.out.print("Enter new password: ");
		        password = sc.next();

		        System.out.println("Profile updated successfully!");
		    }

		   
		    static void startExam() {

		        String[] questions = {
		            "1. Java is?\nA. Language\nB. Animal\nC. Food\nD. None",
		            "2. JVM stands for?\nA. Java Virtual Machine\nB. Java Very Machine\nC. Just Virtual Machine\nD. None"
		        };

		        char[] answers = {'A', 'A'};
		        char[] userAnswers = new char[questions.length];

		        System.out.println("\nExam started! You have 30 seconds...");

		        long startTime = System.currentTimeMillis();
		        long endTime = startTime + 30000; // 30 sec timer

		        for (int i = 0; i < questions.length; i++) {

		            if (System.currentTimeMillis() > endTime) {
		                System.out.println("\n⏰ Time up! Auto submitting...");
		                break;
		            }

		            System.out.println(questions[i]);
		            System.out.print("Answer: ");
		            userAnswers[i] = sc.next().toUpperCase().charAt(0);
		        }

		        submitExam(answers, userAnswers);
		    }

		  
		    static void submitExam(char[] correct, char[] user) {
		        int score = 0;

		        for (int i = 0; i < correct.length; i++) {
		            if (i < user.length && user[i] == correct[i]) {
		                score++;
		            }
		        }

		        System.out.println("\nExam Submitted!");
		        System.out.println("Your Score: " + score + "/" + correct.length);

	}

}
