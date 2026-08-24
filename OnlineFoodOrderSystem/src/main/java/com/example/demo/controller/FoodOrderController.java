package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.FoodOrder;
import com.example.demo.service.FoodOrderService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/orders")
public class FoodOrderController {

    @Autowired
    private FoodOrderService foodOrderService;

    // GET ALL
    @GetMapping
    public List<FoodOrder> getAllOrders() {

        return foodOrderService.getAllOrders();
    }

    // GET BY ID
    @GetMapping("/{orderId}")
    public FoodOrder getOrderById(
            @PathVariable Integer orderId) {

        return foodOrderService.getOrderById(orderId);
    }

    // POST
    @PostMapping
    public ResponseEntity<FoodOrder> addOrder(
            @Valid @RequestBody FoodOrder order) {

        FoodOrder savedOrder =
                foodOrderService.addOrder(order);

        return new ResponseEntity<>(
                savedOrder,
                HttpStatus.CREATED);
    }

    // PUT
    @PutMapping("/{orderId}")
    public FoodOrder updateOrder(
            @PathVariable Integer orderId,
            @Valid @RequestBody FoodOrder order) {

        return foodOrderService
                .updateOrder(orderId, order);
    }

    // PATCH
    @PatchMapping("/{orderId}")
    public FoodOrder patchOrder(
            @PathVariable Integer orderId,
            @RequestBody FoodOrder order) {

        return foodOrderService
                .patchOrder(orderId, order);
    }

    // DELETE
    @DeleteMapping("/{orderId}")
    public ResponseEntity<String> deleteOrder(
            @PathVariable Integer orderId) {

        foodOrderService.deleteOrder(orderId);

        return new ResponseEntity<>(
                "Order deleted successfully",
                HttpStatus.OK);
    }
}