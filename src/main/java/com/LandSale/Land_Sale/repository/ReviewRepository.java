package com.LandSale.Land_Sale.repository;

import com.LandSale.Land_Sale.entity.LandListing;
import com.LandSale.Land_Sale.entity.Review;
import com.LandSale.Land_Sale.entity.User;
import com.LandSale.Land_Sale.entity.enums.ReviewStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository interface for Review entity.
 */
@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {

    List<Review> findByReviewer(User reviewer);

    List<Review> findByLandListing(LandListing landListing);

    List<Review> findByStatus(ReviewStatus status);

    List<Review> findByLandListingAndStatus(LandListing landListing, ReviewStatus status);
}
