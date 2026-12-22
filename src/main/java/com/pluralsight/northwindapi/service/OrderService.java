package com.pluralsight.northwindapi.service;
import com.pluralsight.northwindapi.model.Order;
import com.pluralsight.northwindapi.repository.OrderRepository;
import org.springframework.stereotype.Service;
import com.pluralsight.northwindapi.model.OrderDetail;
import com.pluralsight.northwindapi.repository.OrderDetailRepository;
import com.pluralsight.northwindapi.model.OrderItem;
import com.pluralsight.northwindapi.model.OrderRequest;
import com.pluralsight.northwindapi.exception.InvalidOrderException;
import com.pluralsight.northwindapi.repository.ProductRepository;
import java.time.LocalDate;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;
@Service
public class OrderService {
    private final OrderRepository orderRepository;
    private final OrderDetailRepository orderDetailRepository;
    private final ProductRepository productRepository;

    public OrderService(OrderRepository orderRepository, OrderDetailRepository orderDetailRepository, ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.orderDetailRepository = orderDetailRepository;
        this.productRepository = productRepository;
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

    @Transactional
    public void deleteOrder(int id) {
        orderDetailRepository.deleteByOrderId(id);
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

    @Transactional
    public Order addOrderWithDetails(OrderRequest request) {
        Order order = new Order();
        order.setCustomerId(request.getCustomerId());
        order.setEmployeeId(request.getEmployeeId());
        order.setOrderDate(LocalDate.now());

        Order savedOrder = orderRepository.save(order);

        for (OrderItem item : request.getItems()) {

            var product = productRepository.findById(item.getProductId());

            if (product.isEmpty()) {
                throw new InvalidOrderException(
                        "Product not found with ID: " + item.getProductId()
                );
            }
            OrderDetail detail = new OrderDetail();
            detail.setOrderId(savedOrder.getOrderId());
            detail.setProductId(item.getProductId());
            detail.setUnitPrice(product.get().getUnitPrice());
            detail.setQuantity(item.getQuantity());

            orderDetailRepository.save(detail);
        }
        return savedOrder;
    }
}
