package com.LandSale.Land_Sale.controller;

import com.LandSale.Land_Sale.entity.Review;
import com.LandSale.Land_Sale.service.ReviewService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for managing Review operations.
 * Handles review creation, moderation, and retrieval.
 */
@RestController
@RequestMapping("/api/reviews")
@CrossOrigin(origins = "*")
public class ReviewController {

    private final ReviewService reviewService;

    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    // Buyer creates a review
    @PostMapping
    public ResponseEntity<?> createReview(@RequestBody CreateReviewRequest request,
                                          @RequestParam("email") String email) {
        try {
            Review review = reviewService.createReview(
                    request.getLandListingId(),
                    email,
                    request.getRating(),
                    request.getComment()
            );
            return ResponseEntity.ok(review);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ErrorResponse(e.getMessage()));
        }
    }

    // Buyer updates their review
    @PutMapping("/{id}")
    public ResponseEntity<?> updateReview(@PathVariable Long id,
                                          @RequestBody UpdateReviewRequest request,
                                          @RequestParam("email") String email) {
        try {
            Review review = reviewService.updateReview(
                    id,
                    email,
                    request.getRating(),
                    request.getComment()
            );
            return ResponseEntity.ok(review);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ErrorResponse(e.getMessage()));
        }
    }

    // Admin approves review
    @PostMapping("/{id}/approve")
    public ResponseEntity<?> approveReview(@PathVariable Long id,
                                           @RequestParam("email") String email) {
        try {
            Review review = reviewService.approveReview(id, email);
            return ResponseEntity.ok(review);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ErrorResponse(e.getMessage()));
        }
    }

    // Admin rejects review
    @PostMapping("/{id}/reject")
    public ResponseEntity<?> rejectReview(@PathVariable Long id,
                                          @RequestParam("email") String email,
                                          @RequestBody ModerationRequest request) {
        try {
            Review review = reviewService.rejectReview(id, email, request.getReason());
            return ResponseEntity.ok(review);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ErrorResponse(e.getMessage()));
        }
    }

    // Admin flags review
    @PostMapping("/{id}/flag")
    public ResponseEntity<?> flagReview(@PathVariable Long id,
                                        @RequestParam("email") String email,
                                        @RequestBody ModerationRequest request) {
        try {
            Review review = reviewService.flagReview(id, email, request.getReason());
            return ResponseEntity.ok(review);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ErrorResponse(e.getMessage()));
        }
    }

    // Delete review
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteReview(@PathVariable Long id) {
        try {
            reviewService.deleteReview(id);
            return ResponseEntity.ok(new DeleteResponse("Review deleted successfully", id));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ErrorResponse(e.getMessage()));
        }
    }

    // Get all reviews
    @GetMapping
    public ResponseEntity<List<Review>> getAllReviews() {
        return ResponseEntity.ok(reviewService.getAllReviews());
    }

    // Get reviews by reviewer
    @GetMapping("/reviewer")
    public ResponseEntity<?> getReviewsByReviewer(@RequestParam("email") String email) {
        try {
            return ResponseEntity.ok(reviewService.getReviewsByReviewer(email));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ErrorResponse(e.getMessage()));
        }
    }

    // Get approved reviews by listing (public)
    @GetMapping("/listing/{listingId}/approved")
    public ResponseEntity<?> getApprovedReviewsByListing(@PathVariable Long listingId) {
        try {
            return ResponseEntity.ok(reviewService.getApprovedReviewsByListing(listingId));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ErrorResponse(e.getMessage()));
        }
    }

    // Get all reviews by listing (admin/seller)
    @GetMapping("/listing/{listingId}")
    public ResponseEntity<?> getAllReviewsByListing(@PathVariable Long listingId) {
        try {
            return ResponseEntity.ok(reviewService.getAllReviewsByListing(listingId));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ErrorResponse(e.getMessage()));
        }
    }

    // Get pending reviews (for admin)
    @GetMapping("/pending")
    public ResponseEntity<List<Review>> getPendingReviews() {
        return ResponseEntity.ok(reviewService.getPendingReviews());
    }

    // DTOs
    public static class CreateReviewRequest {
        private Long landListingId;
        private Integer rating;
        private String comment;

        public Long getLandListingId() {
            return landListingId;
        }

        public void setLandListingId(Long landListingId) {
            this.landListingId = landListingId;
        }

        public Integer getRating() {
            return rating;
        }

        public void setRating(Integer rating) {
            this.rating = rating;
        }

        public String getComment() {
            return comment;
        }

        public void setComment(String comment) {
            this.comment = comment;
        }
    }

    public static class UpdateReviewRequest {
        private Integer rating;
        private String comment;

        public Integer getRating() {
            return rating;
        }

        public void setRating(Integer rating) {
            this.rating = rating;
        }

        public String getComment() {
            return comment;
        }

        public void setComment(String comment) {
            this.comment = comment;
        }
    }

    public static class ModerationRequest {
        private String reason;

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

    public static class DeleteResponse {
        private String message;
        private Long reviewId;

        public DeleteResponse(String message, Long reviewId) {
            this.message = message;
            this.reviewId = reviewId;
        }

        public String getMessage() {
            return message;
        }

        public void setMessage(String message) {
            this.message = message;
        }

        public Long getReviewId() {
            return reviewId;
        }

        public void setReviewId(Long reviewId) {
            this.reviewId = reviewId;
        }
    }
}
