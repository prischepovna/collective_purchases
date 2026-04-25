package com.purchases.collectivepurchases.controller;

import com.purchases.collectivepurchases.dto.ProductDTO;
import com.purchases.collectivepurchases.dto.ProductShortDTO;
import com.purchases.collectivepurchases.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ProductController {

    private final ProductService productService;

    /**
     * Создание товара
     */
    @PostMapping
    @PreAuthorize("hasRole('SELLER') or hasRole('ADMIN')")
    public ResponseEntity<ProductDTO> createProduct(
            @Valid @RequestBody ProductDTO dto) {
        Long sellerId = 1L; // TODO: получить из principal
        ProductDTO product = productService.createProduct(sellerId, dto);
        return ResponseEntity.ok(product);
    }

    /**
     * Получение всех товаров
     */
    @GetMapping
    public ResponseEntity<List<ProductShortDTO>> getAllProducts() {
        List<ProductShortDTO> products = productService.getAllProducts();
        return ResponseEntity.ok(products);
    }

    /**
     * Получение товара по ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<ProductDTO> getProductById(@PathVariable Long id) {
        ProductDTO product = productService.getProductById(id);
        return ResponseEntity.ok(product);
    }

    /**
     * Обновление товара
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('SELLER') or hasRole('ADMIN')")
    public ResponseEntity<ProductDTO> updateProduct(
            @PathVariable Long id,
            @Valid @RequestBody ProductDTO dto) {
        ProductDTO product = productService.updateProduct(id, dto);
        return ResponseEntity.ok(product);
    }

    /**
     * Удаление товара
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('SELLER') or hasRole('ADMIN')")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return ResponseEntity.ok().build();
    }

    /**
     * Товары продавца
     */
    @GetMapping("/seller/{sellerId}")
    public ResponseEntity<List<ProductShortDTO>> getSellerProducts(@PathVariable Long sellerId) {
        List<ProductShortDTO> products = productService.getSellerProducts(sellerId);
        return ResponseEntity.ok(products);
    }
}