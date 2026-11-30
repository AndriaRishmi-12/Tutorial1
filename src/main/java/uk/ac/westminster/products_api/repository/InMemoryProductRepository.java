package uk.ac.westminster.products_api.repository;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;
import uk.ac.westminster.products_api.DigitalProduct;
import uk.ac.westminster.products_api.Product;

import java.util.*;

// Activity 5 verified: endpoints & 404s work, singleton state persists across requests,
// and duplicate-bean ambiguity (@Primary / single implementation) was tested.

@Primary
@Repository
public class InMemoryProductRepository implements   ProductRepository {

    private final Map<Long, Product> store =new HashMap<>();
    private Long nextId = 1L;

    public InMemoryProductRepository(){
        save(new DigitalProduct(null,"ebook", 9800.00,89.36,"/url/book"));
        save (new DigitalProduct(null, "music", 12000.00, 5.32, "12cm*15cm*50cm"));
    }


    @Override
    public List<Product> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public Optional<Product> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public Product save(Product product) {
        if(product.getId() == null){
            product.setId(nextId++);
        }
        store.put(product.getId(), product);
        return product;
    }

    @Override
    public void delete(Long id) {
        store.remove(id);

    }
}
