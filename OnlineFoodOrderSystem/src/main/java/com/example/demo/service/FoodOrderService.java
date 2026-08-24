package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.entity.FoodOrder;
import com.example.demo.exception.DuplicateOrderException;
import com.example.demo.exception.OrderNotFoundException;

@Service
public class FoodOrderService {

    private List<FoodOrder> orders = new ArrayList<>();

    // Initial records
    public FoodOrderService() {

        orders.add(new FoodOrder(
                1, "Rahul", "Pizza", 2, 500.0));

        orders.add(new FoodOrder(
                2, "Sneha", "Burger", 1, 150.0));

        orders.add(new FoodOrder(
                3, "Amit", "Biryani", 2, 600.0));
    }

    // GET ALL
    public List<FoodOrder> getAllOrders() {
        return orders;
    }

    // GET BY ID
    public FoodOrder getOrderById(Integer orderId) {

        return orders.stream()
                .filter(order ->
                        order.getOrderId().equals(orderId))
                .findFirst()
                .orElseThrow(() ->
                        new OrderNotFoundException(
                                "Order with ID "
                                + orderId
                                + " not found"));
    }

    // POST
    public FoodOrder addOrder(FoodOrder order) {

        boolean exists = orders.stream()
                .anyMatch(o ->
                        o.getOrderId().equals(order.getOrderId()));

        if (exists) {

            throw new DuplicateOrderException(
                    "Order ID "
                    + order.getOrderId()
                    + " already exists");
        }

        orders.add(order);

        return order;
    }

    // PUT
    public FoodOrder updateOrder(
            Integer orderId,
            FoodOrder updatedOrder) {

        FoodOrder existingOrder =
                getOrderById(orderId);

        existingOrder.setCustomerName(
                updatedOrder.getCustomerName());

        existingOrder.setFoodItem(
                updatedOrder.getFoodItem());

        existingOrder.setQuantity(
                updatedOrder.getQuantity());

        existingOrder.setPrice(
                updatedOrder.getPrice());

        return existingOrder;
    }

    // PATCH
    public FoodOrder patchOrder(
            Integer orderId,
            FoodOrder updatedOrder) {

        FoodOrder existingOrder =
                getOrderById(orderId);

        if (updatedOrder.getCustomerName() != null) {
            existingOrder.setCustomerName(
                    updatedOrder.getCustomerName());
        }

        if (updatedOrder.getFoodItem() != null) {
            existingOrder.setFoodItem(
                    updatedOrder.getFoodItem());
        }

        if (updatedOrder.getQuantity() != null) {
            existingOrder.setQuantity(
                    updatedOrder.getQuantity());
        }

        if (updatedOrder.getPrice() != null) {
            existingOrder.setPrice(
                    updatedOrder.getPrice());
        }

        return existingOrder;
    }

    // DELETE
    public void deleteOrder(Integer orderId) {

        FoodOrder order = getOrderById(orderId);

        orders.remove(order);
    }
}