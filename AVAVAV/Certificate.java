import java.io.Serializable;
import java.time.LocalDate;

public class Certificate implements Serializable {

    private static final long serialVersionUID = 1L;

    private String certificateId;
    private String studentName;
    private String courseName;
    private LocalDate issueDate;
    private LocalDate expiryDate;
    private String status;

    public Certificate(String certificateId,
                       String studentName,
                       String courseName,
                       LocalDate issueDate,
                       LocalDate expiryDate) {

        this.certificateId = certificateId;
        this.studentName = studentName;
        this.courseName = courseName;
        this.issueDate = issueDate;
        this.expiryDate = expiryDate;
        this.status = "ACTIVE";
    }

    public String getCertificateId() {
        return certificateId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getCourseName() {
        return courseName;
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public String getStatus() {
        return status;
    }

    public void revokeCertificate() {
        status = "REVOKED";
    }

    public boolean isValid() {

        if(status.equalsIgnoreCase("REVOKED")) {
            return false;
        }

        return expiryDate.isAfter(LocalDate.now())
                || expiryDate.isEqual(LocalDate.now());
    }

    @Override
    public String toString() {

        return String.format(
                "%-12s %-20s %-15s %-12s %-12s %-10s",
                certificateId,
                studentName,
                courseName,
                issueDate,
                expiryDate,
                status
        );
    }
}