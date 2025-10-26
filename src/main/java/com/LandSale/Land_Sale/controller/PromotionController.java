package com.LandSale.Land_Sale.controller;

import com.LandSale.Land_Sale.entity.Promotion;
import com.LandSale.Land_Sale.entity.enums.PromotionType;
import com.LandSale.Land_Sale.service.PromotionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * REST Controller for managing Promotion operations.
 * Handles promotion requests, approvals, and viewing.
 */
@RestController
@RequestMapping("/api/promotions")
@CrossOrigin(origins = "*")
public class PromotionController {

    private final PromotionService promotionService;

    public PromotionController(PromotionService promotionService) {
        this.promotionService = promotionService;
    }

    // Seller creates promotion request
    @PostMapping
    public ResponseEntity<?> createPromotionRequest(@RequestBody CreatePromotionRequest request,
                                                     @RequestParam("email") String email) {
        try {
            Promotion promotion = promotionService.createPromotionRequest(
                    request.getLandListingId(),
                    email,
                    request.getPromotionType(),
                    request.getDescription(),
                    request.getDiscountPercentage(),
                    request.getStartDate(),
                    request.getEndDate()
            );
            return ResponseEntity.ok(promotion);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ErrorResponse(e.getMessage()));
        }
    }

    // Admin approves promotion
    @PostMapping("/{id}/approve")
    public ResponseEntity<?> approvePromotion(@PathVariable Long id,
                                              @RequestParam("email") String email) {
        try {
            Promotion promotion = promotionService.approvePromotion(id, email);
            return ResponseEntity.ok(promotion);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ErrorResponse(e.getMessage()));
        }
    }

    // Admin rejects promotion
    @PostMapping("/{id}/reject")
    public ResponseEntity<?> rejectPromotion(@PathVariable Long id,
                                             @RequestParam("email") String email,
                                             @RequestBody RejectRequest request) {
        try {
            Promotion promotion = promotionService.rejectPromotion(id, email, request.getReason());
            return ResponseEntity.ok(promotion);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ErrorResponse(e.getMessage()));
        }
    }

    // Get all promotions
    @GetMapping
    public ResponseEntity<List<Promotion>> getAllPromotions() {
        return ResponseEntity.ok(promotionService.getAllPromotions());
    }

    // Get promotions by seller
    @GetMapping("/seller")
    public ResponseEntity<List<Promotion>> getPromotionsBySeller(@RequestParam("email") String email) {
        try {
            return ResponseEntity.ok(promotionService.getPromotionsBySeller(email));
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    // Get pending promotions (for admin)
    @GetMapping("/pending")
    public ResponseEntity<List<Promotion>> getPendingPromotions() {
        return ResponseEntity.ok(promotionService.getPendingPromotions());
    }

    // Get active promotions (for buyers to view)
    @GetMapping("/active")
    public ResponseEntity<List<Promotion>> getActivePromotions() {
        return ResponseEntity.ok(promotionService.getActivePromotions());
    }

    // Delete promotion
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletePromotion(@PathVariable Long id) {
        try {
            promotionService.deletePromotion(id);
            return ResponseEntity.ok(new DeleteResponse("Promotion deleted successfully", id));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ErrorResponse(e.getMessage()));
        }
    }

    // Trigger activation of approved promotions
    @PostMapping("/activate")
    public ResponseEntity<?> activatePromotions() {
        try {
            promotionService.activatePromotions();
            return ResponseEntity.ok(new MessageResponse("Promotions activated"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ErrorResponse(e.getMessage()));
        }
    }

    // Trigger expiration of active promotions
    @PostMapping("/expire")
    public ResponseEntity<?> expirePromotions() {
        try {
            promotionService.expirePromotions();
            return ResponseEntity.ok(new MessageResponse("Promotions expired"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ErrorResponse(e.getMessage()));
        }
    }

    // DTOs
    public static class CreatePromotionRequest {
        private Long landListingId;
        private PromotionType promotionType;
        private String description;
        private BigDecimal discountPercentage;
        private LocalDateTime startDate;
        private LocalDateTime endDate;

        public Long getLandListingId() {
            return landListingId;
        }

        public void setLandListingId(Long landListingId) {
            this.landListingId = landListingId;
        }

        public PromotionType getPromotionType() {
            return promotionType;
        }

        public void setPromotionType(PromotionType promotionType) {
            this.promotionType = promotionType;
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public BigDecimal getDiscountPercentage() {
            return discountPercentage;
        }

        public void setDiscountPercentage(BigDecimal discountPercentage) {
            this.discountPercentage = discountPercentage;
        }

        public LocalDateTime getStartDate() {
            return startDate;
        }

        public void setStartDate(LocalDateTime startDate) {
            this.startDate = startDate;
        }

        public LocalDateTime getEndDate() {
            return endDate;
        }

        public void setEndDate(LocalDateTime endDate) {
            this.endDate = endDate;
        }
    }

    public static class RejectRequest {
        private String reason;

        public String getReason() {
            return reason;
        }

        public void setReason(String reason) {
            this.reason = reason;
        }
    }

    public static class ErrorResponse {
        private String message;

        public ErrorResponse(String message) {
            this.message = message;
        }

        public String getMessage() {
            return message;
        }

        public void setMessage(String message) {
            this.message = message;
        }
    }

    public static class DeleteResponse {
        private String message;
        private Long promotionId;

        public DeleteResponse(String message, Long promotionId) {
            this.message = message;
            this.promotionId = promotionId;
        }

        public String getMessage() {
            return message;
        }

        public void setMessage(String message) {
            this.message = message;
        }

        public Long getPromotionId() {
            return promotionId;
        }

        public void setPromotionId(Long promotionId) {
            this.promotionId = promotionId;
        }
    }

    public static class MessageResponse {
        private String message;

        public MessageResponse(String message) {
            this.message = message;
        }

        public String getMessage() {
            return message;
        }

        public void setMessage(String message) {
            this.message = message;
        }
    }
}
