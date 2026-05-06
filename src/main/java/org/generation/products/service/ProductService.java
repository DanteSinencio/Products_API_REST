package org.generation.products.service;

import org.generation.products.model.Product;
import org.generation.products.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // GET
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // POST
    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    // PUT
    public Product updateProduct(Long id, Product newProduct) {
        Optional<Product> productOptional = productRepository.findById(id);

        if(productOptional.isPresent()) {
            Product product = productOptional.get();

            product.setName(newProduct.getName());
            product.setDescription(newProduct.getDescription());
            product.setPrice(newProduct.getPrice());
            product.setStock(newProduct.getStock());

            return productRepository.save(product);
        }

        return null;
    }

    // DELETE
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
}