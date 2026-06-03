package com.sharad.pagination.service;

import com.sharad.pagination.dto.PaginationResponse;
import com.sharad.pagination.entity.Product;
import org.springframework.data.domain.Page;

public interface ProductService {

   public Page<Product> getProduct(int page, int size);

   // for custom response
  PaginationResponse<Product> getAllProducts(int page, int size);

  // sorting implementation
  PaginationResponse<Product>getAllProductByName(int page, int size,
                                            String sortBy, String sortingDirection);
  // search bycategory
  PaginationResponse<Product>getProductByCategory(String category,int page,
                                                  int size, String sortBy ,
                                                  String sortingDirection);

  // dynamic searching -- by specific keyword
    PaginationResponse<Product> searchProductByKeyword(String keyword,
                                                       int page, int size,
                                                       String sortBy, String sortingDirection);

}
