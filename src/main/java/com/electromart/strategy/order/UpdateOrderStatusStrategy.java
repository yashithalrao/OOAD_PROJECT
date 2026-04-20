package com.electromart.strategy.order;

import com.electromart.entity.Order;
import com.electromart.entity.OrderStatus;
import java.util.Objects;

public class UpdateOrderStatusStrategy implements OrderActionStrategy {

    private final OrderStatus orderStatus;

    public UpdateOrderStatusStrategy(OrderStatus orderStatus) {
        this.orderStatus = Objects.requireNonNull(orderStatus, "orderStatus must not be null");
    }

    @Override
    public void execute(Order order) {
        Objects.requireNonNull(order, "order must not be null");
        order.setStatus(orderStatus);
    }
}
