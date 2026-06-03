package com.sharad.pagination.controller;

import com.sharad.pagination.dto.PaginationResponse;
import com.sharad.pagination.entity.Product;
import com.sharad.pagination.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/product")
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping("/allProduct")
    public Page<Product> getProduct(@RequestParam(defaultValue = "0") int page,
                                    @RequestParam(defaultValue = "10") int size){
       return productService.getProduct(page, size);

    }

    @GetMapping("/all")
    public PaginationResponse<Product> getAllProducts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return productService.getAllProducts(page, size);
    }

    @GetMapping("/productbyName")
    public PaginationResponse<Product> getProductByName(@RequestParam(defaultValue = "0") int page,
                                                        @RequestParam(defaultValue = "10") int size,
                                                        @RequestParam(defaultValue = "id") String sortBy,
                                                        @RequestParam(defaultValue = "asc") String direction) {
        return productService.getAllProductByName(page, size, sortBy, direction);
    }

    @GetMapping("/byCategory")
    public PaginationResponse<Product> getProductByCategory(@RequestParam(defaultValue = "electronics") String category,
                                                            @RequestParam(defaultValue = "0")  int page,
                                                            @RequestParam(defaultValue = "10") int size,
                                                            @RequestParam(defaultValue = "id") String sortBy,
                                                            @RequestParam(defaultValue = "asc") String direction) {
        return productService.getProductByCategory(category,page,size,sortBy,direction);
    }


    @GetMapping("/search")
    public PaginationResponse<Product> searchProduct(@RequestParam(defaultValue = "") String keyword,
                                                            @RequestParam(defaultValue = "0")  int page,
                                                            @RequestParam(defaultValue = "10") int size,
                                                            @RequestParam(defaultValue = "id") String sortBy,
                                                            @RequestParam(defaultValue = "asc") String direction) {
        return productService.searchProductByKeyword(keyword,page,size,sortBy,direction);
    }

}
