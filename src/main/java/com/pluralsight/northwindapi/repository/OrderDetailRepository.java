package com.pluralsight.northwindapi.repository;
import com.pluralsight.northwindapi.model.OrderDetail;
import com.pluralsight.northwindapi.model.OrderDetailId;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface OrderDetailRepository extends JpaRepository<OrderDetail, OrderDetailId> {
    List<OrderDetail> findByOrderId(int orderId);
    void deleteByOrderId(int orderId);
}
