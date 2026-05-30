package com.tecnoweb.grupo21sa.communication;

import javax.mail.*;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import java.util.Properties;

/**
 * Envía respuestas por correo usando SMTP del servidor tecnoweb.
 */
public class SendEmail {

    private static final String MAIL_FROM = "grupo21sa@tecnoweb.org.bo";
    private static final String USERNAME  = "grupo21sa";
    private static final String PASSWORD  = "grup021grup021*";
    private static final String SMTP_HOST = "mail.tecnoweb.org.bo";
    private static final String SMTP_PORT = "25";

    public void sendEmail(String to, String subject, String body) {
        Properties props = new Properties();
        props.setProperty("mail.transport.protocol", "smtp");
        props.setProperty("mail.smtp.host", SMTP_HOST);
        props.setProperty("mail.smtp.port", SMTP_PORT);
        props.setProperty("mail.smtp.auth", "false");
        props.setProperty("mail.smtp.tls.enable", "true");

        Session session = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(USERNAME, PASSWORD);
            }
        });

        try {
            Message msg = new MimeMessage(session);
            msg.setFrom(new InternetAddress(MAIL_FROM));
            msg.setRecipients(Message.RecipientType.TO, InternetAddress.parse(to));
            msg.setSubject("RE: " + subject);
            msg.setText(body);
            Transport.send(msg);
            System.out.println("[SMTP] Respuesta enviada a: " + to);
        } catch (MessagingException e) {
            System.err.println("[SMTP ERROR] No se pudo enviar correo: " + e.getMessage());
        }
    }
}
