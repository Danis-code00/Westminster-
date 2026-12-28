package uk.ac.westminster.products_api;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import uk.ac.westminster.products_api.exception.ErrorResponse;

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

    @Operation(summary = "Get all products",
            description = "Returns every product, digital and physical.")

    @GetMapping
    public List<Product> getAllProducts(){
        return productServices.getAllProducts();
    }

    @Operation(summary = "Get a product by ID",
            description = "Returns one product. Responds 404 Not Found if no product has this id.")
    @ApiResponse(responseCode = "200", description = "Product found")
    @ApiResponse(responseCode = "404", description = "No product with this id",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))

    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id){
        return productServices.getProductById(id);
    }

    @Operation(summary = "Add a new digital product",
            description = "Responds 201 Created with the new id. Responds 400 Bad Request if the price is negative.")

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Product requestProduct(@RequestBody DigitalProduct product){
        return productServices.addProduct(product);
    }

    @Operation(summary = "Delete a product by ID",
            description = "Responds 204 No Content when deleted. Responds 404 Not Found if no product has this id.")

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteProduct(@PathVariable Long id){
        productServices.deleteProduct(id);
    }

    //404 experiment when Get /produt/99 was excuted it gave the example value

    @Operation(summary = "Search products by name",
            description = "Returns products whose name contains the text, or an empty list.")

    @GetMapping("/search")
    public List<Product> search(@RequestParam String name){
        return productServices.findByName(name);
    }
//
//    @PostMapping("/DigitalProduct")
//    public Product requestProductController(@RequestBody Product DigitalProduct){return productServices.addProduct(DigitalProduct);}

    @Operation(summary = "Add a digital product with download details",
            description = "Responds 201 Created with the new id. Responds 400 Bad Request if the price is negative.")

    @PostMapping("/DigitalProduct")
    @ResponseStatus(HttpStatus.CREATED)
    public DigitalProduct requestProductController(
            @RequestBody DigitalProduct digitalProduct) {

        return (DigitalProduct) productServices.addProduct(digitalProduct);
    }

    @Operation(summary = "Add a physical product with weight",
            description = "Responds 201 Created with the new id. Responds 400 Bad Request if the price is negative.")


    @PostMapping("/PhysicalProduct")
    @ResponseStatus(HttpStatus.CREATED)
    public PhysicalProduct requestProductController(
            @RequestBody PhysicalProduct physicalProduct){
        return (PhysicalProduct) productServices.addProduct(physicalProduct);
    }
    @Operation(summary = "Get a summary of every product")

    @GetMapping("/summaries")
    public List<String> getSummaries(){
        return productServices.getallSummaries();
    }

}