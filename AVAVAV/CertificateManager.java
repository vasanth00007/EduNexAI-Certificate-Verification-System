import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class CertificateManager {

    private List<Certificate> certificates;

    public CertificateManager() {
        certificates = FileHandler.loadCertificates();
    }

    // Generate Auto Certificate ID
    private String generateCertificateId() {
        return "CERT" + (1001 + certificates.size());
    }

    // Generate Certificate
    public void generateCertificate(String studentName,
                                    String courseName,
                                    int validityYears) {

        String certificateId = generateCertificateId();

        Certificate certificate =
                new Certificate(
                        certificateId,
                        studentName,
                        courseName,
                        LocalDate.now(),
                        LocalDate.now().plusYears(validityYears)
                );

        certificates.add(certificate);

        FileHandler.saveCertificates(certificates);

        System.out.println("\n==================================");
        System.out.println("Certificate Generated Successfully");
        System.out.println("Certificate ID : " + certificateId);
        System.out.println("==================================");
    }

    // View All Certificates
    public void viewAllCertificates() {

        if (certificates.isEmpty()) {
            System.out.println("No certificates available.");
            return;
        }

        System.out.println("\n=================================================================================");
        System.out.printf("%-12s %-20s %-15s %-12s %-12s %-10s%n",
                "ID", "NAME", "COURSE", "ISSUE", "EXPIRY", "STATUS");
        System.out.println("=================================================================================");

        for (Certificate certificate : certificates) {
            System.out.println(certificate);
        }
    }

    // Verify Certificate
    public void verifyCertificate(String certificateId) {

        for (Certificate certificate : certificates) {

            if (certificate.getCertificateId()
                    .equalsIgnoreCase(certificateId)) {

                System.out.println("\n==========================================");
                System.out.println("     CERTIFICATE VERIFICATION RESULT");
                System.out.println("==========================================");

                System.out.println("Certificate ID : "
                        + certificate.getCertificateId());

                System.out.println("Student Name   : "
                        + certificate.getStudentName());

                System.out.println("Course         : "
                        + certificate.getCourseName());

                System.out.println("Issue Date     : "
                        + certificate.getIssueDate());

                System.out.println("Expiry Date    : "
                        + certificate.getExpiryDate());

                System.out.println("Status         : "
                        + certificate.getStatus());

                if (certificate.isValid()) {
                    System.out.println("\nRESULT : CERTIFICATE VERIFIED");
                } else {
                    System.out.println("\nRESULT : CERTIFICATE NOT VALID");
                }

                System.out.println("==========================================");

                FileHandler.writeVerificationLog(
                        certificateId +
                                " verified on " +
                                LocalDateTime.now()
                );

                return;
            }
        }

        System.out.println("Certificate not found.");
    }

    // Revoke Certificate
    public void revokeCertificate(String certificateId) {

        for (Certificate certificate : certificates) {

            if (certificate.getCertificateId()
                    .equalsIgnoreCase(certificateId)) {

                certificate.revokeCertificate();

                FileHandler.saveCertificates(certificates);

                System.out.println("Certificate revoked successfully.");

                return;
            }
        }

        System.out.println("Certificate not found.");
    }

    // Search By ID
    public void searchById(String certificateId) {

        for (Certificate certificate : certificates) {

            if (certificate.getCertificateId()
                    .equalsIgnoreCase(certificateId)) {

                System.out.println(certificate);
                return;
            }
        }

        System.out.println("Certificate not found.");
    }

    // Search By Student Name
    public void searchByStudentName(String name) {

        boolean found = false;

        for (Certificate certificate : certificates) {

            if (certificate.getStudentName()
                    .equalsIgnoreCase(name)) {

                System.out.println(certificate);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No certificates found.");
        }
    }

    // Statistics Dashboard
    public void showStatistics() {

        int total = certificates.size();
        int active = 0;
        int revoked = 0;

        for (Certificate certificate : certificates) {

            if (certificate.getStatus()
                    .equalsIgnoreCase("ACTIVE")) {

                active++;
            } else {
                revoked++;
            }
        }

        System.out.println("\n========== DASHBOARD ==========");
        System.out.println("Total Certificates : " + total);
        System.out.println("Active Certificates: " + active);
        System.out.println("Revoked Certificates: " + revoked);
        System.out.println("================================");
    }

    // View Verification History
    public void viewVerificationHistory() {
        FileHandler.displayLogs();
    }
}