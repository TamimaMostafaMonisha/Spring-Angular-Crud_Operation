package com.tclk.SpringWithAngular.DTO;

import com.tclk.SpringWithAngular.Entity.Product;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class ProductDTO {

    private Long id;
    private String name;
    private BigDecimal price;
    private Integer quantity;
    private Boolean available;
    private String supplierEmail;
    private LocalDate manufacturingDate;
    private LocalDateTime createdAt;
    @Enumerated(EnumType.STRING)
    private ProductDTO.Category category;
    private List<String> tags;
    private String description;
    private String longDescription;

    public enum Category{
        ELECTRONICS, CLOTHING, BOOKS, GROCERY, OTHER
    }




}

