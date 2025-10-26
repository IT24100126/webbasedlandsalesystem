package com.LandSale.Land_Sale.repository;

import com.LandSale.Land_Sale.entity.User;
import com.LandSale.Land_Sale.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    Optional<User> findByUsername(String username);

    boolean existsByEmail(String email);

    boolean existsByUsername(String username);

    boolean existsByPhoneNumber(String phoneNumber);

    List<User> findByRole(Role role);

    List<User> findByIsActive(Boolean isActive);

    Optional<User> findByEmailAndIsActive(String email, Boolean isActive);
}