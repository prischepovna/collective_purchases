package com.purchases.collectivepurchases.service;

import com.purchases.collectivepurchases.entity.DiscountTier;
import com.purchases.collectivepurchases.entity.Group;
import com.purchases.collectivepurchases.entity.GroupMember;
import com.purchases.collectivepurchases.entity.OrderItem;
import com.purchases.collectivepurchases.repository.DiscountTierRepository;
import com.purchases.collectivepurchases.repository.GroupMemberRepository;
import com.purchases.collectivepurchases.repository.OrderItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DiscountService {

    private final DiscountTierRepository discountTierRepository;
    private final GroupMemberRepository groupMemberRepository;
    private final OrderItemRepository orderItemRepository;

    /**
     * Расчет и распределение скидок для группы
     */
    @Transactional
    public void calculateAndDistributeDiscount(Long groupId) {
        List<GroupMember> members = groupMemberRepository.findByGroupId(groupId);

        // Считаем подтвержденных участников
        int participantCount = (int) members.stream()
                .filter(m -> m.getMemberStatus() == GroupMember.MemberStatus.CONFIRMED)
                .count();

        // Находим подходящий уровень скидки
        BigDecimal discountPercent = findApplicableDiscount(groupId, participantCount);

        // Применяем скидку ко всем участникам
        for (GroupMember member : members) {
            if (member.getMemberStatus() == GroupMember.MemberStatus.CONFIRMED) {
                applyDiscountToMember(member, discountPercent);
            }
        }
    }

    /**
     * Поиск применимого уровня скидки
     */
    private BigDecimal findApplicableDiscount(Long groupId, int participantCount) {
        List<DiscountTier> tiers = discountTierRepository.findByGroupIdOrderByMinParticipantsAsc(groupId);

        BigDecimal applicableDiscount = BigDecimal.ZERO;
        for (DiscountTier tier : tiers) {
            if (participantCount >= tier.getMinParticipants()) {
                applicableDiscount = tier.getDiscountPercent();
            } else {
                break;
            }
        }
        return applicableDiscount;
    }

    /**
     * Применение скидки к участнику
     */
    private void applyDiscountToMember(GroupMember member, BigDecimal discountPercent) {
        List<OrderItem> items = orderItemRepository.findByGroupIdAndUserId(
                member.getGroup().getId(),
                member.getUser().getId()
        );

        BigDecimal totalAmount = BigDecimal.ZERO;
        for (OrderItem item : items) {
            totalAmount = totalAmount.add(item.getTotalPrice());
        }

        BigDecimal discountAmount = totalAmount.multiply(discountPercent)
                .divide(BigDecimal.valueOf(100), 2, BigDecimal.ROUND_HALF_UP);
        BigDecimal finalAmount = totalAmount.subtract(discountAmount);

        member.setDiscountPercent(discountPercent);
        member.setFinalAmount(finalAmount);

        groupMemberRepository.save(member);
    }
}