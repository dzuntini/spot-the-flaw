package com.example.orders;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrderService {

    private final OrderRepository orders;
    private final StockRepository stocks;
    private final Broker broker;

    public OrderService(OrderRepository orders, StockRepository stocks, Broker broker) {
        this.orders = orders;
        this.stocks = stocks;
        this.broker = broker;
    }

    @Transactional
    public Long place(String item, int quantity) {
        Order order = orders.save(new Order(item, quantity));
        broker.publish("OrderCreated", order.getId() + ";" + item + ";" + quantity);
        stocks.findById(item).orElseThrow().reserve(quantity);
        return order.getId();
    }
}
