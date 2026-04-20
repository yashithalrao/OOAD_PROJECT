package com.electromart.strategy.order;

import com.electromart.entity.Order;
import com.electromart.entity.OrderStatus;
import java.util.Objects;

public class CancelOrderStrategy implements OrderActionStrategy {

    @Override
    public void execute(Order order) {
        Objects.requireNonNull(order, "order must not be null");
        order.setStatus(OrderStatus.CANCELLED);
    }
}
