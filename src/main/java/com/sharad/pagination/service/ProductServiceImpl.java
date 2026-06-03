package com.sharad.pagination.service;

import com.sharad.pagination.dto.PaginationResponse;
import com.sharad.pagination.entity.Product;
import com.sharad.pagination.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class ProductServiceImpl implements ProductService{

    @Autowired
    private ProductRepository productRepository;

    @Override
    public Page<Product> getProduct(int page, int size) {

        Pageable pageable = PageRequest.of(page, size);
        return productRepository.findAll(pageable);
    }

    // for custom response
    @Override
    public PaginationResponse<Product> getAllProducts(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Product> productPage = productRepository.findAll(pageable);
        return new PaginationResponse<>(
                productPage.getContent(),
                productPage.getNumber(),
                productPage.getSize(),
                (int) productPage.getTotalElements(),
                productPage.getTotalPages(),
                productPage.isFirst(),
                productPage.isLast()
        );
    }

    @Override
    public PaginationResponse<Product> getAllProductByName(int page, int size, String sortBy, String sortingDirection) {

       Sort sort= sortingDirection.equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                :Sort.by(sortBy).descending();
       Pageable pageable = PageRequest.of(page, size, sort);
        Page<Product> productPage = productRepository.findAll(pageable);
        return new  PaginationResponse<>(
                productPage.getContent(),
                productPage.getNumber(),
                productPage.getTotalPages(),
                productPage.getNumberOfElements(),
                (int) productPage.getTotalElements(),
                productPage.isFirst(),
                productPage.isLast()
        );
    }

    @Override
    public PaginationResponse<Product> getProductByCategory(
                                        String category, int page, int size,
                                        String sortBy, String sortingDirection) {
    Sort sort=   sortingDirection.equalsIgnoreCase("asc")
                ?Sort.by(sortBy).ascending()
                :Sort.by(sortBy).descending();
        Pageable pageable=PageRequest.of(page,size,sort);
        Page<Product> proCategory = productRepository.findByCategory(category, pageable);
        return new PaginationResponse<>(
                proCategory.getContent(),
                proCategory.getTotalPages(),
                proCategory.getNumber(),
                proCategory.getNumberOfElements(),
                (int) proCategory.getTotalElements(),
                proCategory.isFirst(),
                proCategory.isLast()
        );

    }

    @Override
    public PaginationResponse<Product> searchProductByKeyword(String keyword,
                                                              int page, int size,
                                                              String sortBy,
                                                              String sortingDirection) {
        Sort sort=sortingDirection.equalsIgnoreCase("asc")
                ?Sort.by(sortBy).ascending()
                :Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Product> products = productRepository.searchProducts(keyword, pageable);

        return new PaginationResponse<>(
                products.getContent(),
                products.getTotalPages(),
                products.getNumber(),
                products.getNumberOfElements(),
                (int) products.getTotalElements(),
                products.isFirst(),
                products.isLast()
        );

    }
}
