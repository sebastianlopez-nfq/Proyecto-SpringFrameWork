package mx.nfq.Tienda.application.usecases;

import mx.nfq.Tienda.domain.ports.ProductRepositoryPort;

public class DeleteProductUseCase {

    private final ProductRepositoryPort repositoryPort;

    public DeleteProductUseCase(ProductRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    public void execute(Integer id) {
        repositoryPort.deleteById(id);
    }
}