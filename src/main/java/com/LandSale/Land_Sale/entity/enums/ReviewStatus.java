package com.LandSale.Land_Sale.entity.enums;

/**
 * Enum for review status
 */
public enum ReviewStatus {
    PENDING,    // Waiting for admin approval
    APPROVED,   // Admin approved, visible to public
    REJECTED,   // Admin rejected
    FLAGGED     // Flagged for inappropriate content
}
