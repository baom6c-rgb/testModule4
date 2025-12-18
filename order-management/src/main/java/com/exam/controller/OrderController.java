package com.exam.controller;

import com.exam.model.Category;
import com.exam.model.Order;
import com.exam.service.CategoryService;
import com.exam.service.OrderService;
import com.exam.service.ProductService;
import org.springframework.data.domain.*;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;
    private final ProductService productService;
    private final CategoryService categoryService;

    public OrderController(OrderService orderService,
                           ProductService productService,
                           CategoryService categoryService) {
        this.orderService = orderService;
        this.productService = productService;
        this.categoryService = categoryService;
    }

    @GetMapping
    public String list(@RequestParam(defaultValue = "0") int page, Model model) {
        Pageable pageable = PageRequest.of(page, 5);
        Page<Order> orderPage = orderService.findAll(pageable);
        model.addAttribute("orderPage", orderPage);
        return "list";
    }

    @GetMapping("/filter")
    public String filterByDate(
            @RequestParam @DateTimeFormat(pattern = "dd/MM/yyyy") LocalDate startDate,
            @RequestParam @DateTimeFormat(pattern = "dd/MM/yyyy") LocalDate endDate,
            @RequestParam(defaultValue = "0") int page,
            Model model) {

        Pageable pageable = PageRequest.of(page, 5);
        Page<Order> orderPage = orderService.findByDateRange(startDate, endDate, pageable);

        model.addAttribute("orderPage", orderPage);
        model.addAttribute("startDate", startDate);
        model.addAttribute("endDate", endDate);

        return "list";
    }

    @GetMapping("/top")
    public String topOrders(@RequestParam int limit, Model model) {
        List<Order> orders = orderService.findTopByTotalPrice(limit);
        Page<Order> orderPage =
                new PageImpl<>(orders, PageRequest.of(0, orders.size()), orders.size());

        model.addAttribute("orderPage", orderPage);
        model.addAttribute("limit", limit);

        return "list";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id,
                           @RequestParam(required = false) Long categoryId,
                           Model model) {

        Order order = orderService.findById(id);
        model.addAttribute("order", order);

        List<Category> categories = categoryService.findAll();
        model.addAttribute("categories", categories);

        Category selectedCategory;

        if (categoryId != null) {
            selectedCategory = categoryService.findById(categoryId);
        } else if (order.getProduct() != null) {
            selectedCategory = order.getProduct().getCategory();
        } else {
            selectedCategory = null;
        }

        if (selectedCategory != null) {
            model.addAttribute("products",
                    productService.findByCategory(selectedCategory));
            model.addAttribute("selectedCategoryId", selectedCategory.getId());
        }

        return "edit";
    }

    @PostMapping("/update")
    public String update(@ModelAttribute Order order,
                         @RequestParam Long productId,
                         Model model) {

        if (order.getPurchaseDate() != null &&
                order.getPurchaseDate().isBefore(LocalDate.now())) {

            model.addAttribute("dateError",
                    "Ngày mua phải bắt đầu từ ngày hôm nay trở đi");

            model.addAttribute("order", order);
            model.addAttribute("categories", categoryService.findAll());

            if (order.getProduct() != null) {
                model.addAttribute("products",
                        productService.findByCategory(order.getProduct().getCategory()));
                model.addAttribute("selectedCategoryId",
                        order.getProduct().getCategory().getId());
            }

            return "edit";
        }

        if (order.getQuantity() == null || order.getQuantity() <= 0) {

            model.addAttribute("quantityError",
                    "Số lượng phải là số nguyên dương");

            model.addAttribute("order", order);
            model.addAttribute("categories", categoryService.findAll());

            if (order.getProduct() != null) {
                model.addAttribute("products",
                        productService.findByCategory(order.getProduct().getCategory()));
                model.addAttribute("selectedCategoryId",
                        order.getProduct().getCategory().getId());
            }

            return "edit";
        }

        orderService.update(order, productId);
        return "redirect:/orders";
    }
}
