package mx.nfq.Tienda.application.usecases;

import mx.nfq.Tienda.domain.model.Product;
import mx.nfq.Tienda.domain.ports.ProductRepositoryPort;

public class CreateProductUseCase {

    private final ProductRepositoryPort repositoryPort;

    public CreateProductUseCase(ProductRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    public Product execute(Product product) {
        return repositoryPort.save(product);
    }
}