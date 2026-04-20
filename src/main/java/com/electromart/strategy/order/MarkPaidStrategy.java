package com.electromart.strategy.order;

import com.electromart.entity.Order;
import com.electromart.entity.PaymentStatus;
import java.util.Objects;

public class MarkPaidStrategy implements OrderActionStrategy {

    @Override
    public void execute(Order order) {
        Objects.requireNonNull(order, "order must not be null");
        order.setPaymentStatus(PaymentStatus.PAID);
    }
}
