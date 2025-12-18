package com.exam.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Entity
@Table(name = "orders")
@Data
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ma_don_hang")
    private Long id;

    @NotNull(message = "Ngày mua không được để trống")
    @Column(name = "ngay_mua", nullable = false)
    @DateTimeFormat(pattern = "dd/MM/yyyy")
    private LocalDate purchaseDate;

    @NotNull(message = "Số lượng không được để trống")
    @Min(value = 1, message = "Số lượng phải là số nguyên dương")
    @Column(name = "so_luong", nullable = false)
    private Integer quantity;

    @ManyToOne
    @JoinColumn(name = "ma_sp")
    private Product product;

    @Transient
    public Double getTotalPrice() {
        if (product == null || product.getPrice() == null || quantity == null) {
            return 0.0;
        }
        return product.getPrice() * quantity;
    }

    @AssertTrue(message = "Ngày mua phải lớn hơn ngày hiện tại")
    public boolean isPurchaseDateAfterNow() {
        if (purchaseDate == null) {
            return false;
        }
        return purchaseDate.isAfter(LocalDate.now());
    }
}
