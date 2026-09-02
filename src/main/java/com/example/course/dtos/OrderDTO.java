package com.example.course.dtos;

import java.io.Serializable;
import java.time.Instant;

import com.example.course.entities.Order;
import com.example.course.entities.enums.OrderStatus;

public class OrderDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private Long id;
    private Instant moment;
    private OrderStatus orderStatus;
    private UserDTO client;

    public OrderDTO() {}

    public OrderDTO(Order entity) {
        this.id = entity.getId();
        this.moment = entity.getMoment();
        this.orderStatus = entity.getOrderStatus();
        this.client = new UserDTO(entity.getClient());
    }

    public Long getId() { return id; }
    public Instant getMoment() { return moment; }
    public OrderStatus getOrderStatus() { return orderStatus; }
    public UserDTO getClient() { return client; }
}