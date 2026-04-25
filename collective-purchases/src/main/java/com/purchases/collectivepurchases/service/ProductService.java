package com.purchases.collectivepurchases.service;

import com.purchases.collectivepurchases.dto.ProductDTO;
import com.purchases.collectivepurchases.dto.ProductShortDTO;
import com.purchases.collectivepurchases.entity.Product;
import com.purchases.collectivepurchases.entity.User;
import com.purchases.collectivepurchases.mapper.ProductMapper;
import com.purchases.collectivepurchases.repository.ProductRepository;
import com.purchases.collectivepurchases.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final ProductMapper productMapper;

    /**
     * Создание товара
     */
    @Transactional
    public ProductDTO createProduct(Long sellerId, ProductDTO dto) {
        User seller = userRepository.findById(sellerId)
                .orElseThrow(() -> new RuntimeException("Продавец не найден"));

        Product product = productMapper.toEntity(dto);
        product.setSeller(seller);
        product.setIsActive(true);

        productRepository.save(product);

        return productMapper.toDTO(product);
    }

    /**
     * Обновление товара
     */
    @Transactional
    public ProductDTO updateProduct(Long productId, ProductDTO dto) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Товар не найден"));

        if (dto.getName() != null) {
            product.setName(dto.getName());
        }
        if (dto.getDescription() != null) {
            product.setDescription(dto.getDescription());
        }
        if (dto.getBasePrice() != null) {
            product.setBasePrice(dto.getBasePrice());
        }
        if (dto.getStockQuantity() != null) {
            product.setStockQuantity(dto.getStockQuantity());
        }
        if (dto.getImageUrl() != null) {
            product.setImageUrl(dto.getImageUrl());
        }

        productRepository.save(product);

        return productMapper.toDTO(product);
    }

    /**
     * Получение товара по ID
     */
    @Transactional(readOnly = true)
    public ProductDTO getProductById(Long productId) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Товар не найден"));

        return productMapper.toDTO(product);
    }

    /**
     * Получение всех товаров
     */
    @Transactional(readOnly = true)
    public List<ProductShortDTO> getAllProducts() {
        return productRepository.findByIsActiveTrue().stream()
                .map(productMapper::toShortDTO)
                .toList();
    }

    /**
     * Получение товаров продавца
     */
    @Transactional(readOnly = true)
    public List<ProductShortDTO> getSellerProducts(Long sellerId) {
        return productRepository.findBySellerId(sellerId).stream()
                .map(productMapper::toShortDTO)
                .toList();
    }

    /**
     * Удаление товара
     */
    @Transactional
    public void deleteProduct(Long productId) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Товар не найден"));

        product.setIsActive(false); // Мягкое удаление
        productRepository.save(product);
    }
}