package com.LandSale.Land_Sale.controller;

import com.LandSale.Land_Sale.entity.DocumentRequest;
import com.LandSale.Land_Sale.service.DocumentRequestService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for managing DocumentRequest operations.
 * Handles the document access request workflow.
 */
@RestController
@RequestMapping("/api/document-requests")
@CrossOrigin(origins = "*")
public class DocumentRequestController {

    private final DocumentRequestService requestService;

    public DocumentRequestController(DocumentRequestService requestService) {
        this.requestService = requestService;
    }

    // Buyer creates request
    @PostMapping
    public ResponseEntity<?> createRequest(@RequestBody CreateRequestBody body, @RequestParam("email") String email) {
        try {
            DocumentRequest dr = requestService.createRequest(body.getDocumentId(), email);
            return ResponseEntity.ok(dr);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ErrorResponse(e.getMessage()));
        }
    }

    // Admin forwards to seller
    @PostMapping("/{id}/forward")
    public ResponseEntity<?> forwardRequest(@PathVariable Long id) {
        try {
            DocumentRequest dr = requestService.forwardToSeller(id);
            return ResponseEntity.ok(dr);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ErrorResponse(e.getMessage()));
        }
    }

    // Seller makes decision
    @PostMapping("/{id}/seller-decision")
    public ResponseEntity<?> sellerDecision(@PathVariable Long id,
                                            @RequestBody DecisionBody body,
                                            @RequestParam("email") String email) {
        try {
            DocumentRequest dr = requestService.sellerDecision(id, body.isApproved(), email, body.getReason());
            return ResponseEntity.ok(dr);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ErrorResponse(e.getMessage()));
        }
    }

    // Admin finalizes
    @PostMapping("/{id}/finalize")
    public ResponseEntity<?> finalizeRequest(@PathVariable Long id,
                                             @RequestBody DecisionBody body,
                                             @RequestParam("email") String email) {
        try {
            DocumentRequest dr = requestService.finalizeByAdmin(id, body.isApproved(), email);
            return ResponseEntity.ok(dr);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ErrorResponse(e.getMessage()));
        }
    }

    // Get all requests
    @GetMapping
    public ResponseEntity<List<DocumentRequest>> getAllRequests() {
        return ResponseEntity.ok(requestService.getAllRequests());
    }

    // Get requests by buyer
    @GetMapping("/buyer")
    public ResponseEntity<List<DocumentRequest>> getRequestsByBuyer(@RequestParam("email") String email) {
        return ResponseEntity.ok(requestService.getRequestsByBuyer(email));
    }

    // Get requests by seller
    @GetMapping("/seller")
    public ResponseEntity<List<DocumentRequest>> getRequestsBySeller(@RequestParam("email") String email) {
        return ResponseEntity.ok(requestService.getRequestsBySeller(email));
    }

    // Get pending requests
    @GetMapping("/pending")
    public ResponseEntity<List<DocumentRequest>> getPendingRequests() {
        return ResponseEntity.ok(requestService.getPendingRequests());
    }

    // DTOs
    public static class CreateRequestBody {
        private Long documentId;

        public Long getDocumentId() {
            return documentId;
        }

        public void setDocumentId(Long documentId) {
            this.documentId = documentId;
        }
    }

    public static class DecisionBody {
        private boolean approved;
        private String reason;

        public boolean isApproved() {
            return approved;
        }

        public void setApproved(boolean approved) {
            this.approved = approved;
        }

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
}
