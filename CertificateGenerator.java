public class CertificateGenerator {

    public Certificate createCertificate(String name, String course, String date) {
        return new Certificate(name, course, date);
    }
}
