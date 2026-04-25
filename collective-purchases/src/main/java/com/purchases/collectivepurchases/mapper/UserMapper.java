package com.purchases.collectivepurchases.mapper;

import com.purchases.collectivepurchases.dto.RegisterDTO;
import com.purchases.collectivepurchases.dto.UserShortDTO;
import com.purchases.collectivepurchases.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserMapper INSTANCE = Mappers.getMapper(UserMapper.class);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "passwordHash", ignore = true)
    @Mapping(target = "role", ignore = true)
    @Mapping(target = "isActive", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "lastLoginAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "createdGroups", ignore = true)
    @Mapping(target = "groupMemberships", ignore = true)
    @Mapping(target = "products", ignore = true)
    User toEntity(RegisterDTO dto);

    @Mapping(source = "id", target = "id")
    @Mapping(source = "username", target = "username")
    @Mapping(source = "email", target = "email")
    @Mapping(source = "firstName", target = "firstName")
    @Mapping(source = "lastName", target = "lastName")
    UserShortDTO toShortDTO(User user);
}