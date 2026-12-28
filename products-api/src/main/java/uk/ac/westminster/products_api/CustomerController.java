package uk.ac.westminster.products_api;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/customers")
public class CustomerController {
    @Operation(summary = "Get a sample customer by ID")
    @GetMapping("/{id}")
    public Customer getById(@PathVariable Long id){
        Address address = new Address(
                "155 New Cavendish Street", "London", "W1W GUW"
        );

        return new Customer(
                id, "Ada Lovelace", "afa@example.com", address
        );
    }

}
