package com.tclk.SpringWithAngular.Entity;



import jakarta.persistence.*;
import lombok.Data;
import org.springframework.boot.autoconfigure.web.WebProperties;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private BigDecimal price;
    private Integer quantity;
    private Boolean available;
    private String supplierEmail;
    private LocalDate manufacturingDate;
    private LocalDateTime createdAt;

    @Enumerated(EnumType.STRING)
    private Category category;

    @ElementCollection
    private List<String> tags;

    @Lob
    private String description;

    @Column(columnDefinition = "TEXT")
    private String longDescription;

    public enum Category{
        ELECTRONICS, CLOTHING, BOOKS, GROCERY, OTHER
    }


}
