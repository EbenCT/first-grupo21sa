package com.tecnoweb.grupo21sa.utils;

public class Email {
    private String from;
    private String subject;

    public Email(String from, String subject) {
        this.from    = from;
        this.subject = subject;
    }

    public String getFrom()    { return from; }
    public String getSubject() { return subject; }

    @Override
    public String toString() {
        return "Email{from='" + from + "', subject='" + subject + "'}";
    }
}
