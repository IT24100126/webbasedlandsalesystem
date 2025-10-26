package com.LandSale.Land_Sale.repository;

import com.LandSale.Land_Sale.entity.Document;
import com.LandSale.Land_Sale.entity.DocumentAccess;
import com.LandSale.Land_Sale.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for DocumentAccess entity.
 * Tracks which buyers have access to which documents.
 */
@Repository
public interface DocumentAccessRepository extends JpaRepository<DocumentAccess, Long> {

    Optional<DocumentAccess> findByDocumentAndBuyer(Document document, User buyer);

    List<DocumentAccess> findByDocument(Document document);

    List<DocumentAccess> findByBuyer(User buyer);
}
