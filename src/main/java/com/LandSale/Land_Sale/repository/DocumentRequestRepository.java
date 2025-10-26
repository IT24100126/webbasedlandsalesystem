package com.LandSale.Land_Sale.repository;

import com.LandSale.Land_Sale.entity.Document;
import com.LandSale.Land_Sale.entity.DocumentRequest;
import com.LandSale.Land_Sale.entity.User;
import com.LandSale.Land_Sale.entity.enums.RequestStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for DocumentRequest entity.
 * Handles document access requests from buyers.
 */
@Repository
public interface DocumentRequestRepository extends JpaRepository<DocumentRequest, Long> {

    List<DocumentRequest> findByDocument(Document document);

    List<DocumentRequest> findByBuyer(User buyer);

    List<DocumentRequest> findByForwardedToSeller(User seller);

    List<DocumentRequest> findByStatus(RequestStatus status);

    Optional<DocumentRequest> findByDocumentAndBuyerAndStatusIn(Document document, User buyer, List<RequestStatus> statuses);
}
