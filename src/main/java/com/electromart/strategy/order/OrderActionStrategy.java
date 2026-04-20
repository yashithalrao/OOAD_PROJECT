package com.electromart.strategy.order;

import com.electromart.entity.Order;

public interface OrderActionStrategy {

    void execute(Order order);
}
