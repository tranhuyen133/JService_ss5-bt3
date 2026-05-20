package re.ss5_bt3.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import re.ss5_bt3.entity.Product;


public interface ProductRepository extends JpaRepository<Product, Long> {
}