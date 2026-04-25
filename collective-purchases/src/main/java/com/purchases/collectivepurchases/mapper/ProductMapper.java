package com.purchases.collectivepurchases.mapper;

import com.purchases.collectivepurchases.dto.ProductDTO;
import com.purchases.collectivepurchases.dto.ProductShortDTO;
import com.purchases.collectivepurchases.entity.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    ProductMapper INSTANCE = Mappers.getMapper(ProductMapper.class);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "seller", ignore = true)
    @Mapping(target = "isActive", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "orderItems", ignore = true)
    @Mapping(target = "category", ignore = true)  // ← Оставляем (в DTO нет category)
    Product toEntity(ProductDTO dto);

    @Mapping(source = "category.id", target = "categoryId")  // ← Оставляем (categoryId есть в DTO)
    ProductDTO toDTO(Product product);

    ProductShortDTO toShortDTO(Product product);
}