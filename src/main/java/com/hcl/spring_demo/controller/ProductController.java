
package com.hcl.spring_demo.controller;

import com.hcl.spring_demo.service.FakeStoreService;
import com.hcl.spring_demo.model.Product;
import com.hcl.spring_demo.repository.ProductRepository;
import com.hcl.spring_demo.exception.ProductNotFoundException;

import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import com.hcl.spring_demo.exception.InvalidPaginationException;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductRepository productRepository;
    private final FakeStoreService fakeStoreService;

    public ProductController(ProductRepository productRepository,
                             FakeStoreService fakeStoreService) {
        this.productRepository = productRepository;
        this.fakeStoreService = fakeStoreService;
    }

    // IMPORT PRODUCTS FROM FAKESTORE API
    @PostMapping("/import/fakestore")
    public ResponseEntity<List<Product>> importFakeStoreProducts() {

        List<Product> products = fakeStoreService.importProducts();

        return ResponseEntity.status(HttpStatus.CREATED).body(products);
    }

    // CREATE PRODUCT
    @PostMapping
    public ResponseEntity<Product> save(
            @Valid @RequestBody Product product) {

        Product savedProduct = productRepository.save(product);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(savedProduct);
    }

    // GET ALL PRODUCTS
    @GetMapping
    public List<Product> findAll() {
        return productRepository.findAll();
    }

    // GET PRODUCT BY ID
    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Integer id) {

        return productRepository.findById(id)
                .orElseThrow(() ->
                        new ProductNotFoundException(
                                "Product not found with id " + id));
    }

    // UPDATE PRODUCT
@PutMapping("/{id}")
public Product updateProduct(
        @PathVariable Integer id,
        @Valid @RequestBody Product product) {

    Product existingProduct = productRepository.findById(id)
            .orElseThrow(() ->
                    new ProductNotFoundException(
                            "Product not found with id " + id));

    existingProduct.setName(product.getName());
    existingProduct.setQty(product.getQty());
    existingProduct.setPrice(product.getPrice());
    existingProduct.setDescription(product.getDescription());
    existingProduct.setCategory(product.getCategory());
    existingProduct.setImage(product.getImage());
    existingProduct.setRating(product.getRating());

    return productRepository.save(existingProduct);
}

    // SEARCH BY EXACT NAME
    @GetMapping("/search")
    public List<Product> searchProductByName(
            @RequestParam String name) {

        return productRepository.findByName(name);
    }

    // SEARCH BY PARTIAL NAME
    @GetMapping("/search/contains")
    public List<Product> findAllByNameContainingIgnoreCase(
            @RequestParam String name) {

        return productRepository.findByNameContainingIgnoreCase(name);
    }

    // FILTER PRODUCTS BY CATEGORY
    @GetMapping("/category")
    public List<Product> getProductsByCategory(
            @RequestParam String category) {

        return productRepository.findByCategoryIgnoreCase(category);
    }

    // FILTER PRODUCTS WITH PRICE GREATER THAN
    @GetMapping("/price/greater")
    public List<Product> getProductsByPriceGreaterThan(
            @RequestParam Double price) {

        return productRepository.findByPriceGreaterThan(price);
    }

    // FILTER PRODUCTS WITH PRICE LESS THAN
    @GetMapping("/price/less")
    public List<Product> getProductsByPriceLessThan(
            @RequestParam Double price) {

        return productRepository.findByPriceLessThan(price);
    }

    // PAGINATION
    @GetMapping("/pagination")
    public Page<Product> getProducts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "3") int size) {

        if (page < 0 || size < 1 || size > 100) {
    throw new InvalidPaginationException(
            "Page must be 0 or greater and size must be between 1 and 100"
    );
}

        Pageable pageable = PageRequest.of(page, size);

        return productRepository.findAll(pageable);
    }

    // DELETE PRODUCT
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(
            @PathVariable Integer id) {

        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                        new ProductNotFoundException(
                                "Product not found with id " + id));

        productRepository.delete(product);

        return ResponseEntity.ok("Product deleted successfully");
    }
}
