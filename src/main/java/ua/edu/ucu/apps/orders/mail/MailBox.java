package ua.edu.ucu.apps.orders.mail;

import java.util.ArrayList;
import java.util.List;

public class MailBox {
    private final MailTemplates templates;
    private final MailSender sender;
    private final List<MailInfo> queue = new ArrayList<>();

    public MailBox(MailTemplates templates, MailSender sender) {
        this.templates = templates;
        this.sender = sender;
    }

    public void addMailInfo(MailInfo info) {
        if (info == null) {
            throw new IllegalArgumentException("info must not be null");
        }
        queue.add(info);
    }

    public int size() {
        return queue.size();
    }

    public int sendAll() {
        int count = queue.size();
        for (MailInfo info : queue) {
            sender.send(templates.create(info));
        }
        queue.clear();
        return count;
    }
}
