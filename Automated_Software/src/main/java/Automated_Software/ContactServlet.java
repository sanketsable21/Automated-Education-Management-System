package Automated_Software;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Properties;

import jakarta.mail.Authenticator;
import jakarta.mail.Message;
import jakarta.mail.MessagingException;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/ContactServlet")
public class ContactServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String userEmail = request.getParameter("email");
        String subject = request.getParameter("subject");
        String messageText = request.getParameter("message");

        final String myEmail = "sumitpagare7506@gmail.com";  
        final String myPassword = "lewjtqzzackfadnu";  // 🔴 Replace with NEW one

        String content = "New Contact Message\n\n"
                + "Name: " + name + "\n"
                + "Email: " + userEmail + "\n\n"
                + "Message:\n" + messageText;

        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        Session session = Session.getInstance(props, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(myEmail, myPassword);
            }
        });

        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(myEmail));
            message.setRecipients(Message.RecipientType.TO,
                    InternetAddress.parse(myEmail));
            message.setSubject(subject);
            message.setText(content);

            Transport.send(message);

            response.sendRedirect("index.html?status=success");

            PrintWriter out = response.getWriter();
            out.println("<script>alert('Message sent successfully!');window.location='index.html';</script>");

        } catch (MessagingException e) {
            e.printStackTrace();
        }
    }
}
