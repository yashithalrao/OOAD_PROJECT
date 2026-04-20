package com.electromart.factory;

import com.electromart.entity.CartItem;
import com.electromart.entity.Order;
import com.electromart.entity.OrderStatus;
import com.electromart.entity.PaymentStatus;
import com.electromart.entity.User;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

public final class OrderFactory {

    private OrderFactory() {
    }

    public static Order createOrder(User user, List<CartItem> items) {
        Objects.requireNonNull(user, "user must not be null");
        Objects.requireNonNull(items, "items must not be null");

        Order order = new Order();
        order.setUser(user);
        order.setStatus(OrderStatus.CREATED);
        order.setPaymentStatus(PaymentStatus.PENDING);
        order.setCreatedAt(LocalDateTime.now());
        return order;
    }
}
