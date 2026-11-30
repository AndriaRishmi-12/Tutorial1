package uk.ac.westminster.products_api;

import org.springframework.stereotype.Service;
import uk.ac.westminster.products_api.repository.ProductRepository;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public List<Product> findAll(){
        return repository.findAll();
    }

    public Product findById(Long id){
        return repository.findById(id).orElseThrow(()-> new ProductNotFoundException(id));
    }

    public Product addProduct (Product product){
        return repository.save(product);
    }

    public void deleteProduct(Long id){
        findById(id);
        repository.delete(id);
    }

    private Long nextId = 1L;


    public List<String> getAllSummaries(){
        List<String> summaries = new ArrayList<>();

        for (Product p: repository.findAll()){
            summaries.add(p.getSummary());
        }
        return summaries;
    }





}
