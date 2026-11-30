**(a) What I tested and why:**

I wrote unit tests in `DigitalProductTest` to check valid price updates, negative price rejection (`-0.01`), and the discount boundary rules (`0`, `0.10`, `0.20`, `-0.01`, `0.21`, and keeping the original price when a discount is rejected). I also tested `ProductService` (`findAll`, `findById`, `addProduct`, `deleteProduct`, missing-ID exceptions, and ensuring `delete` is never called when a product is missing) and `InMemoryProductRepository` (ID assignment, empty lookups, and deletion) to verify the core business rules and storage logic independently.

**(b) Why the repository is mocked in `ProductServiceTest`:**

`ProductRepository` is mocked using `@Mock` and `@InjectMocks` so that `ProductService` is tested in isolation without relying on real storage state or database behavior. If one of these tests fails, it points directly to a bug in `ProductService`'s own logic, exception handling, or repository method calls rather than an issue inside the repository implementation.

**(c) What coverage showed and what isn't tested yet:**

Running the test suite with coverage confirms that the core paths in `ProductService`, `DigitalProduct` (including the discount validation logic), and `InMemoryProductRepository` are exercised, while `ProductController` HTTP endpoints, exception handler responses, and `PhysicalProduct` methods still need dedicated tests.