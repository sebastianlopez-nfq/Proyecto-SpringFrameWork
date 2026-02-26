package mx.nfq.Tienda.infrastructure.controllers;

import mx.nfq.Tienda.application.usecases.GetProductsUseCase;
import mx.nfq.Tienda.domain.model.Product;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductControllerTest {

    @Mock
    private GetProductsUseCase getProductsUseCase;

    @InjectMocks
    private ProductController productController;

    @Test
    void shouldReturnProducts() {

        List<Product> products = List.of(
                new Product(1, "Laptop", 1000.0, 10)
        );

        when(getProductsUseCase.execute()).thenReturn(products);

        ResponseEntity<List<Product>> response = productController.getProducts();

        assertEquals(200, response.getStatusCodeValue());
        assertEquals("Laptop", response.getBody().get(0).getName());

        verify(getProductsUseCase, times(1)).execute();
    }
}