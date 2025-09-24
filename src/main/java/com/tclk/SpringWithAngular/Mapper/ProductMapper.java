package com.tclk.SpringWithAngular.Mapper;

import com.tclk.SpringWithAngular.DTO.ProductDTO;
import com.tclk.SpringWithAngular.Entity.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    // Convert Entity -> DTO
    public ProductDTO toDTO(Product product) {
        if (product == null) return null;

        ProductDTO dto = new ProductDTO();
        dto.setId(product.getId());
        dto.setName(product.getName());
        dto.setPrice(product.getPrice());
        dto.setQuantity(product.getQuantity());
        dto.setAvailable(product.getAvailable());
        dto.setSupplierEmail(product.getSupplierEmail());
        dto.setManufacturingDate(product.getManufacturingDate());
        dto.setCreatedAt(product.getCreatedAt());
        if (product.getCategory() != null) {
            dto.setCategory(ProductDTO.Category.valueOf(product.getCategory().name()));
        }
        dto.setTags(product.getTags());
        dto.setDescription(product.getDescription());
        dto.setLongDescription(product.getLongDescription());

        return dto;
    }

    // Convert DTO -> Entity
    public Product toEntity(ProductDTO dto) {
        if (dto == null) return null;

        Product product = new Product();
        product.setId(dto.getId());
        product.setName(dto.getName());
        product.setPrice(dto.getPrice());
        product.setQuantity(dto.getQuantity());
        product.setAvailable(dto.getAvailable());
        product.setSupplierEmail(dto.getSupplierEmail());
        product.setManufacturingDate(dto.getManufacturingDate());
        product.setCreatedAt(dto.getCreatedAt());
        if (dto.getCategory() != null) {
            try {
                product.setCategory(Product.Category.valueOf(dto.getCategory().name()));
            } catch (IllegalArgumentException e) {
                product.setCategory(Product.Category.OTHER);
            }
        }
        product.setTags(dto.getTags());
        product.setDescription(dto.getDescription());
        product.setLongDescription(dto.getLongDescription());

        return product;
    }
}
