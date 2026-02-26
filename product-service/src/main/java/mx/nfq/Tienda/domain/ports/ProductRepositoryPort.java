package mx.nfq.Tienda.domain.ports;

import mx.nfq.Tienda.domain.model.Product;
import java.util.List;
import java.util.Optional;

public interface ProductRepositoryPort {

    List<Product> findAll();

    Optional<Product> findById(Integer id);

    Product save(Product product);

    void deleteById(Integer id);
}