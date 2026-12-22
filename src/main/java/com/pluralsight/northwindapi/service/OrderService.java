package com.pluralsight.northwindapi.service;
import com.pluralsight.northwindapi.model.Order;
import com.pluralsight.northwindapi.repository.OrderRepository;
import org.springframework.stereotype.Service;
import com.pluralsight.northwindapi.model.OrderDetail;
import com.pluralsight.northwindapi.repository.OrderDetailRepository;
import java.util.List;
import java.util.Optional;
@Service
public class OrderService {
    private final OrderRepository orderRepository;
    private final OrderDetailRepository orderDetailRepository;

    public OrderService(OrderRepository orderRepository, OrderDetailRepository orderDetailRepository) {
        this.orderRepository = orderRepository;
        this.orderDetailRepository = orderDetailRepository;
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Optional<Order> getOrderById(int id) {
        return orderRepository.findById(id);
    }

    public Order addOrder(Order order) {
        return orderRepository.save(order);
    }

    public Order updateOrder(Order order) {
        return orderRepository.save(order);
    }

    public void deleteOrder(int id) {
        orderRepository.deleteById(id);
    }

    public List<Order> getOrdersByCustomer(String customerId) {
        return orderRepository.findByCustomerId(customerId);
    }

    public List<Order> getOrdersByEmployee(int employeeId) {
        return orderRepository.findByEmployeeId(employeeId);
    }

    public boolean orderExists(int id) {
        return orderRepository.existsById(id);
    }

    public List<OrderDetail> getOrderDetails(int orderId) {
        return orderDetailRepository.findByOrderId(orderId);
    }
}
