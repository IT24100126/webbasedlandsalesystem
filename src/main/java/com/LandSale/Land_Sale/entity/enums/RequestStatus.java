package com.LandSale.Land_Sale.entity.enums;

public enum RequestStatus {
    PENDING,       // buyer requested; admin hasn't forwarded
    FORWARDED,     // admin forwarded to seller
    SELLER_APPROVED,
    SELLER_REJECTED,
    ADMIN_APPROVED, // final — buyer allowed to download/view
    ADMIN_REJECTED
}
