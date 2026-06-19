import java.util.Scanner;

public class Menu {

    private CertificateManager manager;
    private Scanner sc;

    public Menu() {

        manager = new CertificateManager();
        sc = new Scanner(System.in);
    }

    public void showAdminMenu() {

        while (true) {

            System.out.println("\n======================================");
            System.out.println("          ADMIN DASHBOARD");
            System.out.println("======================================");
            System.out.println("1. Generate Certificate");
            System.out.println("2. View All Certificates");
            System.out.println("3. Search Certificate");
            System.out.println("4. Revoke Certificate");
            System.out.println("5. View Statistics");
            System.out.println("6. Verification History");
            System.out.println("7. Logout");
            System.out.println("======================================");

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

                    System.out.print("Student Name : ");
                    String studentName = sc.nextLine();

                    System.out.print("Course Name  : ");
                    String courseName = sc.nextLine();

                    System.out.print("Validity (Years): ");

                    int years;

                    try {
                        years = Integer.parseInt(sc.nextLine());
                    } catch (Exception e) {
                        System.out.println("Invalid number.");
                        break;
                    }

                    manager.generateCertificate(
                            studentName,
                            courseName,
                            years
                    );

                    break;

                case 2:

                    manager.viewAllCertificates();

                    break;

                case 3:

                    showSearchMenu();

                    break;

                case 4:

                    System.out.print(
                            "Enter Certificate ID: "
                    );

                    manager.revokeCertificate(
                            sc.nextLine()
                    );

                    break;

                case 5:

                    manager.showStatistics();

                    break;

                case 6:

                    manager.viewVerificationHistory();

                    break;

                case 7:

                    return;

                default:

                    System.out.println(
                            "Invalid choice."
                    );
            }
        }
    }

    public void showSearchMenu() {

        while (true) {

            System.out.println("\n========== SEARCH ==========");
            System.out.println("1. Search By Certificate ID");
            System.out.println("2. Search By Student Name");
            System.out.println("3. Back");
            System.out.println("============================");

            System.out.print("Enter choice: ");

            int choice;

            try {
                choice = Integer.parseInt(
                        sc.nextLine()
                );
            } catch (Exception e) {
                System.out.println(
                        "Invalid input."
                );
                continue;
            }

            switch (choice) {

                case 1:

                    System.out.print(
                            "Certificate ID: "
                    );

                    manager.searchById(
                            sc.nextLine()
                    );

                    break;

                case 2:

                    System.out.print(
                            "Student Name: "
                    );

                    manager.searchByStudentName(
                            sc.nextLine()
                    );

                    break;

                case 3:

                    return;

                default:

                    System.out.println(
                            "Invalid choice."
                    );
            }
        }
    }

    public void showStudentMenu() {

        while (true) {

            System.out.println(
                    "\n================================="
            );

            System.out.println(
                    "      STUDENT VERIFICATION"
            );

            System.out.println(
                    "================================="
            );

            System.out.println(
                    "1. Verify Certificate"
            );

            System.out.println(
                    "2. Back"
            );

            System.out.println(
                    "================================="
            );

            System.out.print(
                    "Enter choice: "
            );

            int choice;

            try {

                choice = Integer.parseInt(
                        sc.nextLine()
                );

            } catch (Exception e) {

                System.out.println(
                        "Invalid input."
                );

                continue;
            }

            switch (choice) {

                case 1:

                    System.out.print(
                            "Enter Certificate ID: "
                    );

                    manager.verifyCertificate(
                            sc.nextLine()
                    );

                    break;

                case 2:

                    return;

                default:

                    System.out.println(
                            "Invalid choice."
                    );
            }
        }
    }
}