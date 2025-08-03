package com.ethernos.prductService.Controller;

import com.ethernos.prductService.Model.Product;
import com.ethernos.prductService.Model.Seller;
import com.ethernos.prductService.Repository.UserRepository;
import com.ethernos.prductService.Service.ProductService;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
@RequiredArgsConstructor
public class ProductController {


    private final ProductService productService;



    @GetMapping("/all")
    public String getProducts(){
        return "products here";

    }


    @GetMapping("/{id}")
    public String getProduct(@PathVariable long id){
        return "prooduct with id";
    }



    @GetMapping
    public ResponseEntity<List<Product>> getProductsByCategory(@RequestParam (required = false) String category){
        List<Product> products = productService.getProductByCatergory(category);
        return ResponseEntity.ok(products);
    }




    @GetMapping
    public ResponseEntity<List<Product>> getProductByFilter (@RequestParam (required = false) String category, String brand){
        List<Product> products =  productService.getFilterProducts(category,brand);
        return ResponseEntity.ok(products);
    }
    // TODO:




    @GetMapping
    public  ResponseEntity<List<Product>> getProductsByBrand (@RequestParam (required = false) String brand){
        List<Product> products = productService.getByBrand(brand);
        return ResponseEntity.ok(products);
    }

@GetMapping("/{seller_id}")

    public ResponseEntity<List<Product>> getAllProductsBySellerId(@PathVariable long seller_id){
     List<Product> products =  productService.getProductsBySellerId(seller_id);
     return ResponseEntity.ok(products);
}


    @GetMapping("/name/{productName}")
    public ResponseEntity<List<Product>> getProductsByName(@PathVariable String productName) {
        List<Product> products = productService.getProductsByName(productName);
        return ResponseEntity.ok(products);
    }



    /*
    *   getProductsByCategory  ✅✅
    *   getProductsByBrand     ✅✅
    *   sortPrdouctsByPrice from low to high and high to low
    *   getProductsByName    ✅✅
    *   getProductsBySeller ✅✅
    *
    *TODO  : Pagination
     *
    *
    *
    * */
}
