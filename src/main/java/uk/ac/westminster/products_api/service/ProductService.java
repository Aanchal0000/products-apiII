package uk.ac.westminster.products_api.service;

import uk.ac.westminster.products_api.Product;
import uk.ac.westminster.products_api.repository.ProductRepository;
import uk.ac.westminster.products_api.exception.ProductNotFoundException;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public List<Product> findAll() {
        return repository.findAll();
    }

    public Product findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    public Product addProduct(Product product) {
        return repository.save(product);
    }

    public void deleteProduct(Long id) {
        findById(id);
        repository.delete(id);
    }
}