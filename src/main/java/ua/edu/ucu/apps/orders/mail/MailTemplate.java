package ua.edu.ucu.apps.orders.mail;

public interface MailTemplate {
    Mail create(Client client);

    static String greeting(Client client) {
        if (client.getAge() < 18) {
            return "Hi " + client.getName() + "!";
        }
        String title = client.getSex() == Sex.FEMALE ? "Ms." : "Mr.";
        return "Dear " + title + " " + client.getName() + ",";
    }
}
