import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileHandler {

    private static final String CERTIFICATE_FILE = "certificates.dat";
    private static final String LOG_FILE = "verification_log.txt";

    public static void saveCertificates(List<Certificate> certificates) {

        try (ObjectOutputStream oos =
                     new ObjectOutputStream(
                             new FileOutputStream(CERTIFICATE_FILE))) {

            oos.writeObject(certificates);

        } catch (IOException e) {
            System.out.println("Error saving certificates.");
        }
    }

    @SuppressWarnings("unchecked")
    public static List<Certificate> loadCertificates() {

        File file = new File(CERTIFICATE_FILE);

        if (!file.exists()) {
            return new ArrayList<>();
        }

        try (ObjectInputStream ois =
                     new ObjectInputStream(
                             new FileInputStream(CERTIFICATE_FILE))) {

            return (List<Certificate>) ois.readObject();

        } catch (Exception e) {
            System.out.println("Error loading certificates.");
            return new ArrayList<>();
        }
    }

    public static void writeVerificationLog(String message) {

        try (BufferedWriter bw =
                     new BufferedWriter(
                             new FileWriter(LOG_FILE, true))) {

            bw.write(message);
            bw.newLine();

        } catch (IOException e) {
            System.out.println("Error writing log.");
        }
    }

    public static void displayLogs() {

        File file = new File(LOG_FILE);

        if (!file.exists()) {
            System.out.println("No verification history found.");
            return;
        }

        try (BufferedReader br =
                     new BufferedReader(
                             new FileReader(file))) {

            String line;

            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {
            System.out.println("Unable to read logs.");
        }
    }
}