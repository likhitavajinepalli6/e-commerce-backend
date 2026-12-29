
package com.hcl.spring_demo.service;

import com.hcl.spring_demo.model.Product;
import com.hcl.spring_demo.model.Rating;
import com.hcl.spring_demo.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.ArrayList;
import java.util.List;

@Service
public class FakeStoreService {

    private final ProductRepository productRepository;
    private final RestClient restClient;

    public FakeStoreService(ProductRepository productRepository) {
        this.productRepository = productRepository;
        this.restClient = RestClient.create();
    }

    public List<Product> importProducts() {

        FakeStoreProduct[] fakeProducts = restClient.get()
                .uri("https://fakestoreapi.com/products")
                .retrieve()
                .body(FakeStoreProduct[].class);

        if (fakeProducts == null) {
            return List.of();
        }

        List<Product> savedProducts = new ArrayList<>();

        for (FakeStoreProduct fake : fakeProducts) {

            Product product = new Product();

            product.setName(fake.title);
            product.setPrice(fake.price);
            product.setQty(0);
            product.setDescription(fake.description);
            product.setCategory(fake.category);
            product.setImage(fake.image);

            if (fake.rating != null) {
                product.setRating(
                        new Rating(fake.rating.rate, fake.rating.count)
                );
            }

            savedProducts.add(productRepository.save(product));
        }

        return savedProducts;
    }

    private static class FakeStoreProduct {

        public String title;
        public Double price;
        public String description;
        public String category;
        public String image;
        public FakeStoreRating rating;
    }

    private static class FakeStoreRating {

        public Double rate;
        public Integer count;
    }
}
