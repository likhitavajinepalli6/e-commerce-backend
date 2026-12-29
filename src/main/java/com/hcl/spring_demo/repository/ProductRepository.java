
package com.hcl.spring_demo.repository;

import com.hcl.spring_demo.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface ProductRepository
        extends JpaRepository<Product, Integer> {

    // Search methods
    List<Product> findByName(String name);

    List<Product> findByPrice(Double price);

    List<Product> findByNameAndPrice(
            @Param("name") String name,
            @Param("price") Double price);

    List<Product> findByNameContainingIgnoreCase(
            @Param("name") String name);

    // Category filtering
    List<Product> findByCategoryIgnoreCase(String category);

    // Price filtering
    List<Product> findByPriceGreaterThan(Double price);

    List<Product> findByPriceLessThan(Double price);
}
