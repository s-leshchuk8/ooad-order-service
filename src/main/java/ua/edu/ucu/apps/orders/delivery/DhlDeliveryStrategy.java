package ua.edu.ucu.apps.orders.delivery;

import java.util.List;
import ua.edu.ucu.apps.orders.order.Item;

public class DhlDeliveryStrategy implements Delivery {
    @Override
    public String deliver(List<Item> items) {
        return "DHL delivery (" + (items == null ? 0 : items.size()) + " items)";
    }
}
