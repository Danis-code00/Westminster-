package uk.ac.westminster.products_api;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductServices productServices;

    // One constructor, so Spring uses it automatically.
    public ProductController(ProductServices productServices) {
        this.productServices = productServices;
    }

    //    @GetMapping("/{id}")
//    public Product getById(@PathVariable Long id){
//        return new Product(id, "Laptop", 999.99);
//    }
    @GetMapping
    public List<Product> getAllProducts(){
        return productServices.getAllProducts();
    }

    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id){
        return productServices.getProductById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Product requestProduct(@RequestBody DigitalProduct product){
        return productServices.addProduct(product);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteProduct(@PathVariable Long id){
        productServices.deleteProduct(id);
    }

    //404 experiment when Get /produt/99 was excuted it gave the example value

    @GetMapping("/search")
    public List<Product> search(@RequestParam String name){
        return productServices.findByName(name);
    }
//
//    @PostMapping("/DigitalProduct")
//    public Product requestProductController(@RequestBody Product DigitalProduct){return productServices.addProduct(DigitalProduct);}

    @PostMapping("/DigitalProduct")
    @ResponseStatus(HttpStatus.CREATED)
    public DigitalProduct requestProductController(
            @RequestBody DigitalProduct digitalProduct) {

        return (DigitalProduct) productServices.addProduct(digitalProduct);
    }
    @PostMapping("/PhysicalProduct")
    @ResponseStatus(HttpStatus.CREATED)
    public PhysicalProduct requestProductController(
            @RequestBody PhysicalProduct physicalProduct){
        return (PhysicalProduct) productServices.addProduct(physicalProduct);
    }
    @GetMapping("/summaries")
    public List<String> getSummaries(){
        return productServices.getallSummaries();
    }

}