package com.exam.service;

import com.exam.model.Order;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.util.List;

public interface OrderService {

    Page<Order> findAll(Pageable pageable);

    Page<Order> findByDateRange(LocalDate startDate, LocalDate endDate, Pageable pageable);

    List<Order> findTopByTotalPrice(int limit);

    Order findById(Long id);

    // 🔥 SỬA Ở ĐÂY
    void update(Order order, Long productId);
}
