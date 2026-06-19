import java.util.Scanner;

public class MainApp {

    private static final String ADMIN_USERNAME = "admin";
    private static final String ADMIN_PASSWORD = "admin123";

    public static void main(String[] args) {

        Menu menu = new Menu();
        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n==================================================");
            System.out.println("      EDUNEX AI CERTIFICATE VERIFICATION SYSTEM");
            System.out.println("==================================================");
            System.out.println("1. Admin Login");
            System.out.println("2. Student Portal");
            System.out.println("3. Exit");
            System.out.println("==================================================");

            System.out.print("Enter choice: ");

            int choice;

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid input.");
                continue;
            }

            switch (choice) {

                case 1:

                    System.out.println("\n========== ADMIN LOGIN ==========");

                    System.out.print("Username: ");
                    String username = sc.nextLine();

                    System.out.print("Password: ");
                    String password = sc.nextLine();

                    if (username.equals(ADMIN_USERNAME)
                            && password.equals(ADMIN_PASSWORD)) {

                        System.out.println("\nLogin Successful!");
                        menu.showAdminMenu();

                    } else {

                        System.out.println("Invalid Username or Password!");
                    }

                    break;

                case 2:

                    menu.showStudentMenu();

                    break;

                case 3:

                    System.out.println("\nThank You For Using EduNex AI!");
                    System.out.println("Exiting System...");

                    System.exit(0);

                    break;

                default:

                    System.out.println("Invalid choice.");
            }
        }
    }
}