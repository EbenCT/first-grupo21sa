package com.tecnoweb.grupo21sa.utils;

import javax.mail.internet.MimeUtility;
import java.io.UnsupportedEncodingException;

/**
 * Extrae From y Subject de un correo en texto plano (raw POP3).
 */
public class Extractor {

    public static Email getEmail(String rawText) {
        return new Email(getFrom(rawText), getSubject(rawText));
    }

    private static String getFrom(String rawText) {
        String search = "Return-Path: <";
        int begin = rawText.indexOf(search);
        if (begin == -1) {
            // Fallback: buscar "From: "
            search = "From: ";
            begin  = rawText.indexOf(search);
            if (begin == -1) return "Unknown";
            begin += search.length();
            int end = rawText.indexOf("\n", begin);
            return end == -1 ? rawText.substring(begin).trim()
                             : rawText.substring(begin, end).trim().replaceAll("[<>]", "");
        }
        begin += search.length();
        int end = rawText.indexOf(">", begin);
        return end == -1 ? "Unknown" : rawText.substring(begin, end);
    }

    private static String getSubject(String rawText) {
        String search = "Subject: ";
        int begin = rawText.indexOf(search);
        if (begin == -1) return "No Subject";

        begin += search.length();
        int end = rawText.indexOf("\n", begin);

        StringBuilder subject;
        if (end == -1) {
            subject = new StringBuilder(rawText.substring(begin).trim());
        } else {
            subject = new StringBuilder(rawText.substring(begin, end).trim());
            // Manejar subject multi-línea codificado
            while (true) {
                int nextStart = end + 1;
                if (nextStart >= rawText.length()) break;
                int nextEnd = rawText.indexOf("\n", nextStart);
                if (nextEnd == -1) nextEnd = rawText.length();
                String nextLine = rawText.substring(nextStart, nextEnd).trim();
                if (nextLine.isEmpty() || nextLine.matches("^[A-Za-z-]+:.*")) break;
                subject.append(" ").append(nextLine);
                end = nextEnd;
            }
        }
        return decodeMime(subject.toString().trim());
    }

    private static String decodeMime(String encoded) {
        try {
            return MimeUtility.decodeText(encoded);
        } catch (UnsupportedEncodingException e) {
            return encoded;
        }
    }
}
