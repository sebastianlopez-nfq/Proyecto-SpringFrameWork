package mx.nfq.Tienda.application.usecases;

import mx.nfq.Tienda.domain.model.Product;
import mx.nfq.Tienda.domain.ports.ProductRepositoryPort;
import mx.nfq.Tienda.domain.exceptions.ProductNotFoundException;

public class GetProductByIdUseCase {

    private final ProductRepositoryPort repositoryPort;

    public GetProductByIdUseCase(ProductRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    public Product execute(Integer id) {
        return repositoryPort.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }
}