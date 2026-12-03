
package Service_Implementation;

import java.util.Date;
import java.util.Properties;

import javax.mail.*;
import javax.mail.internet.*;

import Model_Layer.User;

public class EmailService {

    public static void sendLoginAcknowledgment(User user) {

        try {

            String username = System.getenv("MAIL_USERNAME");
            String password = System.getenv("MAIL_PASSWORD");

            if (username == null || username.isBlank() ||
                password == null || password.isBlank()) {

                System.out.println("Email credentials not configured.");
                return;
            }

            // Skip emails for fictional demo accounts
            if (user.getEmail().endsWith(".example")) {
                return;
            }

            Properties props = new Properties();

            props.put("mail.smtp.host", "smtp.gmail.com");
            props.put("mail.smtp.port", "587");
            props.put("mail.smtp.auth", "true");
            props.put("mail.smtp.starttls.enable", "true");
            props.put("mail.smtp.starttls.required", "true");

            props.put("mail.smtp.connectiontimeout", "5000");
            props.put("mail.smtp.timeout", "5000");
            props.put("mail.smtp.writetimeout", "5000");

            Session session = Session.getInstance(props,
                new Authenticator() {

                    @Override
                    protected PasswordAuthentication
                            getPasswordAuthentication() {

                        return new PasswordAuthentication(
                            username, password
                        );
                    }
                });

            Message message = new MimeMessage(session);

            message.setFrom(new InternetAddress(username));

            message.setRecipients(
                Message.RecipientType.TO,
                InternetAddress.parse(user.getEmail())
            );

            message.setSubject("Successful Login - FindBack");

            String body =
                "Hello " + user.getFullName() + ",\n\n" +
                "You have successfully logged in to FindBack.\n\n" +
                "Account Type: " + user.getRole() + "\n" +
                "Login Time: " + new Date() + "\n\n" +
                "If this login wasn't made by you, please contact your organization administrator.\n\n" +
                "Regards,\nFindBack Team";

            message.setText(body);

            Transport.send(message);

            System.out.println("Login acknowledgment email sent!");

        } catch (Exception e) {

            System.out.println(
                "Email could not be sent: " + e.getMessage()
            );
        }
    }
}
