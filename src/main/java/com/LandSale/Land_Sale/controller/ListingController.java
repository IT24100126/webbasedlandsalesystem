package com.LandSale.Land_Sale.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.LandSale.Land_Sale.entity.LandListing;
import com.LandSale.Land_Sale.service.ListingService;

/**
 * REST Controller for managing Land Listing CRUD operations.
 * All endpoints are prefixed with /api/listings.
 * NOTE: Authorization checks (is the listing owned by currentSellerId=1L)
 * are handled within the ListingService.
 */
@RestController
@RequestMapping("/api/listings")
@CrossOrigin(origins = "*")
public class ListingController {

    private final ListingService listingService;

    // Dependency Injection of the ListingService
    public ListingController(ListingService listingService) {
        this.listingService = listingService;
    }

    // 1. POST: Create a New Listing (Maps to POST /api/listings)
    @PostMapping
    public ResponseEntity<LandListing> createListing(@RequestBody LandListing listing) {
        LandListing createdListing = listingService.createListing(listing);
        // Returns 201 Created on success
        return new ResponseEntity<>(createdListing, HttpStatus.CREATED);
    }

    // 2. GET: Get All Listings for the Current Seller (Maps to GET /api/listings/my)
    @GetMapping("/my")
    public ResponseEntity<List<LandListing>> getMyListings() {
        List<LandListing> listings = listingService.getMyListings();
        return ResponseEntity.ok(listings); // Returns 200 OK
    }

    // 3. GET: Get a Single Listing by ID (Maps to GET /api/listings/{id})
    @GetMapping("/{id}")
    public ResponseEntity<LandListing> getListingById(@PathVariable Long id) {
        // Authorization check is handled in the service layer
        Optional<LandListing> listingOptional = listingService.getListingById(id);

        // Returns 200 OK if found, 404 Not Found otherwise (if ID not found OR not authorized)
        return listingOptional.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    // 4. PUT: Update an Existing Listing (Maps to PUT /api/listings/{id})
    @PutMapping("/{id}")
    public ResponseEntity<LandListing> updateListing(@PathVariable Long id, @RequestBody LandListing listingDetails) {
        LandListing updatedListing = listingService.updateListing(id, listingDetails);

        if (updatedListing != null) {
            // Returns 200 OK
            return ResponseEntity.ok(updatedListing);
        }

        // Returns 404 Not Found if listing ID is invalid or seller is unauthorized
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    // 5. DELETE: Soft Delete a Listing (Maps to DELETE /api/listings/{id})
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removeListing(@PathVariable Long id) {
        boolean success = listingService.removeListing(id);

        if (success) {
            // Returns 204 No Content (Standard successful DELETE response)
            return ResponseEntity.noContent().build();
        }
        // Returns 404 Not Found if the listing wasn't found or wasn't owned by the seller
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    // 6. GET: Get All Listings (Maps to GET /api/listings)
    @GetMapping
    public ResponseEntity<List<LandListing>> getAllListings() {
        List<LandListing> listings = listingService.getAllListings();
        return ResponseEntity.ok(listings);
    }

    // 7. PATCH: Update Listing Status (Admin only - Maps to PATCH /api/listings/{id}/status)
    @PatchMapping("/{id}/status")
    public ResponseEntity<LandListing> updateListingStatus(
            @PathVariable Long id,
            @RequestParam String status) {
        LandListing updatedListing = listingService.updateListingStatus(id, status);

        if (updatedListing != null) {
            return ResponseEntity.ok(updatedListing);
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
}
