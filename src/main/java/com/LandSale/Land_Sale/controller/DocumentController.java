package com.LandSale.Land_Sale.controller;

import com.LandSale.Land_Sale.entity.Document;
import com.LandSale.Land_Sale.entity.User;
import com.LandSale.Land_Sale.entity.Role;
import com.LandSale.Land_Sale.repository.DocumentAccessRepository;
import com.LandSale.Land_Sale.repository.UserRepository;
import com.LandSale.Land_Sale.service.DocumentService;
import org.springframework.core.io.Resource;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * REST Controller for managing Document operations.
 * Handles document upload, download, verification, and management.
 */
@RestController
@RequestMapping("/api/documents")
@CrossOrigin(origins = "*")
public class DocumentController {

    private final DocumentService documentService;
    private final UserRepository userRepository;
    private final DocumentAccessRepository accessRepository;

    public DocumentController(DocumentService documentService,
                              UserRepository userRepository,
                              DocumentAccessRepository accessRepository) {
        this.documentService = documentService;
        this.userRepository = userRepository;
        this.accessRepository = accessRepository;
    }

    // Upload document
    @PostMapping("/upload")
    public ResponseEntity<?> uploadDocument(@RequestParam("propertyId") Long propertyId,
                                            @RequestParam("file") MultipartFile file,
                                            @RequestParam("email") String email) {
        try {
            if (file.isEmpty()) {
                return ResponseEntity.badRequest().body(new ErrorResponse("File is empty"));
            }

            Document doc = documentService.uploadDocument(propertyId, file, email);
            return ResponseEntity.ok(new UploadResponse("Upload successful", doc));

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ErrorResponse("Upload failed: " + e.getMessage()));
        }
    }

    // Download document
    @GetMapping("/{id}/download")
    public ResponseEntity<?> downloadDocument(@PathVariable Long id, @RequestParam("email") String email) {
        try {
            Document doc = documentService.getDocumentById(id);
            User requester = userRepository.findByEmail(email)
                    .orElseThrow(() -> new RuntimeException("User not found"));

            boolean allowed = false;
            if (requester.getRole() == Role.ADMIN) {
                allowed = true;
            } else if (requester.getRole() == Role.SELLER && doc.getUploadedBy().getEmail().equals(email)) {
                allowed = true;
            } else if (requester.getRole() == Role.BUYER) {
                allowed = documentService.buyerHasAccess(doc, requester);
            }

            if (!allowed) {
                return ResponseEntity.status(HttpStatus.FORBIDDEN)
                        .body(new ErrorResponse("Access denied to document"));
            }

            Resource resource = documentService.loadAsResource(id);
            String contentType = doc.getFileType() != null ? doc.getFileType() : MediaType.APPLICATION_OCTET_STREAM_VALUE;

            return ResponseEntity.ok()
                    .contentType(MediaType.parseMediaType(contentType))
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + doc.getFileName() + "\"")
                    .body(resource);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ErrorResponse("Download failed: " + e.getMessage()));
        }
    }

    // Admin verifies document
    @PostMapping("/{id}/verify")
    public ResponseEntity<?> verifyDocument(@PathVariable Long id, @RequestBody VerifyRequest req) {
        try {
            Document d = documentService.verifyDocument(id, req.isApproved(), req.getReason());
            return ResponseEntity.ok(new UploadResponse("Document verification completed", d));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse("Verification failed: " + e.getMessage()));
        }
    }

    // Get all documents
    @GetMapping
    public ResponseEntity<List<Document>> getAllDocuments() {
        return ResponseEntity.ok(documentService.getAllDocuments());
    }

    // Get documents by seller
    @GetMapping("/seller")
    public ResponseEntity<?> getDocumentsBySeller(@RequestParam("email") String email) {
        try {
            List<Document> documents = documentService.getDocumentsByUser(email);
            return ResponseEntity.ok(documents);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse(e.getMessage()));
        }
    }

    // Get documents by property
    @GetMapping("/property/{propertyId}")
    public ResponseEntity<List<Document>> getDocumentsByProperty(@PathVariable Long propertyId) {
        return ResponseEntity.ok(documentService.getDocumentsByProperty(propertyId));
    }

    // Delete document
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteDocument(@PathVariable Long id) {
        try {
            documentService.deleteDocument(id);
            return ResponseEntity.ok(new DeleteResponse("Document deleted successfully", id));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ErrorResponse("Delete failed: " + e.getMessage()));
        }
    }

    // Update document name
    @PutMapping("/{id}/name")
    public ResponseEntity<?> updateDocumentName(@PathVariable Long id, @RequestBody UpdateNameRequest request) {
        try {
            Document updatedDoc = documentService.updateDocumentName(id, request.getNewFileName());
            return ResponseEntity.ok(new UploadResponse("Document name updated successfully", updatedDoc));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse("Update failed: " + e.getMessage()));
        }
    }

    // Response DTOs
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

    public static class UploadResponse {
        private String message;
        private Document document;

        public UploadResponse(String message, Document document) {
            this.message = message;
            this.document = document;
        }

        public String getMessage() {
            return message;
        }

        public void setMessage(String message) {
            this.message = message;
        }

        public Document getDocument() {
            return document;
        }

        public void setDocument(Document document) {
            this.document = document;
        }
    }

    public static class DeleteResponse {
        private String message;
        private Long documentId;

        public DeleteResponse(String message, Long documentId) {
            this.message = message;
            this.documentId = documentId;
        }

        public String getMessage() {
            return message;
        }

        public void setMessage(String message) {
            this.message = message;
        }

        public Long getDocumentId() {
            return documentId;
        }

        public void setDocumentId(Long documentId) {
            this.documentId = documentId;
        }
    }

    public static class VerifyRequest {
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

    public static class UpdateNameRequest {
        private String newFileName;

        public String getNewFileName() {
            return newFileName;
        }

        public void setNewFileName(String newFileName) {
            this.newFileName = newFileName;
        }
    }
}
