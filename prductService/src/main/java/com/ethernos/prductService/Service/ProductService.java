package com.ethernos.prductService.Service;

import com.ethernos.prductService.Controller.ProductController;
import com.ethernos.prductService.Model.Product;
import com.ethernos.prductService.Model.Seller;
import com.ethernos.prductService.Repository.ProductRepository;
import com.ethernos.prductService.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final UserRepository userRepository;

// 1 get all products by category
    public List<Product> getProductByCatergory(String category){
        if (category != null  &&  ! category.isEmpty()){
            return productRepository.findByCategory(category);
        }
        return productRepository.findAll();
    }

    // 2 get all products by category and brand
     public List <Product> getFilterProducts(String category , String brand){
        if(category != null &&  brand != null){
            return productRepository.findByCategoryAndBrand(category, brand);

        }
        else if(category != null){
            return productRepository.findByCategory(category);
        } else if (brand != null) {
          return   productRepository.findByBrand(brand);

        }
         return productRepository.findAll();
    }



    // 3 get BYBrand


    public List<Product> getByBrand(String brand){
        if (brand != null ){
            return productRepository.findByBrand(brand);
        }
        return productRepository.findAll();
    }


    public List<Product> getProductsBySellerId(Long sellerId) {
        Seller seller = userRepository.findById(sellerId)
                .orElseThrow(() -> new RuntimeException("Seller not found"));
        return productRepository.findBySeller(seller);
    }

    public List<Product> getProductsByName(String name) {
        return productRepository.findByProductNameContainingIgnoreCase(name);
    }
}
