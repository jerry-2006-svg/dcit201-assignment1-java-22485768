/* Jerry Oberko
22485768
Question 4
 */

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();


        service.add(new SmsNotification("0241234567", "Lectures start on Monday."));
        service.add(new EmailNotification("ama@st.ug.edu.gh", "Your registration has been confirmed by the faculty."));
        service.add(new PushNotification("tok_a1b2c3d4", "New results are available."));
        service.add(new SmsNotification("12345", "This one should fail."));
        service.add(new SmsNotification("0209876543",
                "Dear student, the end of semester examination timetable has been released. "
                        + "Please check your courses, dates and venues carefully, and report any clashes "
                        + "to the faculty office before Friday."));

        double total = service.sendAll();
        System.out.printf("%nTotal cost: GHS %.2f%n%n", total);

        service.scheduleAll("2027-01-11 08:00");
    }

}