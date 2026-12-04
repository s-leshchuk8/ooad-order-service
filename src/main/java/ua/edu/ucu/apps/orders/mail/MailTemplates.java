package ua.edu.ucu.apps.orders.mail;

import java.util.EnumMap;
import java.util.Map;

public class MailTemplates {
    private final Map<MailCode, MailTemplate> templates = new EnumMap<>(MailCode.class);

    public MailTemplates() {
        register(MailCode.BIRTHDAY, new BirthdayMail());
        register(MailCode.GIFT, new GiftMail());
    }

    public final void register(MailCode code, MailTemplate template) {
        if (code == null || template == null) {
            throw new IllegalArgumentException("code and template must not be null");
        }
        templates.put(code, template);
    }

    public Mail create(MailInfo info) {
        if (info == null) {
            throw new IllegalArgumentException("info must not be null");
        }
        MailTemplate template = templates.get(info.mailCode());
        if (template == null) {
            throw new IllegalArgumentException("No template registered for " + info.mailCode());
        }
        return template.create(info.client());
    }
}
