import java.io.FileWriter;
import java.io.IOException;

public class CertificateStorage {

    public void saveToFile(Certificate cert) {
        try {
            FileWriter writer = new FileWriter("certificates.txt", true);
            writer.write(cert.generateCertificateText());
            writer.write("\n\n");
            writer.close();
        } catch (IOException e) {
            System.out.println("Error saving certificate.");
        }
    }
}