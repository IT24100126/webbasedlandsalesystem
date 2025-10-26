package com.LandSale.Land_Sale.service;

import com.LandSale.Land_Sale.entity.LandListing;
import com.LandSale.Land_Sale.entity.Review;
import com.LandSale.Land_Sale.entity.User;
import com.LandSale.Land_Sale.entity.enums.ReviewStatus;
import com.LandSale.Land_Sale.repository.ListingRepository;
import com.LandSale.Land_Sale.repository.ReviewRepository;
import com.LandSale.Land_Sale.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Service layer for managing Review operations.
 * Handles review creation, moderation, and retrieval.
 */
@Service
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final UserRepository userRepository;
    private final ListingRepository listingRepository;

    public ReviewService(ReviewRepository reviewRepository,
                         UserRepository userRepository,
                         ListingRepository listingRepository) {
        this.reviewRepository = reviewRepository;
        this.userRepository = userRepository;
        this.listingRepository = listingRepository;
    }

    // Buyer creates a review
    public Review createReview(Long landListingId, String reviewerEmail,
                              Integer rating, String comment) {
        User reviewer = userRepository.findByEmail(reviewerEmail)
                .orElseThrow(() -> new RuntimeException("Reviewer not found"));

        LandListing listing = listingRepository.findById(landListingId)
                .orElseThrow(() -> new RuntimeException("Land listing not found"));

        // Validate rating
        if (rating < 1 || rating > 5) {
            throw new RuntimeException("Rating must be between 1 and 5");
        }

        Review review = new Review();
        review.setLandListing(listing);
        review.setReviewer(reviewer);
        review.setRating(rating);
        review.setComment(comment);
        review.setStatus(ReviewStatus.PENDING);
        review.setCreatedAt(LocalDateTime.now());
        review.setUpdatedAt(LocalDateTime.now());

        return reviewRepository.save(review);
    }

    // Admin approves review
    public Review approveReview(Long reviewId, String adminEmail) {
        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new RuntimeException("Review not found"));

        User admin = userRepository.findByEmail(adminEmail)
                .orElseThrow(() -> new RuntimeException("Admin not found"));

        review.setStatus(ReviewStatus.APPROVED);
        review.setModeratedBy(admin);
        review.setUpdatedAt(LocalDateTime.now());

        return reviewRepository.save(review);
    }

    // Admin rejects review
    public Review rejectReview(Long reviewId, String adminEmail, String reason) {
        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new RuntimeException("Review not found"));

        User admin = userRepository.findByEmail(adminEmail)
                .orElseThrow(() -> new RuntimeException("Admin not found"));

        review.setStatus(ReviewStatus.REJECTED);
        review.setRejectionReason(reason);
        review.setModeratedBy(admin);
        review.setUpdatedAt(LocalDateTime.now());

        return reviewRepository.save(review);
    }

    // Admin flags review
    public Review flagReview(Long reviewId, String adminEmail, String reason) {
        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new RuntimeException("Review not found"));

        User admin = userRepository.findByEmail(adminEmail)
                .orElseThrow(() -> new RuntimeException("Admin not found"));

        review.setStatus(ReviewStatus.FLAGGED);
        review.setRejectionReason(reason);
        review.setModeratedBy(admin);
        review.setUpdatedAt(LocalDateTime.now());

        return reviewRepository.save(review);
    }

    // Buyer updates their review (only if pending or rejected)
    public Review updateReview(Long reviewId, String reviewerEmail,
                              Integer rating, String comment) {
        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new RuntimeException("Review not found"));

        // Verify reviewer owns the review
        if (!review.getReviewer().getEmail().equals(reviewerEmail)) {
            throw new RuntimeException("You can only update your own reviews");
        }

        // Can only update pending or rejected reviews
        if (review.getStatus() != ReviewStatus.PENDING && review.getStatus() != ReviewStatus.REJECTED) {
            throw new RuntimeException("Cannot update approved or flagged reviews");
        }

        // Validate rating
        if (rating < 1 || rating > 5) {
            throw new RuntimeException("Rating must be between 1 and 5");
        }

        review.setRating(rating);
        review.setComment(comment);
        review.setStatus(ReviewStatus.PENDING); // Reset to pending for re-moderation
        review.setUpdatedAt(LocalDateTime.now());

        return reviewRepository.save(review);
    }

    // Delete review
    public void deleteReview(Long reviewId) {
        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new RuntimeException("Review not found"));
        reviewRepository.delete(review);
    }

    // Get all reviews
    public List<Review> getAllReviews() {
        return reviewRepository.findAll();
    }

    // Get reviews by reviewer
    public List<Review> getReviewsByReviewer(String reviewerEmail) {
        User reviewer = userRepository.findByEmail(reviewerEmail)
                .orElseThrow(() -> new RuntimeException("Reviewer not found"));
        return reviewRepository.findByReviewer(reviewer);
    }

    // Get reviews by land listing (approved only for public view)
    public List<Review> getApprovedReviewsByListing(Long listingId) {
        LandListing listing = listingRepository.findById(listingId)
                .orElseThrow(() -> new RuntimeException("Land listing not found"));
        return reviewRepository.findByLandListingAndStatus(listing, ReviewStatus.APPROVED);
    }

    // Get all reviews by land listing (for admin/seller)
    public List<Review> getAllReviewsByListing(Long listingId) {
        LandListing listing = listingRepository.findById(listingId)
                .orElseThrow(() -> new RuntimeException("Land listing not found"));
        return reviewRepository.findByLandListing(listing);
    }

    // Get pending reviews (for admin moderation)
    public List<Review> getPendingReviews() {
        return reviewRepository.findByStatus(ReviewStatus.PENDING);
    }

    // Get review by ID
    public Review getReviewById(Long reviewId) {
        return reviewRepository.findById(reviewId)
                .orElseThrow(() -> new RuntimeException("Review not found"));
    }
}
