# Architecture notes - Tutorial 9

## Layer audit

- A - Pass. No controller uses a repository.
- B - Pass. ProductServices has no HTTP classes.
- C - Pass. Each ProductController method only calls one service method.
- D - Pass. ProductServices throws ProductNotFoundException; only GlobalExceptionHandler turns it into a 404.
- E - Pass. ProductServices depends on the ProductRepository interface.
- F - Pass. Constructor injection everywhere; no @Autowired in src/main/java.
- G - Pass. The only field in the controller and the service is a final collaborator.

## Architecture rationale

### 1. The architecture

The application has three layers. ProductController handles the web requests only. ProductServices holds the rules for finding, adding and deleting products. InMemoryProductRepository stores the products, behind the ProductRepository interface. If a product is missing, GlobalExceptionHandler sends back a 404.

### 2. Why this design

Coupling is low because ProductServices only knows the ProductRepository interface. It does not know how the products are stored, so the storage can change without changing the service. Cohesion is high because each class has one job. For example, status codes are never decided inside ProductServices.

### 3. Evidence

doc/uml/post-sequence.png shows one request going through each layer in order. ProductServicesTest replaces the repository with a Mockito mock, which is only possible because the service depends on an interface. doc/images/swagger-summaries.png shows that every endpoint is documented.

### 4. Trade-off

Products are stored in memory in a HashMap. This is simple and keeps the focus on object-oriented design, but every new product is lost when the application restarts. Moving to a database would need a new class that implements ProductRepository, but ProductServices would stay the same.

## Still to do

1. Add web tests for DELETE and /products/PhysicalProduct 
2. Move the sample customer out of CustomerController into a service 
3. Write my AI-use notes
