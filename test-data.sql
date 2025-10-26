-- ========================================
-- Land Sale Management System - Test Data
-- Complete SQL Insert Statements
-- ========================================

-- Clear existing data (in reverse order of dependencies)
SET FOREIGN_KEY_CHECKS = 0;

TRUNCATE TABLE reviews;
TRUNCATE TABLE promotions;
TRUNCATE TABLE document_access;
TRUNCATE TABLE document_requests;
TRUNCATE TABLE documents;
TRUNCATE TABLE appointments;
TRUNCATE TABLE land_listings;
TRUNCATE TABLE users;

SET FOREIGN_KEY_CHECKS = 1;

-- ========================================
-- 1. USERS TABLE
-- ========================================
-- Password for all users: "password123" (BCrypt hashed)
-- BCrypt Hash: $2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy

INSERT INTO users (user_id, email, password, first_name, last_name, phone_number, address, profile_picture_url, bio, role, is_verified, is_active, email_verified, created_at, updated_at, last_login) VALUES
-- Admins
(1, 'admin@landmarkt.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'John', 'Admin', '+1234567890', '123 Admin St, City, State', 'https://i.pravatar.cc/150?img=1', 'System Administrator', 'ADMIN', true, true, true, NOW(), NOW(), NOW()),
(2, 'admin2@landmarkt.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Sarah', 'Manager', '+1234567891', '456 Admin Ave, City, State', 'https://i.pravatar.cc/150?img=5', 'Platform Manager', 'ADMIN', true, true, true, NOW(), NOW(), NOW()),

-- Sellers
(3, 'seller1@landmarkt.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Michael', 'Johnson', '+1234567892', '789 Seller Rd, City, State', 'https://i.pravatar.cc/150?img=12', 'Experienced real estate seller with 10+ years', 'SELLER', true, true, true, NOW(), NOW(), NOW()),
(4, 'seller2@landmarkt.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Emily', 'Williams', '+1234567893', '321 Property Lane, City, State', 'https://i.pravatar.cc/150?img=9', 'Specializing in commercial and residential properties', 'SELLER', true, true, true, NOW(), NOW(), NOW()),
(5, 'seller3@landmarkt.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'David', 'Brown', '+1234567894', '654 Estate Blvd, City, State', 'https://i.pravatar.cc/150?img=15', 'Premium land dealer', 'SELLER', true, true, true, NOW(), NOW(), NOW()),

-- Buyers
(6, 'buyer1@landmarkt.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Jennifer', 'Davis', '+1234567895', '987 Buyer St, City, State', 'https://i.pravatar.cc/150?img=23', 'Looking for investment properties', 'BUYER', true, true, true, NOW(), NOW(), NOW()),
(7, 'buyer2@landmarkt.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Robert', 'Miller', '+1234567896', '246 Purchase Ave, City, State', 'https://i.pravatar.cc/150?img=33', 'First-time property buyer', 'BUYER', true, true, true, NOW(), NOW(), NOW()),
(8, 'buyer3@landmarkt.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Lisa', 'Anderson', '+1234567897', '135 Client Rd, City, State', 'https://i.pravatar.cc/150?img=28', 'Seeking commercial land for business', 'BUYER', true, true, true, NOW(), NOW(), NOW()),
(9, 'buyer4@landmarkt.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'James', 'Taylor', '+1234567898', '579 Investor Way, City, State', 'https://i.pravatar.cc/150?img=52', 'Real estate investor', 'BUYER', true, true, true, NOW(), NOW(), NOW()),
(10, 'buyer5@landmarkt.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Maria', 'Garcia', '+1234567899', '802 Property Seeker Ln, City, State', 'https://i.pravatar.cc/150?img=41', 'Looking for residential plots', 'BUYER', true, true, true, NOW(), NOW(), NOW());

-- ========================================
-- 2. LAND LISTINGS TABLE
-- ========================================

INSERT INTO land_listings (id, seller_id, price, size, address, land_type, location_link, description, image_url, document_url, status, created_at) VALUES
-- Seller 1's listings (user_id = 3)
(1, 3, 250000.00, '5 acres', '123 Oak Street, Springfield, IL 62701', 'Residential', 'https://maps.google.com/?q=123+Oak+Street+Springfield+IL', 'Beautiful 5-acre residential plot with water and electricity connections. Perfect for building your dream home. Surrounded by nature with easy access to city amenities.', 'https://images.unsplash.com/photo-1500382017468-9049fed747ef?w=800', 'https://example.com/docs/land1.pdf', 'available', NOW() - INTERVAL 30 DAY),
(2, 3, 450000.00, '10 acres', '456 Maple Avenue, Chicago, IL 60601', 'Commercial', 'https://maps.google.com/?q=456+Maple+Avenue+Chicago+IL', 'Prime commercial land in the heart of Chicago. Ideal for retail, office complex, or mixed-use development. High foot traffic area.', 'https://images.unsplash.com/photo-1486406146926-c627a92ad1ab?w=800', 'https://example.com/docs/land2.pdf', 'available', NOW() - INTERVAL 25 DAY),
(3, 3, 180000.00, '3 acres', '789 Pine Road, Naperville, IL 60540', 'Agricultural', 'https://maps.google.com/?q=789+Pine+Road+Naperville+IL', 'Fertile agricultural land with irrigation facilities. Suitable for organic farming or livestock. Rich soil quality.', 'https://images.unsplash.com/photo-1574943320219-553eb213f72d?w=800', 'https://example.com/docs/land3.pdf', 'pending_approval', NOW() - INTERVAL 20 DAY),

-- Seller 2's listings (user_id = 4)
(4, 4, 350000.00, '7 acres', '321 Elm Street, Peoria, IL 61602', 'Residential', 'https://maps.google.com/?q=321+Elm+Street+Peoria+IL', 'Spacious residential land with scenic views. Quiet neighborhood, close to schools and hospitals. Perfect for family homes.', 'https://images.unsplash.com/photo-1513584684374-8bab748fbf90?w=800', 'https://example.com/docs/land4.pdf', 'available', NOW() - INTERVAL 18 DAY),
(5, 4, 600000.00, '15 acres', '654 Birch Lane, Rockford, IL 61101', 'Commercial', 'https://maps.google.com/?q=654+Birch+Lane+Rockford+IL', 'Large commercial plot near highway. Excellent visibility and accessibility. Approved for multi-story construction.', 'https://images.unsplash.com/photo-1545324418-cc1a3fa10c00?w=800', 'https://example.com/docs/land5.pdf', 'available', NOW() - INTERVAL 15 DAY),
(6, 4, 95000.00, '2 acres', '987 Cedar Court, Aurora, IL 60505', 'Agricultural', 'https://maps.google.com/?q=987+Cedar+Court+Aurora+IL', 'Small agricultural plot ideal for hobby farming or greenhouse operations. Well-maintained land.', 'https://images.unsplash.com/photo-1625246333195-78d9c38ad449?w=800', 'https://example.com/docs/land6.pdf', 'available', NOW() - INTERVAL 12 DAY),

-- Seller 3's listings (user_id = 5)
(7, 5, 520000.00, '12 acres', '246 Willow Drive, Joliet, IL 60432', 'Residential', 'https://maps.google.com/?q=246+Willow+Drive+Joliet+IL', 'Premium gated community land. Luxury residential development area with all modern amenities planned.', 'https://images.unsplash.com/photo-1448630360428-65456885c650?w=800', 'https://example.com/docs/land7.pdf', 'available', NOW() - INTERVAL 10 DAY),
(8, 5, 750000.00, '20 acres', '135 Redwood Plaza, Champaign, IL 61820', 'Commercial', 'https://maps.google.com/?q=135+Redwood+Plaza+Champaign+IL', 'Massive commercial land suitable for shopping mall or business park. Strategic location with excellent connectivity.', 'https://images.unsplash.com/photo-1486718448742-163732cd1544?w=800', 'https://example.com/docs/land8.pdf', 'available', NOW() - INTERVAL 8 DAY),
(9, 5, 280000.00, '8 acres', '579 Spruce Way, Bloomington, IL 61701', 'Agricultural', 'https://maps.google.com/?q=579+Spruce+Way+Bloomington+IL', 'Premium agricultural land with modern irrigation system. Ideal for large-scale farming operations.', 'https://images.unsplash.com/photo-1563514227147-6d2ff665a6a0?w=800', 'https://example.com/docs/land9.pdf', 'pending_approval', NOW() - INTERVAL 5 DAY),
(10, 5, 420000.00, '9 acres', '802 Ash Boulevard, Decatur, IL 62521', 'Residential', 'https://maps.google.com/?q=802+Ash+Boulevard+Decatur+IL', 'Exclusive residential land in prime location. Perfect for luxury villas or apartment complex.', 'https://images.unsplash.com/photo-1560518883-ce09059eeffa?w=800', 'https://example.com/docs/land10.pdf', 'available', NOW() - INTERVAL 3 DAY);

-- ========================================
-- 3. APPOINTMENTS TABLE
-- ========================================

INSERT INTO appointments (id, buyer_id, land_id, time_slot_id, status, appointment_date, buyer_notes, admin_notes, created_at) VALUES
-- Pending appointments
(1, 6, 1, 1, 'PENDING', NOW() + INTERVAL 3 DAY, 'Interested in viewing the property. Available on weekends.', NULL, NOW() - INTERVAL 2 DAY),
(2, 7, 2, 2, 'PENDING', NOW() + INTERVAL 5 DAY, 'Would like to discuss commercial development options.', NULL, NOW() - INTERVAL 1 DAY),
(3, 8, 4, 3, 'PENDING', NOW() + INTERVAL 7 DAY, 'First-time buyer, need detailed information about the area.', NULL, NOW()),

-- Approved appointments
(4, 6, 5, 4, 'APPROVED', NOW() + INTERVAL 10 DAY, 'Looking for commercial investment opportunities.', 'Appointment confirmed with seller. Contact: +1234567893', NOW() - INTERVAL 5 DAY),
(5, 9, 7, 5, 'APPROVED', NOW() + INTERVAL 12 DAY, 'Interested in luxury residential development.', 'Seller will provide complete project details.', NOW() - INTERVAL 4 DAY),
(6, 10, 1, 6, 'APPROVED', NOW() + INTERVAL 15 DAY, 'Need to check soil quality and water availability.', 'Approved. Seller available for site visit.', NOW() - INTERVAL 3 DAY),

-- Rejected appointments
(7, 7, 8, 7, 'REJECTED', NOW() - INTERVAL 2 DAY, 'Urgent viewing required.', 'Seller not available on requested date. Please reschedule.', NOW() - INTERVAL 10 DAY),
(8, 8, 3, 8, 'REJECTED', NOW() - INTERVAL 5 DAY, 'Want to see the agricultural setup.', 'Land under review for approval. Appointments paused.', NOW() - INTERVAL 8 DAY),

-- Completed appointments
(9, 6, 6, 9, 'COMPLETED', NOW() - INTERVAL 10 DAY, 'Small farm for weekend getaway.', 'Appointment completed successfully.', NOW() - INTERVAL 15 DAY),
(10, 9, 10, 10, 'COMPLETED', NOW() - INTERVAL 12 DAY, 'Luxury home construction project.', 'Buyer satisfied with property visit.', NOW() - INTERVAL 18 DAY);

-- ========================================
-- 4. DOCUMENTS TABLE
-- ========================================

INSERT INTO documents (id, property_id, file_name, file_type, file_path, status, uploaded_by, rejection_reason, created_at, updated_at) VALUES
-- Verified documents
(1, 1, 'Title_Deed_123_Oak_Street.pdf', 'application/pdf', '/uploads/1735123456789_Title_Deed_123_Oak_Street.pdf', 'VERIFIED', 3, NULL, NOW() - INTERVAL 25 DAY, NOW() - INTERVAL 20 DAY),
(2, 1, 'Property_Survey_123_Oak.pdf', 'application/pdf', '/uploads/1735123456790_Property_Survey_123_Oak.pdf', 'VERIFIED', 3, NULL, NOW() - INTERVAL 25 DAY, NOW() - INTERVAL 20 DAY),
(3, 2, 'Commercial_License_456_Maple.pdf', 'application/pdf', '/uploads/1735123456791_Commercial_License_456_Maple.pdf', 'VERIFIED', 3, NULL, NOW() - INTERVAL 24 DAY, NOW() - INTERVAL 19 DAY),
(4, 4, 'Title_Document_321_Elm.pdf', 'application/pdf', '/uploads/1735123456792_Title_Document_321_Elm.pdf', 'VERIFIED', 4, NULL, NOW() - INTERVAL 17 DAY, NOW() - INTERVAL 12 DAY),
(5, 5, 'Zoning_Certificate_654_Birch.pdf', 'application/pdf', '/uploads/1735123456793_Zoning_Certificate_654_Birch.pdf', 'VERIFIED', 4, NULL, NOW() - INTERVAL 14 DAY, NOW() - INTERVAL 10 DAY),
(6, 7, 'Property_Tax_Records_246_Willow.pdf', 'application/pdf', '/uploads/1735123456794_Property_Tax_Records_246_Willow.pdf', 'VERIFIED', 5, NULL, NOW() - INTERVAL 9 DAY, NOW() - INTERVAL 7 DAY),

-- Pending documents
(7, 3, 'Agricultural_Permit_789_Pine.pdf', 'application/pdf', '/uploads/1735123456795_Agricultural_Permit_789_Pine.pdf', 'PENDING', 3, NULL, NOW() - INTERVAL 19 DAY, NOW() - INTERVAL 19 DAY),
(8, 6, 'Land_Survey_987_Cedar.pdf', 'application/pdf', '/uploads/1735123456796_Land_Survey_987_Cedar.pdf', 'PENDING', 4, NULL, NOW() - INTERVAL 11 DAY, NOW() - INTERVAL 11 DAY),
(9, 9, 'Soil_Test_Report_579_Spruce.pdf', 'application/pdf', '/uploads/1735123456797_Soil_Test_Report_579_Spruce.pdf', 'PENDING', 5, NULL, NOW() - INTERVAL 4 DAY, NOW() - INTERVAL 4 DAY),

-- Rejected document
(10, 8, 'Invalid_Document_135_Redwood.pdf', 'application/pdf', '/uploads/1735123456798_Invalid_Document_135_Redwood.pdf', 'REJECTED', 5, 'Document quality is poor and unreadable. Please upload a clear scan.', NOW() - INTERVAL 7 DAY, NOW() - INTERVAL 6 DAY);

-- ========================================
-- 5. DOCUMENT REQUESTS TABLE
-- ========================================

INSERT INTO document_requests (id, document_id, buyer_id, status, forwarded_to_seller_id, seller_decision_reason, created_at, updated_at) VALUES
-- Pending requests
(1, 1, 6, 'PENDING', NULL, NULL, NOW() - INTERVAL 2 DAY, NOW() - INTERVAL 2 DAY),
(2, 3, 7, 'PENDING', NULL, NULL, NOW() - INTERVAL 1 DAY, NOW() - INTERVAL 1 DAY),

-- Forwarded to seller
(3, 4, 8, 'FORWARDED', 4, NULL, NOW() - INTERVAL 5 DAY, NOW() - INTERVAL 3 DAY),
(4, 5, 9, 'FORWARDED', 4, NULL, NOW() - INTERVAL 4 DAY, NOW() - INTERVAL 2 DAY),

-- Seller approved
(5, 1, 9, 'SELLER_APPROVED', 3, 'Approved for serious buyer. Document access granted.', NOW() - INTERVAL 10 DAY, NOW() - INTERVAL 6 DAY),
(6, 6, 10, 'SELLER_APPROVED', 5, 'Buyer verified. Access approved.', NOW() - INTERVAL 8 DAY, NOW() - INTERVAL 5 DAY),

-- Seller rejected
(7, 2, 7, 'SELLER_REJECTED', 3, 'Buyer needs to schedule property visit first.', NOW() - INTERVAL 12 DAY, NOW() - INTERVAL 9 DAY),

-- Admin approved (full access granted)
(8, 1, 10, 'ADMIN_APPROVED', 3, NULL, NOW() - INTERVAL 15 DAY, NOW() - INTERVAL 7 DAY),
(9, 4, 6, 'ADMIN_APPROVED', 4, NULL, NOW() - INTERVAL 13 DAY, NOW() - INTERVAL 8 DAY),

-- Admin rejected
(10, 3, 8, 'ADMIN_REJECTED', 3, NULL, NOW() - INTERVAL 11 DAY, NOW() - INTERVAL 10 DAY);

-- ========================================
-- 6. DOCUMENT ACCESS TABLE
-- ========================================

INSERT INTO document_access (id, document_id, buyer_id, granted_by_id, granted_at) VALUES
(1, 1, 10, 1, NOW() - INTERVAL 7 DAY),
(2, 4, 6, 1, NOW() - INTERVAL 8 DAY),
(3, 6, 10, 2, NOW() - INTERVAL 5 DAY),
(4, 2, 9, 1, NOW() - INTERVAL 4 DAY),
(5, 3, 6, 2, NOW() - INTERVAL 3 DAY);

-- ========================================
-- 7. PROMOTIONS TABLE
-- ========================================

INSERT INTO promotions (id, land_listing_id, requested_by, promotion_type, status, description, discount_percentage, start_date, end_date, rejection_reason, approved_by, created_at, updated_at) VALUES
-- Active promotions
(1, 1, 3, 'FEATURED_LISTING', 'ACTIVE', 'Featured listing on homepage for prime visibility. Limited time offer!', NULL, NOW() - INTERVAL 5 DAY, NOW() + INTERVAL 25 DAY, NULL, 1, NOW() - INTERVAL 10 DAY, NOW() - INTERVAL 5 DAY),
(2, 2, 3, 'DISCOUNT', 'ACTIVE', 'Special discount on premium commercial land in Chicago. Act fast!', 15.00, NOW() - INTERVAL 3 DAY, NOW() + INTERVAL 27 DAY, NULL, 1, NOW() - INTERVAL 8 DAY, NOW() - INTERVAL 3 DAY),
(3, 5, 4, 'PREMIUM_PLACEMENT', 'ACTIVE', 'Premium placement in search results for maximum exposure.', NULL, NOW() - INTERVAL 2 DAY, NOW() + INTERVAL 28 DAY, NULL, 2, NOW() - INTERVAL 6 DAY, NOW() - INTERVAL 2 DAY),
(4, 7, 5, 'DISCOUNT', 'ACTIVE', 'Exclusive luxury property discount. Save big on premium land!', 10.00, NOW() - INTERVAL 1 DAY, NOW() + INTERVAL 29 DAY, NULL, 1, NOW() - INTERVAL 5 DAY, NOW() - INTERVAL 1 DAY),

-- Approved (not yet started)
(5, 4, 4, 'FEATURED_LISTING', 'APPROVED', 'Feature this beautiful residential property starting next week.', NULL, NOW() + INTERVAL 7 DAY, NOW() + INTERVAL 37 DAY, NULL, 1, NOW() - INTERVAL 4 DAY, NOW() - INTERVAL 2 DAY),
(6, 10, 5, 'BUNDLE_OFFER', 'APPROVED', 'Bundle offer with adjacent properties for better deals.', NULL, NOW() + INTERVAL 10 DAY, NOW() + INTERVAL 40 DAY, NULL, 2, NOW() - INTERVAL 3 DAY, NOW() - INTERVAL 1 DAY),

-- Pending promotions
(7, 6, 4, 'DISCOUNT', 'PENDING', 'Discount promotion for quick sale of agricultural land.', 20.00, NOW() + INTERVAL 5 DAY, NOW() + INTERVAL 35 DAY, NULL, NULL, NOW() - INTERVAL 2 DAY, NOW() - INTERVAL 2 DAY),
(8, 8, 5, 'PREMIUM_PLACEMENT', 'PENDING', 'Premium listing for commercial property. Seeking approval.', NULL, NOW() + INTERVAL 12 DAY, NOW() + INTERVAL 42 DAY, NULL, NULL, NOW() - INTERVAL 1 DAY, NOW() - INTERVAL 1 DAY),

-- Rejected promotions
(9, 3, 3, 'DISCOUNT', 'REJECTED', 'Requesting discount on agricultural land.', 25.00, NOW() + INTERVAL 3 DAY, NOW() + INTERVAL 33 DAY, 'Discount percentage too high for pending approval listings.', 1, NOW() - INTERVAL 7 DAY, NOW() - INTERVAL 5 DAY),
(10, 9, 5, 'FEATURED_LISTING', 'REJECTED', 'Feature request for property under review.', NULL, NOW() + INTERVAL 8 DAY, NOW() + INTERVAL 38 DAY, 'Property must be approved before promotion.', 2, NOW() - INTERVAL 6 DAY, NOW() - INTERVAL 4 DAY),

-- Expired promotion
(11, 6, 4, 'DISCOUNT', 'EXPIRED', 'Previous discount offer that has ended.', 15.00, NOW() - INTERVAL 30 DAY, NOW() - INTERVAL 5 DAY, NULL, 1, NOW() - INTERVAL 35 DAY, NOW() - INTERVAL 5 DAY);

-- ========================================
-- 8. REVIEWS TABLE
-- ========================================

INSERT INTO reviews (id, land_listing_id, reviewer_id, rating, comment, status, rejection_reason, moderated_by, created_at, updated_at) VALUES
-- Approved reviews
(1, 1, 6, 5, 'Excellent property! The location is perfect and the seller was very cooperative. Highly recommend for anyone looking for residential land.', 'APPROVED', NULL, 1, NOW() - INTERVAL 5 DAY, NOW() - INTERVAL 3 DAY),
(2, 2, 7, 4, 'Great commercial land with excellent visibility. The price is a bit high but worth it for the location. Good investment opportunity.', 'APPROVED', NULL, 1, NOW() - INTERVAL 4 DAY, NOW() - INTERVAL 2 DAY),
(3, 4, 8, 5, 'Beautiful residential plot in a quiet neighborhood. The seller provided all necessary documents promptly. Very satisfied with the purchase process.', 'APPROVED', NULL, 2, NOW() - INTERVAL 6 DAY, NOW() - INTERVAL 4 DAY),
(4, 5, 9, 5, 'Outstanding commercial property! Perfect for my business needs. The documentation process was smooth and professional.', 'APPROVED', NULL, 1, NOW() - INTERVAL 7 DAY, NOW() - INTERVAL 5 DAY),
(5, 6, 10, 3, 'Decent agricultural land but needs some improvement in irrigation facilities. Overall okay for the price point.', 'APPROVED', NULL, 2, NOW() - INTERVAL 3 DAY, NOW() - INTERVAL 2 DAY),
(6, 7, 6, 5, 'Premium quality land! The gated community setup is excellent. Worth every penny for luxury home construction.', 'APPROVED', NULL, 1, NOW() - INTERVAL 8 DAY, NOW() - INTERVAL 6 DAY),
(7, 1, 9, 4, 'Good residential property with all amenities nearby. Seller was helpful throughout the viewing process.', 'APPROVED', NULL, 2, NOW() - INTERVAL 2 DAY, NOW() - INTERVAL 1 DAY),

-- Pending reviews
(8, 10, 10, 4, 'Nice residential land in prime location. Waiting to finalize the deal. Seller is responsive and professional.', 'PENDING', NULL, NULL, NOW() - INTERVAL 1 DAY, NOW() - INTERVAL 1 DAY),
(9, 8, 7, 5, 'Massive commercial land with great potential. Perfect for shopping complex development. Very impressed!', 'PENDING', NULL, NULL, NOW(), NOW()),
(10, 2, 9, 3, 'Commercial land is good but accessibility could be better. Price is reasonable for the location.', 'PENDING', NULL, NULL, NOW() - INTERVAL 12 HOUR, NOW() - INTERVAL 12 HOUR),

-- Rejected reviews
(11, 5, 8, 2, 'This is the worst property ever! Complete waste of money! Avoid at all costs!!!', 'REJECTED', 'Review contains inappropriate language and unverified claims. Please provide constructive feedback.', 1, NOW() - INTERVAL 10 DAY, NOW() - INTERVAL 9 DAY),
(12, 3, 7, 1, 'SCAM! Do not buy from this seller!', 'REJECTED', 'Review flagged as potentially defamatory without supporting evidence.', 2, NOW() - INTERVAL 9 DAY, NOW() - INTERVAL 8 DAY),

-- Flagged review
(13, 4, 6, 3, 'Property is okay but the seller behavior was unprofessional and rude during negotiations.', 'FLAGGED', 'Review flagged for manual investigation. Seller disputed the claims.', 1, NOW() - INTERVAL 11 DAY, NOW() - INTERVAL 7 DAY);

-- ========================================
-- VERIFICATION QUERIES
-- ========================================

-- Run these to verify data insertion:

SELECT '=== USERS COUNT ===' as '';
SELECT role, COUNT(*) as count FROM users GROUP BY role;

SELECT '=== LAND LISTINGS BY STATUS ===' as '';
SELECT status, COUNT(*) as count FROM land_listings GROUP BY status;

SELECT '=== APPOINTMENTS BY STATUS ===' as '';
SELECT status, COUNT(*) as count FROM appointments GROUP BY status;

SELECT '=== DOCUMENTS BY STATUS ===' as '';
SELECT status, COUNT(*) as count FROM documents GROUP BY status;

SELECT '=== DOCUMENT REQUESTS BY STATUS ===' as '';
SELECT status, COUNT(*) as count FROM document_requests GROUP BY status;

SELECT '=== PROMOTIONS BY STATUS ===' as '';
SELECT status, COUNT(*) as count FROM promotions GROUP BY status;

SELECT '=== REVIEWS BY STATUS ===' as '';
SELECT status, COUNT(*) as count FROM reviews GROUP BY status;

SELECT '=== TOTAL RECORDS ===' as '';
SELECT
    (SELECT COUNT(*) FROM users) as users,
    (SELECT COUNT(*) FROM land_listings) as land_listings,
    (SELECT COUNT(*) FROM appointments) as appointments,
    (SELECT COUNT(*) FROM documents) as documents,
    (SELECT COUNT(*) FROM document_requests) as document_requests,
    (SELECT COUNT(*) FROM document_access) as document_access,
    (SELECT COUNT(*) FROM promotions) as promotions,
    (SELECT COUNT(*) FROM reviews) as reviews;

-- ========================================
-- END OF TEST DATA
-- ========================================
