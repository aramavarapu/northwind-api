package com.pluralsight.northwindapi.controller;
import com.pluralsight.northwindapi.model.Order;
import com.pluralsight.northwindapi.service.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize;
import com.pluralsight.northwindapi.model.OrderDetail;
import com.pluralsight.northwindapi.model.OrderRequest;
import com.pluralsight.northwindapi.exception.InvalidOrderException;
import java.util.List;
@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping
    public ResponseEntity<List<Order>> getAllOrders() {
        return ResponseEntity.ok(orderService.getAllOrders());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrderById(@PathVariable int id) {
        return orderService.getOrderById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<Order>> getOrdersByCustomer(
            @PathVariable String customerId) {
        return ResponseEntity.ok(orderService.getOrdersByCustomer(customerId));
    }

    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<List<Order>> getOrdersByEmployee(
            @PathVariable int employeeId) {
        return ResponseEntity.ok(orderService.getOrdersByEmployee(employeeId));
    }

    @PostMapping
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<Order> addOrder(@RequestBody Order order) {
        Order created = orderService.addOrder(order);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<Order> updateOrder(
            @PathVariable int id,
            @RequestBody Order order) {

        if (!orderService.orderExists(id)) {
            return ResponseEntity.notFound().build();
        }

        order.setOrderId(id);
        Order updated = orderService.updateOrder(order);

        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<Void> deleteOrder(@PathVariable int id) {

        if (!orderService.orderExists(id)) {
            return ResponseEntity.notFound().build();
        }

        orderService.deleteOrder(id);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/details")
    public ResponseEntity<List<OrderDetail>> getOrderDetails(@PathVariable int id) {

        if (!orderService.orderExists(id)) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(orderService.getOrderDetails(id));
    }

    @PostMapping("/with-details")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<Order> addOrderWithDetails(@RequestBody OrderRequest request) {

        try {
            Order savedOrder = orderService.addOrderWithDetails(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedOrder);

        } catch (InvalidOrderException e) {
            return ResponseEntity.badRequest().build();
        }
    }
}
