package com.exam.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "product")
@Data
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ma_sp")
    private Long id;

    @Column(name = "ten_sp", nullable = false)
    private String name;

    @Column(name = "gia_sp", nullable = false)
    private Double price;

    @Column(name = "tinh_trang_sp")
    private String status;

    @ManyToOne
    @JoinColumn(name = "ma_loai_sp")
    private Category category;
}
