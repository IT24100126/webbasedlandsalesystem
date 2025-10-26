package com.LandSale.Land_Sale.entity.enums;

/**
 * Enum for promotion request status
 */
public enum PromotionStatus {
    PENDING,    // Seller requested
    APPROVED,   // Admin approved
    REJECTED,   // Admin rejected
    ACTIVE,     // Currently running
    EXPIRED     // Promotion period ended
}
