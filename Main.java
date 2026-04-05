import java.util.*;

public class Main {
    private static List<User> users = new ArrayList<>();
    private static ExamService examService = new ExamService();
    private static User loggedInUser;

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to Online Examination System");

        while (loggedInUser == null) {
            System.out.println("\n1. Sign Up");
            System.out.println("2. Login");
            System.out.print("Choose: ");
            try {
                int choice = scanner.nextInt();
                scanner.nextLine();
                if (choice == 1) {
                    signUp(scanner);
                } else if (choice == 2) {
                    loggedInUser = login(scanner);
                    if (loggedInUser == null) {
                        System.out.println("Invalid credentials. Try again.");
                    }
                } else {
                    System.out.println("Invalid choice.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter 1 or 2.");
                scanner.nextLine();
            }
        }

        showMenu(scanner, loggedInUser);
    }

    private static void signUp(Scanner scanner) {
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        for (User u : users) {
            if (u.getUsername().equals(username)) {
                System.out.println("Username already exists. Try a different one.");
                return;
            }
        }
        System.out.print("Enter password: ");
        String password = scanner.nextLine();
        users.add(new User(username, password));
        System.out.println("Sign up successful! You can now login.");
    }

    private static User login(Scanner scanner) {
        if (users.isEmpty()) {
            System.out.println("No users registered. Please sign up first.");
            return null;
        }
        System.out.print("Username: ");
        String username = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();

        for (User user : users) {
            if (user.getUsername().equals(username) && user.getPassword().equals(password)) {
                return user;
            }
        }
        return null;
    }

    private static void showMenu(Scanner scanner, User user) {
        while (true) {
            System.out.println("\n--- Menu ---");
            System.out.println("1. Start Exam");
            System.out.println("2. View Result");
            System.out.println("3. Logout");
            System.out.println("4. Exit");
            System.out.print("Choose: ");
            try {
                int choice = scanner.nextInt();
                scanner.nextLine(); // consume newline

                switch (choice) {
                    case 1:
                        examService.startExam(user);
                        System.out.print("Retry exam? (y/n): ");
                        String retry = scanner.nextLine();
                        if (retry.equalsIgnoreCase("y")) {
                            continue; // retry
                        }
                        break;
                    case 2:
                        examService.viewResult(user);
                        break;
                    case 3:
                        loggedInUser = null; // logout
                        return;
                    case 4:
                        System.exit(0);
                    default:
                        System.out.println("Invalid choice.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine(); // consume
            }
        }
    }
}