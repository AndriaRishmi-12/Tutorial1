package uk.ac.westminster.products_api.repository;

import java.util.List;
import java.util.Optional;
import uk.ac.westminster.products_api.Product;

public interface ProductRepository {
    List<Product> findAll();

    Optional<Product> findById(Long id);

    Product save(Product product);

    void delete(Long id);
}
