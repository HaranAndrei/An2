package businessLayer;

import dataAccessLayer.OrderDA;
import model.Order;
import java.util.List;

public class OrderService {
    private final OrderDA orderDA = new OrderDA();

    public List<Order> getAllOrders() {
        return orderDA.getAllOrders();
    }

    public void addOrder(Order o) {
        orderDA.addOrder(o);
    }

    public void updateOrder(Order o) {
        orderDA.updateOrder(o);
    }

    public void removeOrder(int id) {
        orderDA.removeOrder(id);
    }

    public Order getOrderById(int id) {
        return orderDA.getOrderById(id);
    }
}