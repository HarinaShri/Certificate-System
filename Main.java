import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Course: ");
        String course = sc.nextLine();

        String date = "2026";

        CertificateGenerator generator = new CertificateGenerator();
        Certificate cert = generator.createCertificate(name, course, date);

        CertificateStorage storage = new CertificateStorage();
        storage.saveToFile(cert);

        System.out.println("Certificates generated successfully");
    }
}
