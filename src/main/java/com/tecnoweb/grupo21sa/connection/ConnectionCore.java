package com.tecnoweb.grupo21sa.connection;

import com.tecnoweb.grupo21sa.command.CommandInterpreter;
import com.tecnoweb.grupo21sa.communication.MailVerificationThread;
import com.tecnoweb.grupo21sa.communication.SendEmail;
import com.tecnoweb.grupo21sa.interfaces.IEmailEventListener;
import com.tecnoweb.grupo21sa.utils.Email;

import java.util.List;

/**
 * Orquestador principal del sistema.
 * Conecta el Thread POP3 con el intérprete de comandos y el envío de respuestas.
 */
public class ConnectionCore {

    public static void start() {
        SendEmail sendEmail = new SendEmail();
        MailVerificationThread mailThread = new MailVerificationThread();

        mailThread.setEmailEventListener(new IEmailEventListener() {
            @Override
            public void onReceiveEmailEvent(List<Email> emails) {
                for (Email email : emails) {
                    System.out.println("[CORE] Procesando: " + email);
                    String from     = email.getFrom();
                    String subject  = email.getSubject();
                    String response = CommandInterpreter.interpret(subject);
                    System.out.println("[CORE] Respuesta: " + response);
                    sendEmail.sendEmail(from, subject, response);
                }
            }
        });

        Thread thread = new Thread(mailThread);
        thread.setName("MailVerificationThread-Grupo21sa");
        thread.setDaemon(false);
        thread.start();
        System.out.println("[CORE] Sistema First iniciado. Esperando correos en grupo21sa@tecnoweb.org.bo");
    }
}
