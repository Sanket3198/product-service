/**
 * 
 */
package com.ecommerce.product.service;

import java.math.BigDecimal;
import java.util.List;

import com.ecommerce.product.model.Product;

/**
 * 
 */
public interface ProductService {
    Product createProduct(Product product);
    
    Product getProduct(Long id);
    
    List<Product> getAllProducts();
    
    Product updateProduct(Long id, Product product);
    
    void deleteProduct(Long id);
    
    List<Product> searchByName(String name);
    
    List<Product> getAvailableProducts(int minQuantity);
    
    List<Product> getProductsByPriceRange(BigDecimal min, BigDecimal max);
    
    void updateProductStock(Long productId, int quantity);
}