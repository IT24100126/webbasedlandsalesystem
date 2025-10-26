package com.LandSale.Land_Sale.entity;

import com.LandSale.Land_Sale.entity.enums.RequestStatus;
import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * DocumentRequest entity for managing buyer requests to access documents.
 * Tracks the workflow: Buyer requests → Admin forwards → Seller approves → Admin finalizes
 */
@Entity
@Table(name = "document_requests")
public class DocumentRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "document_id")
    private Document document;

    @ManyToOne
    @JoinColumn(name = "buyer_id")
    private User buyer;

    @Enumerated(EnumType.STRING)
    private RequestStatus status = RequestStatus.PENDING;

    @ManyToOne
    @JoinColumn(name = "forwarded_to_seller_id")
    private User forwardedToSeller;

    @Column(columnDefinition = "TEXT")
    private String sellerDecisionReason;

    private LocalDateTime createdAt = LocalDateTime.now();
    private LocalDateTime updatedAt = LocalDateTime.now();

    // Constructors
    public DocumentRequest() {}

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Document getDocument() {
        return document;
    }

    public void setDocument(Document document) {
        this.document = document;
    }

    public User getBuyer() {
        return buyer;
    }

    public void setBuyer(User buyer) {
        this.buyer = buyer;
    }

    public RequestStatus getStatus() {
        return status;
    }

    public void setStatus(RequestStatus status) {
        this.status = status;
    }

    public User getForwardedToSeller() {
        return forwardedToSeller;
    }

    public void setForwardedToSeller(User forwardedToSeller) {
        this.forwardedToSeller = forwardedToSeller;
    }

    public String getSellerDecisionReason() {
        return sellerDecisionReason;
    }

    public void setSellerDecisionReason(String sellerDecisionReason) {
        this.sellerDecisionReason = sellerDecisionReason;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
