package com.LandSale.Land_Sale.repository;

import com.LandSale.Land_Sale.entity.Promotion;
import com.LandSale.Land_Sale.entity.User;
import com.LandSale.Land_Sale.entity.enums.PromotionStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository interface for Promotion entity.
 */
@Repository
public interface PromotionRepository extends JpaRepository<Promotion, Long> {

    List<Promotion> findByRequestedBy(User requestedBy);

    List<Promotion> findByStatus(PromotionStatus status);

    List<Promotion> findByStatusIn(List<PromotionStatus> statuses);
}
