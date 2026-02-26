package mx.nfq.Tienda.application.usecases;

import mx.nfq.Tienda.domain.model.Product;
import mx.nfq.Tienda.domain.ports.ProductRepositoryPort;
import org.springframework.stereotype.Service;
import mx.nfq.Tienda.domain.exceptions.ProductNotFoundException;

import java.util.List;

@Service
public class GetProductsUseCase {

    private final ProductRepositoryPort productRepositoryPort;

    public GetProductsUseCase(ProductRepositoryPort productRepositoryPort) {
        this.productRepositoryPort = productRepositoryPort;
    }

    public List<Product> execute() {


        return productRepositoryPort.findAll();
    }
}