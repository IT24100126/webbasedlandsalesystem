package com.LandSale.Land_Sale.service;

import com.LandSale.Land_Sale.entity.Document;
import com.LandSale.Land_Sale.entity.DocumentAccess;
import com.LandSale.Land_Sale.entity.DocumentRequest;
import com.LandSale.Land_Sale.entity.User;
import com.LandSale.Land_Sale.entity.enums.DocumentStatus;
import com.LandSale.Land_Sale.repository.DocumentAccessRepository;
import com.LandSale.Land_Sale.repository.DocumentRepository;
import com.LandSale.Land_Sale.repository.DocumentRequestRepository;
import com.LandSale.Land_Sale.repository.UserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Service layer for managing Document operations.
 * Handles file upload, download, verification, and access control.
 */
@Service
public class DocumentService {

    private final DocumentRepository documentRepository;
    private final UserRepository userRepository;
    private final DocumentAccessRepository accessRepository;
    private final DocumentRequestRepository requestRepository;
    private final Path storageLocation;

    public DocumentService(DocumentRepository documentRepository,
                           UserRepository userRepository,
                           DocumentAccessRepository accessRepository,
                           DocumentRequestRepository requestRepository,
                           @Value("${file.storage.location:uploads}") String storageLocation) {
        this.documentRepository = documentRepository;
        this.userRepository = userRepository;
        this.accessRepository = accessRepository;
        this.requestRepository = requestRepository;
        this.storageLocation = Paths.get(storageLocation).toAbsolutePath().normalize();

        try {
            Files.createDirectories(this.storageLocation);
        } catch (IOException e) {
            throw new RuntimeException("Could not create storage folder", e);
        }
    }

    public Document uploadDocument(Long propertyId, MultipartFile file, String userEmail) throws IOException {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        String filename = System.currentTimeMillis() + "_" + file.getOriginalFilename();
        Path target = storageLocation.resolve(filename);
        Files.copy(file.getInputStream(), target, StandardCopyOption.REPLACE_EXISTING);

        Document doc = new Document();
        doc.setPropertyId(propertyId);
        doc.setFileName(file.getOriginalFilename());
        doc.setFileType(file.getContentType());
        doc.setFilePath(target.toString());
        doc.setUploadedBy(user);
        doc.setStatus(DocumentStatus.PENDING);
        doc.setCreatedAt(LocalDateTime.now());
        doc.setUpdatedAt(LocalDateTime.now());

        return documentRepository.save(doc);
    }

    public Document verifyDocument(Long documentId, boolean approved, String reason) {
        Document doc = documentRepository.findById(documentId)
                .orElseThrow(() -> new RuntimeException("Document not found"));

        if (approved) {
            doc.setStatus(DocumentStatus.VERIFIED);
            doc.setRejectionReason(null);
        } else {
            doc.setStatus(DocumentStatus.REJECTED);
            doc.setRejectionReason(reason);
        }
        doc.setUpdatedAt(LocalDateTime.now());
        return documentRepository.save(doc);
    }

    public Resource loadAsResource(Long documentId) {
        Document doc = documentRepository.findById(documentId)
                .orElseThrow(() -> new RuntimeException("Document not found"));
        try {
            Path file = Paths.get(doc.getFilePath());
            UrlResource resource = new UrlResource(file.toUri());
            if (resource.exists() || resource.isReadable()) {
                return resource;
            } else {
                throw new RuntimeException("Could not read file: " + doc.getFileName());
            }
        } catch (MalformedURLException e) {
            throw new RuntimeException("File not found", e);
        }
    }

    public boolean buyerHasAccess(Document document, User buyer) {
        Optional<DocumentAccess> access = accessRepository.findByDocumentAndBuyer(document, buyer);
        return access.isPresent();
    }

    public void deleteDocument(Long documentId) {
        Document doc = documentRepository.findById(documentId)
                .orElseThrow(() -> new RuntimeException("Document not found"));

        // Delete related DocumentAccess records
        List<DocumentAccess> documentAccesses = accessRepository.findByDocument(doc);
        if (!documentAccesses.isEmpty()) {
            accessRepository.deleteAll(documentAccesses);
        }

        // Delete related DocumentRequest records
        List<DocumentRequest> documentRequests = requestRepository.findByDocument(doc);
        if (!documentRequests.isEmpty()) {
            requestRepository.deleteAll(documentRequests);
        }

        // Delete file from storage
        try {
            Path filePath = Paths.get(doc.getFilePath());
            Files.deleteIfExists(filePath);
        } catch (IOException e) {
            throw new RuntimeException("Failed to delete file from storage: " + e.getMessage());
        }

        // Delete document
        documentRepository.deleteById(documentId);
    }

    public Document updateDocumentName(Long documentId, String newFileName) {
        Document doc = documentRepository.findById(documentId)
                .orElseThrow(() -> new RuntimeException("Document not found"));

        doc.setFileName(newFileName);
        doc.setUpdatedAt(LocalDateTime.now());

        return documentRepository.save(doc);
    }

    public List<Document> getAllDocuments() {
        return documentRepository.findAll();
    }

    public List<Document> getDocumentsByUser(String userEmail) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return documentRepository.findByUploadedBy(user);
    }

    public List<Document> getDocumentsByProperty(Long propertyId) {
        return documentRepository.findByPropertyId(propertyId);
    }

    public Document getDocumentById(Long documentId) {
        return documentRepository.findById(documentId)
                .orElseThrow(() -> new RuntimeException("Document not found"));
    }
}
