package com.exam.repository;

import com.exam.model.Order;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {

    @Query("""
        SELECT o
        FROM Order o
        WHERE o.purchaseDate BETWEEN :startDate AND :endDate
    """)
    Page<Order> findByDateRange(
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate,
            Pageable pageable
    );

    @Query("""
        SELECT o
        FROM Order o
        ORDER BY (o.product.price * o.quantity) DESC
    """)
    List<Order> findTopByTotalPrice(Pageable pageable);
}
