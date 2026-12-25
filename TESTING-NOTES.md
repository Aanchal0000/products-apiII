DigitalProductTest checks the price rule and the 0 to 20% discount limits, ProductServiceTest covers finding, adding and deleting products, and InMemoryProductRepositoryTest and ProductControllerTest check storage and the 200 and 404 responses.
The repository is mocked in ProductServiceTest, so a failure there points to the service logic and not to how products are stored.
The coverage report showed 100% line coverage for ProductService, and CustomerController and HelloController are still not tested.
