package ua.edu.ucu.apps.orders.mail;

public class GiftMail implements MailTemplate {
    @Override
    public Mail create(Client client) {
        String gift = client.getAge() < 18 ? "chocolates" : "wine";
        String body = MailTemplate.greeting(client) + "\nWe have prepared a special gift of " + gift + " for you.";
        return new Mail(client.getEmail(), "A gift for you", body);
    }
}
