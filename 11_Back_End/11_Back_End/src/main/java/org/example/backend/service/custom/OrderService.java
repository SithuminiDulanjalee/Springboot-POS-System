package org.example.backend.service.custom;

import org.example.backend.dto.OrderDTO;

import java.util.List;

public interface OrderService {
    public void placeOrder(OrderDTO dto);
    public void deleteOrder(Integer orderId);
    public List<Object[]> getAllOrders();
}
