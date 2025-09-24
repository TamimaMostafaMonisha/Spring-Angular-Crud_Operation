package com.tclk.SpringWithAngular.Service;

import com.tclk.SpringWithAngular.DTO.ProductDTO;
import com.tclk.SpringWithAngular.Entity.Product;
import com.tclk.SpringWithAngular.Exception.ResourceNotFoundException;
import com.tclk.SpringWithAngular.Mapper.ProductMapper;
import com.tclk.SpringWithAngular.Repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService {

    private final ProductRepository productRepo;

    public ProductService(ProductRepository productRepo) {
        this.productRepo = productRepo;
    }

    // Create a product
    public ProductDTO createProduct(ProductDTO dto) {
        Product product = ProductMapper.toEntity(dto);
        return ProductMapper.toDTO(productRepo.save(product));
    }

    // Read all products
    public List<ProductDTO> getAllProducts() {
        return productRepo.findAll()
                .stream()
                .map(ProductMapper::toDTO)
                .collect(Collectors.toList());
    }

    // Read product by ID
    public ProductDTO getProductById(Long id) {
        Product product = productRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
        return ProductMapper.toDTO(product);
    }

    // Update product
    public ProductDTO updateProduct(Long id, ProductDTO dto) {
        Product existing = productRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));

        // Update fields using mapper safely
        Product updatedEntity = ProductMapper.toEntity(dto);

        existing.setName(updatedEntity.getName());
        existing.setPrice(updatedEntity.getPrice());
        existing.setQuantity(updatedEntity.getQuantity());
        existing.setAvailable(updatedEntity.getAvailable());
        existing.setSupplierEmail(updatedEntity.getSupplierEmail());
        existing.setManufacturingDate(updatedEntity.getManufacturingDate());
        existing.setCreatedAt(updatedEntity.getCreatedAt());
        existing.setCategory(updatedEntity.getCategory()); // Safe enum handling
        existing.setTags(updatedEntity.getTags());
        existing.setDescription(updatedEntity.getDescription());
        existing.setLongDescription(updatedEntity.getLongDescription());

        Product saved = productRepo.save(existing);
        return ProductMapper.toDTO(saved);
    }

    // Delete product
    public void deleteProduct(Long id) {
        Product existing = productRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
        productRepo.delete(existing);
    }

    // Get products by availability
    public List<ProductDTO> getProductsByStatus(Boolean status) {
        return productRepo.findByAvailable(status)
                .stream()
                .map(ProductMapper::toDTO)
                .collect(Collectors.toList());
    }
}
