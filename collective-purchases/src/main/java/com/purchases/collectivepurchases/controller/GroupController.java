package com.purchases.collectivepurchases.controller;

import com.purchases.collectivepurchases.dto.GroupCreateDTO;
import com.purchases.collectivepurchases.dto.GroupDTO;
import com.purchases.collectivepurchases.entity.Group;
import com.purchases.collectivepurchases.service.GroupService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/v1/groups")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class GroupController {

    private final GroupService groupService;

    /**
     * Создание новой группы
     */
    @PostMapping
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<GroupDTO> createGroup(
            @Valid @RequestBody GroupCreateDTO dto,
            Principal principal) {
        // Получаем ID текущего пользователя (заглушка - нужно доработать)
        Long userId = 1L; // TODO: получить из principal
        GroupDTO group = groupService.createGroup(userId, dto);
        return ResponseEntity.ok(group);
    }

    /**
     * Получение всех групп
     */
    @GetMapping
    public ResponseEntity<List<GroupDTO>> getAllGroups() {
        List<GroupDTO> groups = groupService.getAllGroups();
        return ResponseEntity.ok(groups);
    }

    /**
     * Получение группы по ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<GroupDTO> getGroupById(@PathVariable Long id) {
        GroupDTO group = groupService.getGroupById(id);
        return ResponseEntity.ok(group);
    }

    /**
     * Присоединение к группе
     */
    @PostMapping("/{id}/join")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<GroupDTO> joinGroup(@PathVariable Long id, Principal principal) {
        Long userId = 1L; // TODO: получить из principal
        GroupDTO group = groupService.joinGroup(id, userId);
        return ResponseEntity.ok(group);
    }

    /**
     * Закрытие группы
     */
    @PostMapping("/{id}/close")
    @PreAuthorize("hasRole('ADMIN') or hasRole('SELLER')")
    public ResponseEntity<GroupDTO> closeGroup(@PathVariable Long id) {
        GroupDTO group = groupService.closeGroup(id);
        return ResponseEntity.ok(group);
    }

    /**
     * Отмена группы
     */
    @PostMapping("/{id}/cancel")
    @PreAuthorize("hasRole('ADMIN') or hasRole('SELLER')")
    public ResponseEntity<GroupDTO> cancelGroup(@PathVariable Long id) {
        GroupDTO group = groupService.cancelGroup(id);
        return ResponseEntity.ok(group);
    }

    /**
     * Группы по статусу
     */
    @GetMapping("/status/{status}")
    public ResponseEntity<List<GroupDTO>> getGroupsByStatus(@PathVariable Group.GroupStatus status) {
        List<GroupDTO> groups = groupService.getGroupsByStatus(status);
        return ResponseEntity.ok(groups);
    }
}