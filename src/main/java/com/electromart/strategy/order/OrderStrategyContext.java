package com.electromart.strategy.order;

import com.electromart.entity.Order;
import java.util.Objects;

public final class OrderStrategyContext {

    private OrderStrategyContext() {
    }

    public static void executeStrategy(OrderActionStrategy strategy, Order order) {
        Objects.requireNonNull(strategy, "strategy must not be null");
        Objects.requireNonNull(order, "order must not be null");
        strategy.execute(order);
    }
}
