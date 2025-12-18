package com.exam.service.impl;

import com.exam.model.Order;
import com.exam.model.Product;
import com.exam.repository.OrderRepository;
import com.exam.repository.ProductRepository;
import com.exam.service.OrderService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    public OrderServiceImpl(OrderRepository orderRepository,
                            ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
    }

    @Override
    public Page<Order> findAll(Pageable pageable) {
        return orderRepository.findAll(pageable);
    }

    @Override
    public Page<Order> findByDateRange(LocalDate startDate,
                                       LocalDate endDate,
                                       Pageable pageable) {

        if (startDate == null || endDate == null) {
            throw new IllegalArgumentException("Ngày không được để trống");
        }

        if (endDate.isBefore(startDate)) {
            throw new IllegalArgumentException("Ngày kết thúc phải lớn hơn ngày bắt đầu");
        }

        return orderRepository.findByDateRange(startDate, endDate, pageable);
    }

    @Override
    public List<Order> findTopByTotalPrice(int limit) {
        if (limit <= 0) {
            throw new IllegalArgumentException("Số lượng phải là số nguyên dương");
        }

        Pageable pageable = PageRequest.of(0, limit);
        return orderRepository.findTopByTotalPrice(pageable);
    }

    @Override
    public Order findById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy đơn hàng"));
    }

    @Override
    public void update(Order order, Long productId) {

        Order existing = orderRepository.findById(order.getId())
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy đơn hàng"));

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy sản phẩm"));

        existing.setPurchaseDate(order.getPurchaseDate());
        existing.setQuantity(order.getQuantity());
        existing.setProduct(product);

        orderRepository.save(existing);
    }

}
