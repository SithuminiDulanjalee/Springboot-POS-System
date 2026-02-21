package org.example.backend.service.custom.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.example.backend.dto.OrderDTO;
import org.example.backend.entity.Item;
import org.example.backend.entity.OrderDetail;
import org.example.backend.entity.Orders;
import org.example.backend.repository.CustomerRepository;
import org.example.backend.repository.ItemRepository;
import org.example.backend.repository.OrderDetailRepository;
import org.example.backend.repository.OrderRepository;
import org.example.backend.service.custom.OrderService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepo;
    private final OrderDetailRepository detailRepo;
    private final ItemRepository itemRepo;
    private final CustomerRepository customerRepo;

    @Override
    public void placeOrder(OrderDTO dto) {

        Item item = itemRepo.findById(Math.toIntExact(dto.getItemId())).orElseThrow();

        if (item.getItemQty() < dto.getQty()) {
            throw new RuntimeException("Insufficient stock");
        }

        double totalAmount = dto.getQty() * item.getUnitPrice();

        Orders order = new Orders(
                null,
                dto.getOrderDate(),
                dto.getCustomerId(),
                totalAmount
        );

        Orders savedOrder = orderRepo.save(order);

        detailRepo.save(new OrderDetail(
                null,
                savedOrder.getOrderId(),
                dto.getItemId(),
                dto.getQty(),
                item.getUnitPrice()
        ));

        item.setItemQty(item.getItemQty() - dto.getQty());
        itemRepo.save(item);
    }

    @Override
    public List<Object[]> getAllOrders() {
        return orderRepo.loadOrderView();
    }

    @Override
    public void deleteOrder(Integer orderId) {

        List<OrderDetail> details = detailRepo.findByOrderId(String.valueOf(orderId));

        for (OrderDetail d : details) {
            Item item = itemRepo.findById(Math.toIntExact(d.getItemId())).orElseThrow();
            item.setItemQty(item.getItemQty() + d.getQty());
            itemRepo.save(item);
        }

        detailRepo.deleteAll(details);
        orderRepo.deleteById(orderId);
    }
}