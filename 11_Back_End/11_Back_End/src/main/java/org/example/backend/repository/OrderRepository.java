package org.example.backend.repository;

import org.example.backend.entity.Orders;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Orders, Integer> {

    @Query("""
        SELECT o.orderId,
               o.orderDate,
               c.cId,
               c.cName,
               i.itemId,
               i.itemName,
               d.qty,
               o.totalAmount
        FROM Orders o
        JOIN OrderDetail d ON o.orderId = d.orderId
        JOIN Customer c ON o.customerId = c.cId
        JOIN Item i ON d.itemId = i.itemId
    """)
    List<Object[]> loadOrderView();
}