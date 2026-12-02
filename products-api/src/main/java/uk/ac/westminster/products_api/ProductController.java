package uk.ac.westminster.products_api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductServices productServices;

//    @GetMapping("/{id}")
//    public Product getById(@PathVariable Long id){
//        return new Product(id, "Laptop", 999.99);
//    }
    @GetMapping("/products")
    public List<Product> getAllProducts(){
        return productServices.getAllProducts();
    }

    @GetMapping("/products/{id}")
    public Product getProductById(@PathVariable Long id){
        return productServices.getProductById(id).orElse(null);
    }

    @PostMapping("/products")
    public Product requestProduct(@RequestBody DigitalProduct product){
        return productServices.addProduct(product);
    }

    @DeleteMapping("/products/{id}")
    public boolean deleteProduct(@PathVariable Long id){
        return productServices.deleteProduct(id);
    }

    //404 experiment when Get /produt/99 was excuted it gave the example value

    @GetMapping("/products/search")
    public List<Product> search(@RequestParam String name){
        return productServices.findByName(name);
    }
//
//    @PostMapping("/DigitalProduct")
//    public Product requestProductController(@RequestBody Product DigitalProduct){return productServices.addProduct(DigitalProduct);}

    @PostMapping("/DigitalProduct")
    public DigitalProduct requestProductController(
            @RequestBody DigitalProduct digitalProduct) {

        return (DigitalProduct) productServices.addProduct(digitalProduct);
    }
    @PostMapping("/PhysicalProduct")
    public PhysicalProduct requestProductController(
            @RequestBody PhysicalProduct physicalProduct){
        return (PhysicalProduct) productServices.addProduct(physicalProduct);
    }
    @GetMapping("/products/summaries")
    public List<String> getSummaries(){
        return productServices.getallSummaries();
    }

}
