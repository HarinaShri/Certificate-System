public class Certificate {
    String name;
    String course;
    String date;

    public Certificate(String name, String course, String date) {
        this.name = name;
        this.course = course;
        this.date = date;
    }

    public String generateCertificateText() {
        return "----- DIGITAL CERTIFICATE -----\n" +
               "Name: " + name + "\n" +
               "Course: " + course + "\n" +
               "Date: " + date + "\n" +
               "-------------------------------";
    }
}