# Design notes - Tutorial 7

1. **Modularity:** I used the Dependency Inversion Principle in ProductServices.java, which depends on the ProductRepository interface and not on InMemoryProductRepository.
2. **Testability:** I can now test ProductServices with a fake repository and without starting Spring, which was not possible when the service had its own ArrayList.
3. **Swap test:** To use a database I would write one new class that implements ProductRepository, and ProductServices and ProductController would not change.
