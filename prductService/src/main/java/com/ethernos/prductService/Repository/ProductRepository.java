package com.ethernos.prductService.Repository;

import com.ethernos.prductService.Model.Product;
import com.ethernos.prductService.Model.Seller;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByCategory(String category);
    List<Product> findByProductNameContainingIgnoreCase(String productName);

    List<Product> findByBrand(String brand);
    List<Product> findByCategoryAndBrand(String category, String brand);


    List<Product> findBySeller(Seller seller);
}
