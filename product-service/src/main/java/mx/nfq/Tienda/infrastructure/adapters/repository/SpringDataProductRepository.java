package mx.nfq.Tienda.infrastructure.adapters.repository;

import mx.nfq.Tienda.domain.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SpringDataProductRepository extends JpaRepository<Product, Integer> {
}