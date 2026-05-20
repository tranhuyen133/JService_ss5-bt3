package re.ss5_bt3.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import re.ss5_bt3.entity.Product;
import re.ss5_bt3.repository.ProductRepository;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public List<Product> getAll() {
        return productRepository.findAll();
    }

    public Optional<Product> getById(Long id) {
        return productRepository.findById(id);
    }

    public Product save(Product product) {
        return productRepository.save(product);
    }
}