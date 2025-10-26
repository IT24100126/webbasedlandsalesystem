package com.LandSale.Land_Sale.service;

import com.LandSale.Land_Sale.entity.LandListing;
import com.LandSale.Land_Sale.entity.Promotion;
import com.LandSale.Land_Sale.entity.User;
import com.LandSale.Land_Sale.entity.enums.PromotionStatus;
import com.LandSale.Land_Sale.entity.enums.PromotionType;
import com.LandSale.Land_Sale.repository.PromotionRepository;
import com.LandSale.Land_Sale.repository.UserRepository;
import com.LandSale.Land_Sale.repository.ListingRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

/**
 * Service layer for managing Promotion operations.
 * Handles promotion requests from sellers and approval by admins.
 */
@Service
public class PromotionService {

    private final PromotionRepository promotionRepository;
    private final UserRepository userRepository;
    private final ListingRepository listingRepository;

    public PromotionService(PromotionRepository promotionRepository,
                            UserRepository userRepository,
                            ListingRepository listingRepository) {
        this.promotionRepository = promotionRepository;
        this.userRepository = userRepository;
        this.listingRepository = listingRepository;
    }

    // Seller creates promotion request
    public Promotion createPromotionRequest(Long landListingId, String sellerEmail,
                                           PromotionType promotionType, String description,
                                           BigDecimal discountPercentage,
                                           LocalDateTime startDate, LocalDateTime endDate) {
        User seller = userRepository.findByEmail(sellerEmail)
                .orElseThrow(() -> new RuntimeException("Seller not found"));

        LandListing listing = listingRepository.findById(landListingId)
                .orElseThrow(() -> new RuntimeException("Land listing not found"));

        // Verify seller owns the listing
        if (!listing.getSellerId().equals(seller.getUserId())) {
            throw new RuntimeException("You can only create promotions for your own listings");
        }

        Promotion promotion = new Promotion();
        promotion.setLandListing(listing);
        promotion.setRequestedBy(seller);
        promotion.setPromotionType(promotionType);
        promotion.setDescription(description);
        promotion.setDiscountPercentage(discountPercentage);
        promotion.setStartDate(startDate);
        promotion.setEndDate(endDate);
        promotion.setStatus(PromotionStatus.PENDING);
        promotion.setCreatedAt(LocalDateTime.now());
        promotion.setUpdatedAt(LocalDateTime.now());

        return promotionRepository.save(promotion);
    }

    // Admin approves promotion
    public Promotion approvePromotion(Long promotionId, String adminEmail) {
        Promotion promotion = promotionRepository.findById(promotionId)
                .orElseThrow(() -> new RuntimeException("Promotion not found"));

        User admin = userRepository.findByEmail(adminEmail)
                .orElseThrow(() -> new RuntimeException("Admin not found"));

        promotion.setStatus(PromotionStatus.APPROVED);
        promotion.setApprovedBy(admin);
        promotion.setUpdatedAt(LocalDateTime.now());

        // If start date is now or past, set to ACTIVE
        if (promotion.getStartDate().isBefore(LocalDateTime.now()) ||
            promotion.getStartDate().isEqual(LocalDateTime.now())) {
            promotion.setStatus(PromotionStatus.ACTIVE);
        }

        return promotionRepository.save(promotion);
    }

    // Admin rejects promotion
    public Promotion rejectPromotion(Long promotionId, String adminEmail, String reason) {
        Promotion promotion = promotionRepository.findById(promotionId)
                .orElseThrow(() -> new RuntimeException("Promotion not found"));

        User admin = userRepository.findByEmail(adminEmail)
                .orElseThrow(() -> new RuntimeException("Admin not found"));

        promotion.setStatus(PromotionStatus.REJECTED);
        promotion.setRejectionReason(reason);
        promotion.setApprovedBy(admin);
        promotion.setUpdatedAt(LocalDateTime.now());

        return promotionRepository.save(promotion);
    }

    // Activate approved promotions that have reached start date
    public void activatePromotions() {
        List<Promotion> approvedPromotions = promotionRepository.findByStatus(PromotionStatus.APPROVED);
        LocalDateTime now = LocalDateTime.now();

        for (Promotion promotion : approvedPromotions) {
            if (promotion.getStartDate().isBefore(now) || promotion.getStartDate().isEqual(now)) {
                promotion.setStatus(PromotionStatus.ACTIVE);
                promotion.setUpdatedAt(now);
                promotionRepository.save(promotion);
            }
        }
    }

    // Expire active promotions that have reached end date
    public void expirePromotions() {
        List<Promotion> activePromotions = promotionRepository.findByStatus(PromotionStatus.ACTIVE);
        LocalDateTime now = LocalDateTime.now();

        for (Promotion promotion : activePromotions) {
            if (promotion.getEndDate().isBefore(now)) {
                promotion.setStatus(PromotionStatus.EXPIRED);
                promotion.setUpdatedAt(now);
                promotionRepository.save(promotion);
            }
        }
    }

    // Get all promotions
    public List<Promotion> getAllPromotions() {
        return promotionRepository.findAll();
    }

    // Get promotions by seller
    public List<Promotion> getPromotionsBySeller(String sellerEmail) {
        User seller = userRepository.findByEmail(sellerEmail)
                .orElseThrow(() -> new RuntimeException("Seller not found"));
        return promotionRepository.findByRequestedBy(seller);
    }

    // Get pending promotions
    public List<Promotion> getPendingPromotions() {
        return promotionRepository.findByStatus(PromotionStatus.PENDING);
    }

    // Get active promotions (for buyers to view)
    public List<Promotion> getActivePromotions() {
        return promotionRepository.findByStatusIn(Arrays.asList(PromotionStatus.ACTIVE, PromotionStatus.APPROVED));
    }

    // Delete promotion
    public void deletePromotion(Long promotionId) {
        Promotion promotion = promotionRepository.findById(promotionId)
                .orElseThrow(() -> new RuntimeException("Promotion not found"));
        promotionRepository.delete(promotion);
    }

    // Get promotion by ID
    public Promotion getPromotionById(Long promotionId) {
        return promotionRepository.findById(promotionId)
                .orElseThrow(() -> new RuntimeException("Promotion not found"));
    }
}
