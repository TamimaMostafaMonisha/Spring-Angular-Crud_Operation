package com.tclk.SpringWithAngular.Repository;

import com.tclk.SpringWithAngular.DTO.ProductDTO;
import com.tclk.SpringWithAngular.Entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<ProductDTO> findByAvailable(Boolean available);
    List<ProductDTO> findByCategory(ProductDTO category);
    List<ProductDTO> findByPriceBetween(BigDecimal minPrice, BigDecimal maxPrice);


}
