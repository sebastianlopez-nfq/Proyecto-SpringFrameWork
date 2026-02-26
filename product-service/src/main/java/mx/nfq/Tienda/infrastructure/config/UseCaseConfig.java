package mx.nfq.Tienda.infrastructure.config;

import mx.nfq.Tienda.application.usecases.*;
import mx.nfq.Tienda.domain.ports.ProductRepositoryPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCaseConfig {

    @Bean
    public CreateProductUseCase createProductUseCase(ProductRepositoryPort port) {
        return new CreateProductUseCase(port);
    }

    @Bean
    public GetProductByIdUseCase getProductByIdUseCase(ProductRepositoryPort port) {
        return new GetProductByIdUseCase(port);
    }

    @Bean
    public DeleteProductUseCase deleteProductUseCase(ProductRepositoryPort port) {
        return new DeleteProductUseCase(port);
    }
}