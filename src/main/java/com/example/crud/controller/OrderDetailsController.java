package com.example.crud.controller;

import com.example.crud.model.OrderDetails;
import com.example.crud.repository.OrderDetailsRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/order-details")
@CrossOrigin(origins = "*")
public class OrderDetailsController {

    private final OrderDetailsRepository orderDetailsRepository;

    public OrderDetailsController(OrderDetailsRepository orderDetailsRepository) {
        this.orderDetailsRepository = orderDetailsRepository;
    }

    @GetMapping
    public List<OrderDetails> getAllOrderDetails() {
        return orderDetailsRepository.findAll();
    }

    @GetMapping("/{id}")
    public OrderDetails getOrderDetailsById(@PathVariable Long id) {
        return orderDetailsRepository.findById(id).orElse(null);
    }

    @PostMapping
    public OrderDetails createOrderDetails(@RequestBody OrderDetails orderDetails) {
        return orderDetailsRepository.save(orderDetails);
    }

    @PutMapping("/{id}")
    public OrderDetails updateOrderDetails(@PathVariable Long id, @RequestBody OrderDetails details) {
        OrderDetails orderDetails = orderDetailsRepository.findById(id).orElse(null);
        if (orderDetails != null) {
            orderDetails.setQuantite(details.getQuantite());
            orderDetails.setOrder(details.getOrder());
            orderDetails.setProduct(details.getProduct());
            return orderDetailsRepository.save(orderDetails);
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public void deleteOrderDetails(@PathVariable Long id) {
        orderDetailsRepository.deleteById(id);
    }
}