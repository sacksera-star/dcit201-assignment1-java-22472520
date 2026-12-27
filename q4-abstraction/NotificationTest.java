// Name: Agumbillah Ted Sacksera | Student ID: 22472520 | Question 4

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0241234567", "Lab moved to Friday."));
        service.add(new EmailNotification("student@st.ug.edu.gh", "Your DCIT 201 results are ready to view online."));
        service.add(new PushNotification("tok_abc12345", "Lecture starts soon."));
        service.add(new SmsNotification("12345", "This one has a bad number."));
        service.add(new SmsNotification("0209876543", "Reminder: submit your work. ".repeat(7)));

        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);
        service.scheduleAll("2027-01-15 09:00");
    }
}
