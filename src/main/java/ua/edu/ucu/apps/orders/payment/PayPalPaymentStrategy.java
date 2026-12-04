package ua.edu.ucu.apps.orders.payment;

public class PayPalPaymentStrategy implements Payment {
    private final String email;
    private double charged;

    public PayPalPaymentStrategy(String email) {
        this.email = email;
    }

    @Override
    public boolean pay(double amount) {
        if (amount <= 0 || !isValidEmail(email)) {
            return false;
        }
        charged += amount;
        return true;
    }

    public double getCharged() {
        return charged;
    }

    private static boolean isValidEmail(String value) {
        if (value == null || value.isBlank() || value.contains(" ")) {
            return false;
        }
        int at = value.indexOf('@');
        if (at <= 0 || at != value.lastIndexOf('@')) {
            return false;
        }
        String domain = value.substring(at + 1);
        int dot = domain.indexOf('.');
        return dot > 0 && dot < domain.length() - 1;
    }
}
