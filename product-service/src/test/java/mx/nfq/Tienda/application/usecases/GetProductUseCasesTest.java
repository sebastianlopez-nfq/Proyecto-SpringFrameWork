package mx.nfq.Tienda.application.usecases;

import mx.nfq.Tienda.domain.model.Product;
import mx.nfq.Tienda.domain.ports.ProductRepositoryPort;
import org.junit.jupiter.api.Test;

import org.mockito.Mockito;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class GetProductsUseCaseTest {

    @Test
    void shouldReturnProductsWhenRepositoryHasData() {

        ProductRepositoryPort repositoryPort = mock(ProductRepositoryPort.class);

        List<Product> mockProducts = List.of(
                new Product(1, "Laptop", 1000.0, 10),
                new Product(2, "Phone", 500.0, 5)
        );

        when(repositoryPort.findAll()).thenReturn(mockProducts);

        GetProductsUseCase useCase = new GetProductsUseCase(repositoryPort);

        List<Product> result = useCase.execute();

        assertEquals(2, result.size());
        verify(repositoryPort, times(1)).findAll();
    }

    @Test
    void shouldReturnEmptyListWhenRepositoryIsEmpty() {

        ProductRepositoryPort repositoryPort = mock(ProductRepositoryPort.class);

        when(repositoryPort.findAll()).thenReturn(List.of());

        GetProductsUseCase useCase = new GetProductsUseCase(repositoryPort);

        List<Product> result = useCase.execute();

        assertTrue(result.isEmpty());
        verify(repositoryPort, times(1)).findAll();
    }
}