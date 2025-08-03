package com.ethernos.prductService.Controller;

import com.ethernos.prductService.Model.Product;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/product")
public class ProductAuthController {

    @GetMapping("/create")
    public String createProduct(){
        return "product created";
    }



    @DeleteMapping("/delete")
    public String deleteProduct(){
        return "Product deleted";
    }


}
