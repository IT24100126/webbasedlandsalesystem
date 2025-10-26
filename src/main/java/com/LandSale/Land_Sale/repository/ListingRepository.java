package com.LandSale.Land_Sale.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.LandSale.Land_Sale.entity.LandListing;

/**
 * Repository interface for LandListing entity.
 * Provides CRUD operations and custom queries for land listings.
 */
@Repository
public interface ListingRepository extends JpaRepository<LandListing, Long> {

    /**
     * Finds all LandListing entities where the sellerId matches the given Long.
     * Spring Data JPA automatically implements this method based on the name.
     */
    List<LandListing> findAllBySellerId(Long sellerId);
}
