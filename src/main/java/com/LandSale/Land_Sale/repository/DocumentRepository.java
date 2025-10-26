package com.LandSale.Land_Sale.repository;

import com.LandSale.Land_Sale.entity.Document;
import com.LandSale.Land_Sale.entity.User;
import com.LandSale.Land_Sale.entity.enums.DocumentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository interface for Document entity.
 * Provides CRUD operations and custom queries for documents.
 */
@Repository
public interface DocumentRepository extends JpaRepository<Document, Long> {

    List<Document> findByUploadedBy(User uploadedBy);

    List<Document> findByStatus(DocumentStatus status);

    List<Document> findByPropertyId(Long propertyId);
}
