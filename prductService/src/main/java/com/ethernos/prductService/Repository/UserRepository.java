package com.ethernos.prductService.Repository;

import java.util.List;
import java.util.Optional;

import com.ethernos.prductService.Model.Product;
import com.ethernos.prductService.Model.Seller;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<Seller, Long> {
    Optional<Seller> findByEmail(String email);
    Optional<Seller> findById(Long seller_id);


}