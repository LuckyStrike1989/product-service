package org.zerock.product_service.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController 
public class ProductController {

    @GetMapping("hello")
    public String[] hello() {
        return new String[]{
            "Hello",
            "Product",
            "Service",
            "Updated",
            "Updated 2",
            "Updated 3"
        };
    }
    
}
