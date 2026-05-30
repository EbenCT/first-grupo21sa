package com.tecnoweb.grupo21sa.communication;

import com.tecnoweb.grupo21sa.interfaces.IEmailEventListener;
import com.tecnoweb.grupo21sa.utils.Command;
import com.tecnoweb.grupo21sa.utils.Email;
import com.tecnoweb.grupo21sa.utils.Extractor;

import javax.security.sasl.AuthenticationException;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Thread que hace polling al servidor POP3 cada 5 segundos.
 * Al detectar correos nuevos, los parsea y dispara el evento onReceiveEmailEvent.
 */
public class MailVerificationThread implements Runnable {

    private static final int    PORT_POP = 110;
    private static final String HOST     = "mail.tecnoweb.org.bo";
    private static final String USER     = "grupo21sa";
    private static final String PASSWORD = "grup021grup021*";
    private static final int    INTERVAL_MS = 5000; // 5 segundos

    private Socket           socket;
    private BufferedReader   input;
    private DataOutputStream output;
    private IEmailEventListener emailEventListener;

    public void setEmailEventListener(IEmailEventListener listener) {
        this.emailEventListener = listener;
    }

    @Override
    public void run() {
        System.out.println("[MAIL] Thread de verificacion iniciado. Polling cada " + INTERVAL_MS / 1000 + "s.");
        while (true) {
            try {
                List<Email> emails = null;
                int count = 0;

                socket = new Socket(HOST, PORT_POP);
                input  = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                output = new DataOutputStream(socket.getOutputStream());
                System.out.println("[MAIL] Conexion POP3 establecida.");

                authenticate(USER, PASSWORD);

                count = getEmailCount();
                if (count > 0) {
                    System.out.println("[MAIL] " + count + " correo(s) nuevo(s).");
                    emails = fetchEmails(count);
                    deleteEmails(count);
                }

                output.writeBytes(Command.quit());
                input.readLine();
                closeResources();
                System.out.println("[MAIL] Conexion POP3 cerrada.");

                if (count > 0 && emailEventListener != null) {
                    emailEventListener.onReceiveEmailEvent(emails);
                }

                Thread.sleep(INTERVAL_MS);

            } catch (IOException e) {
                Logger.getLogger(MailVerificationThread.class.getName()).log(Level.SEVERE, "[MAIL ERROR] IO: " + e.getMessage());
                safeClose();
                try { Thread.sleep(INTERVAL_MS); } catch (InterruptedException ignored) {}
            } catch (InterruptedException e) {
                Logger.getLogger(MailVerificationThread.class.getName()).log(Level.SEVERE, "[MAIL ERROR] Interrumpido.");
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    private void authenticate(String user, String password) throws IOException {
        input.readLine(); // Banner del servidor
        output.writeBytes(Command.user(user));
        input.readLine();
        output.writeBytes(Command.pass(password));
        String response = input.readLine();
        if (response != null && response.contains("-ERR")) {
            throw new IOException("Autenticacion fallida: " + response);
        }
        System.out.println("[MAIL] Autenticacion exitosa.");
    }

    private int getEmailCount() throws IOException {
        output.writeBytes(Command.stat());
        String line = input.readLine();
        if (line == null || !line.startsWith("+OK")) return 0;
        String[] parts = line.split(" ");
        return parts.length > 1 ? Integer.parseInt(parts[1]) : 0;
    }

    private List<Email> fetchEmails(int count) throws IOException {
        List<Email> emails = new ArrayList<>();
        for (int i = 1; i <= count; i++) {
            output.writeBytes(Command.retr(i));
            String raw = readMultiline();
            Email email = Extractor.getEmail(raw);
            System.out.println("[MAIL] Leido: " + email);
            emails.add(email);
        }
        return emails;
    }

    private void deleteEmails(int count) throws IOException {
        for (int i = 1; i <= count; i++) {
            output.writeBytes(Command.dele(i));
            input.readLine();
        }
    }

    private String readMultiline() throws IOException {
        StringBuilder sb = new StringBuilder();
        String line;
        while ((line = input.readLine()) != null) {
            if (line.equals(".")) break;
            sb.append(line).append("\n");
        }
        return sb.toString();
    }

    private void closeResources() {
        try { if (input  != null) input.close();  } catch (IOException ignored) {}
        try { if (output != null) output.close(); } catch (IOException ignored) {}
        try { if (socket != null) socket.close(); } catch (IOException ignored) {}
    }

    private void safeClose() {
        try { closeResources(); } catch (Exception ignored) {}
    }
}
