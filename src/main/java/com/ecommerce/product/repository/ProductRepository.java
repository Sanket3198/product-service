/**
 * 
 */
package com.ecommerce.product.repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.ecommerce.product.model.Product;

import jakarta.transaction.Transactional;

/**
 * 
 */
public interface ProductRepository extends JpaRepository<Product, Long> {
	Optional<Product> findByName(String name);

    boolean existsByName(String name);

    List<Product> findByQuantityGreaterThan(int quantity);

    List<Product> findByNameContainingIgnoreCase(String keyword);

    @Query("SELECT p FROM Product p WHERE p.price BETWEEN :min AND :max")
    List<Product> findByPriceRange(
            @Param("min") BigDecimal min,
            @Param("max") BigDecimal max);

    @Modifying
    @Transactional
    @Query("UPDATE Product p SET p.quantity = :qty WHERE p.id = :id")
    int updateStock(@Param("id") Long id, @Param("qty") int qty);
}
