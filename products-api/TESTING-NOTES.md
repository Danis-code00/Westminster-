# Testing notes - Tutorial 8

1. **What I tested and why:** DigitalProductTest checks the price and discount rules, ProductServicesTest checks the service, InMemoryProductRepositoryTest checks the storage and ProductControllerTest checks the 200, 201 and 404 responses; the tests found two real bugs, because setPrice accepted negative prices and applyDiscount was empty.
2. **Why the repository is mocked:** In ProductServicesTest the repository is a mock, so if a test fails the problem is in ProductServices and not in the storage.
3. **What coverage showed:** Line coverage is 100% for ProductServices and InMemoryProductRepository, but CustomerController, HelloController and InfoController still have no tests.
