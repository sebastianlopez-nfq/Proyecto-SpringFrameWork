package mx.nfq.Tienda.infrastructure.controllers;

import mx.nfq.Tienda.application.usecases.GetProductsUseCase;
import mx.nfq.Tienda.application.usecases.CreateProductUseCase;
import mx.nfq.Tienda.application.usecases.GetProductByIdUseCase;
import mx.nfq.Tienda.application.usecases.DeleteProductUseCase;
import mx.nfq.Tienda.domain.model.Product;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/productos")
public class ProductController {

    private final GetProductsUseCase getProductsUseCase;
    private final CreateProductUseCase createProductUseCase;
    private final GetProductByIdUseCase getProductByIdUseCase;
    private final DeleteProductUseCase deleteProductUseCase;

    public ProductController(
            GetProductsUseCase getProductsUseCase,
            CreateProductUseCase createProductUseCase,
            GetProductByIdUseCase getProductByIdUseCase,
            DeleteProductUseCase deleteProductUseCase
    ) {
        this.getProductsUseCase = getProductsUseCase;
        this.createProductUseCase = createProductUseCase;
        this.getProductByIdUseCase = getProductByIdUseCase;
        this.deleteProductUseCase = deleteProductUseCase;
    }

    @GetMapping
    public ResponseEntity<List<Product>> getProducts() {
        return ResponseEntity.ok(getProductsUseCase.execute());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Integer id) {
        return ResponseEntity.ok(getProductByIdUseCase.execute(id));
    }

    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody Product product) {
        return ResponseEntity.ok(createProductUseCase.execute(product));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Integer id) {
        deleteProductUseCase.execute(id);
        return ResponseEntity.noContent().build();
    }
}