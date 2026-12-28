package uk.ac.westminster.products_api;

import org.springframework.stereotype.Service;
import uk.ac.westminster.products_api.exception.ProductNotFoundException;
import uk.ac.westminster.products_api.repository.ProductRepository;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductServices {

    private final ProductRepository repository;

    public ProductServices(ProductRepository repository) {
        this.repository = repository;
    }

    public List<Product> getAllProducts(){

        return repository.findAll();
    }

    public Product addProduct(Product product){
        product.setId(null); // always a new product, the repository gives the id
        return repository.save(product);
    }
    public Product getProductById(Long id){
        return repository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }
    public void deleteProduct(Long id){
        getProductById(id); // throws if it is not there
        repository.delete(id);
    }

    public List<Product> findByName(String name){
        return repository.findAll().stream()
                .filter(p -> p.getName().contains(name))
                .toList();
    }
    public List<String> getallSummaries(){
        List<String> summaries = new ArrayList<>();

        for (Product p : repository.findAll()){
            summaries.add(p.getSummary());

        }
        return summaries;
    }
}