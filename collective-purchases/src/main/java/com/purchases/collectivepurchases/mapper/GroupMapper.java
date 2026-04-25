package com.purchases.collectivepurchases.mapper;

import com.purchases.collectivepurchases.dto.GroupCreateDTO;
import com.purchases.collectivepurchases.dto.GroupDTO;
import com.purchases.collectivepurchases.entity.Group;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {UserMapper.class})
public interface GroupMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "initiator", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "currentParticipants", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "closedAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "members", ignore = true)
    @Mapping(target = "orderItems", ignore = true)
    @Mapping(target = "discountTiers", ignore = true)
    Group toEntity(GroupCreateDTO dto);

    @Mapping(source = "initiator", target = "initiator")
    GroupDTO toDTO(Group group);
}