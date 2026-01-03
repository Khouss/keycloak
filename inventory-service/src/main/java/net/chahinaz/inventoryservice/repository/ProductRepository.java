package net.chahinaz.inventoryservice.repository;

import net.chahinaz.inventoryservice.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, String> {
}
