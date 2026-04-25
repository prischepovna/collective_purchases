package com.purchases.collectivepurchases.service;

import com.purchases.collectivepurchases.dto.GroupCreateDTO;
import com.purchases.collectivepurchases.dto.GroupDTO;
import com.purchases.collectivepurchases.entity.Group;
import com.purchases.collectivepurchases.entity.GroupMember;
import com.purchases.collectivepurchases.entity.User;
import com.purchases.collectivepurchases.mapper.GroupMapper;
import com.purchases.collectivepurchases.repository.GroupMemberRepository;
import com.purchases.collectivepurchases.repository.GroupRepository;
import com.purchases.collectivepurchases.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class GroupService {

    private final GroupRepository groupRepository;
    private final GroupMemberRepository groupMemberRepository;
    private final UserRepository userRepository;
    private final DiscountService discountService;
    private final GroupMapper groupMapper;

    /**
     * Создание новой группы
     */
    @Transactional
    public GroupDTO createGroup(Long initiatorId, GroupCreateDTO dto) {
        User initiator = userRepository.findById(initiatorId)
                .orElseThrow(() -> new RuntimeException("Пользователь не найден"));

        if (dto.getDeadline().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Срок действия группы не может быть в прошлом");
        }

        // Маппинг DTO → Entity
        Group group = groupMapper.toEntity(dto);
        group.setInitiator(initiator);
        group.setStatus(Group.GroupStatus.DRAFT);
        group.setCurrentParticipants(1);

        groupRepository.save(group);

        // Добавляем инициатора как первого участника
        GroupMember member = GroupMember.builder()
                .group(group)
                .user(initiator)
                .memberStatus(GroupMember.MemberStatus.CONFIRMED)
                .build();
        groupMemberRepository.save(member);

        // Маппинг Entity → DTO
        return groupMapper.toDTO(group);
    }

    /**
     * Присоединение к группе
     */
    @Transactional
    public GroupDTO joinGroup(Long groupId, Long userId) {
        Group group = groupRepository.findById(groupId)
                .orElseThrow(() -> new RuntimeException("Группа не найдена"));

        if (group.getStatus() != Group.GroupStatus.ACTIVE) {
            throw new RuntimeException("Нельзя присоединиться к группе со статусом: " + group.getStatus());
        }

        if (group.getDeadline().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Срок действия группы истёк");
        }

        if (groupMemberRepository.existsByGroupIdAndUserId(groupId, userId)) {
            throw new RuntimeException("Вы уже участник этой группы");
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Пользователь не найден"));

        GroupMember member = GroupMember.builder()
                .group(group)
                .user(user)
                .memberStatus(GroupMember.MemberStatus.PENDING)
                .build();
        groupMemberRepository.save(member);

        // Обновляем счётчик
        group.setCurrentParticipants(group.getCurrentParticipants() + 1);

        // Проверяем условия для скидки
        checkGroupConditions(group);

        return groupMapper.toDTO(group);
    }

    /**
     * Закрытие группы
     */
    @Transactional
    public GroupDTO closeGroup(Long groupId) {
        Group group = groupRepository.findById(groupId)
                .orElseThrow(() -> new RuntimeException("Группа не найдена"));

        if (group.getStatus() != Group.GroupStatus.ACTIVE) {
            throw new RuntimeException("Можно закрыть только активную группу");
        }

        group.setStatus(Group.GroupStatus.CLOSED);
        group.setClosedAt(LocalDateTime.now());

        return groupMapper.toDTO(group);
    }

    /**
     * Отмена группы
     */
    @Transactional
    public GroupDTO cancelGroup(Long groupId) {
        Group group = groupRepository.findById(groupId)
                .orElseThrow(() -> new RuntimeException("Группа не найдена"));

        group.setStatus(Group.GroupStatus.CANCELLED);
        group.setClosedAt(LocalDateTime.now());

        return groupMapper.toDTO(group);
    }

    /**
     * Получение группы по ID
     */
    @Transactional(readOnly = true)
    public GroupDTO getGroupById(Long groupId) {
        Group group = groupRepository.findById(groupId)
                .orElseThrow(() -> new RuntimeException("Группа не найдена"));

        return groupMapper.toDTO(group);
    }

    /**
     * Получение всех групп
     */
    @Transactional(readOnly = true)
    public List<GroupDTO> getAllGroups() {
        return groupRepository.findAll().stream()
                .map(groupMapper::toDTO)
                .toList();
    }

    /**
     * Получение групп по статусу
     */
    @Transactional(readOnly = true)
    public List<GroupDTO> getGroupsByStatus(Group.GroupStatus status) {
        return groupRepository.findByStatus(status).stream()
                .map(groupMapper::toDTO)
                .toList();
    }

    /**
     * Проверка условий группы (минимум участников, дедлайн)
     */
    private void checkGroupConditions(Group group) {
        // Если достигнут минимум участников
        if (group.getCurrentParticipants() >= group.getMinParticipants()) {
            discountService.calculateAndDistributeDiscount(group.getId());
        }

        // Если истёк срок
        if (group.getDeadline().isBefore(LocalDateTime.now())) {
            if (group.getCurrentParticipants() >= group.getMinParticipants()) {
                group.setStatus(Group.GroupStatus.CLOSED);
            } else {
                group.setStatus(Group.GroupStatus.CANCELLED);
            }
            group.setClosedAt(LocalDateTime.now());
        }
    }
}