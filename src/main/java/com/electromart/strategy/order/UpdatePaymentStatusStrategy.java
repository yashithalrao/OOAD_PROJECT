package com.electromart.strategy.order;

import com.electromart.entity.Order;
import com.electromart.entity.PaymentStatus;
import java.util.Objects;

public class UpdatePaymentStatusStrategy implements OrderActionStrategy {

    private final PaymentStatus paymentStatus;

    public UpdatePaymentStatusStrategy(PaymentStatus paymentStatus) {
        this.paymentStatus = Objects.requireNonNull(paymentStatus, "paymentStatus must not be null");
    }

    @Override
    public void execute(Order order) {
        Objects.requireNonNull(order, "order must not be null");
        order.setPaymentStatus(paymentStatus);
    }
}
