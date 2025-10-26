package com.LandSale.Land_Sale.service;

import com.LandSale.Land_Sale.entity.Document;
import com.LandSale.Land_Sale.entity.DocumentAccess;
import com.LandSale.Land_Sale.entity.DocumentRequest;
import com.LandSale.Land_Sale.entity.User;
import com.LandSale.Land_Sale.entity.enums.RequestStatus;
import com.LandSale.Land_Sale.repository.DocumentAccessRepository;
import com.LandSale.Land_Sale.repository.DocumentRepository;
import com.LandSale.Land_Sale.repository.DocumentRequestRepository;
import com.LandSale.Land_Sale.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

/**
 * Service layer for managing DocumentRequest operations.
 * Handles the workflow: Buyer requests → Admin forwards → Seller decides → Admin finalizes
 */
@Service
public class DocumentRequestService {

    private final DocumentRequestRepository requestRepository;
    private final DocumentRepository documentRepository;
    private final UserRepository userRepository;
    private final DocumentAccessRepository accessRepository;

    public DocumentRequestService(DocumentRequestRepository requestRepository,
                                  DocumentRepository documentRepository,
                                  UserRepository userRepository,
                                  DocumentAccessRepository accessRepository) {
        this.requestRepository = requestRepository;
        this.documentRepository = documentRepository;
        this.userRepository = userRepository;
        this.accessRepository = accessRepository;
    }

    // Buyer creates a request
    public DocumentRequest createRequest(Long documentId, String buyerEmail) {
        Document doc = documentRepository.findById(documentId)
                .orElseThrow(() -> new RuntimeException("Document not found"));
        User buyer = userRepository.findByEmail(buyerEmail)
                .orElseThrow(() -> new RuntimeException("Buyer not found"));

        // Check if buyer already has a pending request
        List<RequestStatus> activeStatuses = Arrays.asList(
                RequestStatus.PENDING,
                RequestStatus.FORWARDED,
                RequestStatus.SELLER_APPROVED,
                RequestStatus.SELLER_REJECTED
        );

        Optional<DocumentRequest> existingRequest = requestRepository
                .findByDocumentAndBuyerAndStatusIn(doc, buyer, activeStatuses);

        if (existingRequest.isPresent()) {
            throw new RuntimeException("You already have a pending request for this document");
        }

        DocumentRequest dr = new DocumentRequest();
        dr.setDocument(doc);
        dr.setBuyer(buyer);
        dr.setStatus(RequestStatus.PENDING);
        dr.setCreatedAt(LocalDateTime.now());
        dr.setUpdatedAt(LocalDateTime.now());
        return requestRepository.save(dr);
    }

    // Admin forwards request to seller
    public DocumentRequest forwardToSeller(Long requestId) {
        DocumentRequest req = requestRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Request not found"));
        User seller = req.getDocument().getUploadedBy();
        req.setForwardedToSeller(seller);
        req.setStatus(RequestStatus.FORWARDED);
        req.setUpdatedAt(LocalDateTime.now());
        return requestRepository.save(req);
    }

    // Seller makes decision
    public DocumentRequest sellerDecision(Long requestId, boolean approved, String sellerEmail, String reason) {
        DocumentRequest req = requestRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Request not found"));

        // Verify seller is the document owner
        if (!req.getDocument().getUploadedBy().getEmail().equals(sellerEmail)) {
            throw new RuntimeException("Not authorized to decide this request");
        }

        if (approved) {
            req.setStatus(RequestStatus.SELLER_APPROVED);
        } else {
            req.setStatus(RequestStatus.SELLER_REJECTED);
        }

        req.setSellerDecisionReason(reason);
        req.setUpdatedAt(LocalDateTime.now());
        return requestRepository.save(req);
    }

    // Admin finalizes (grants or rejects)
    public DocumentRequest finalizeByAdmin(Long requestId, boolean approved, String adminEmail) {
        DocumentRequest req = requestRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Request not found"));

        if (approved) {
            // Create access record
            DocumentAccess access = new DocumentAccess();
            access.setDocument(req.getDocument());
            access.setBuyer(req.getBuyer());
            User admin = userRepository.findByEmail(adminEmail)
                    .orElseThrow(() -> new RuntimeException("Admin user not found"));
            access.setGrantedBy(admin);
            accessRepository.save(access);
            req.setStatus(RequestStatus.ADMIN_APPROVED);
        } else {
            req.setStatus(RequestStatus.ADMIN_REJECTED);
        }
        req.setUpdatedAt(LocalDateTime.now());
        return requestRepository.save(req);
    }

    public List<DocumentRequest> getAllRequests() {
        return requestRepository.findAll();
    }

    public List<DocumentRequest> getRequestsByBuyer(String buyerEmail) {
        User buyer = userRepository.findByEmail(buyerEmail)
                .orElseThrow(() -> new RuntimeException("Buyer not found"));
        return requestRepository.findByBuyer(buyer);
    }

    public List<DocumentRequest> getRequestsBySeller(String sellerEmail) {
        User seller = userRepository.findByEmail(sellerEmail)
                .orElseThrow(() -> new RuntimeException("Seller not found"));
        return requestRepository.findByForwardedToSeller(seller);
    }

    public List<DocumentRequest> getPendingRequests() {
        return requestRepository.findByStatus(RequestStatus.PENDING);
    }

    public DocumentRequest getRequestById(Long requestId) {
        return requestRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Request not found"));
    }
}
