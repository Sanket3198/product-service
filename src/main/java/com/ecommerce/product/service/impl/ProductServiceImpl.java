/**
 * 
 */
package com.ecommerce.product.service.impl;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecommerce.product.model.Product;
import com.ecommerce.product.repository.ProductRepository;
import com.ecommerce.product.service.ProductService;

import jakarta.transaction.Transactional;

/**
 * 
 */
@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository repository;

    public Product createProduct(Product product) {
        return repository.save(product);
    }

    public Product getProduct(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    public Product updateProduct(Long id, Product product) {
        Product existing = getProduct(id);
        existing.setName(product.getName());
        existing.setPrice(product.getPrice());
        existing.setQuantity(product.getQuantity());
        return repository.save(existing);
    }

    public void deleteProduct(Long id) {
        repository.deleteById(id);
    }

	@Override
	public List<Product> searchByName(String name) {
		return repository.findByNameContainingIgnoreCase(name);
	}

	@Override
	public List<Product> getAvailableProducts(int minQuantity) {
		return repository.findByQuantityGreaterThan(minQuantity);
	}

	@Override
	public List<Product> getProductsByPriceRange(BigDecimal min, BigDecimal max) {
		return repository.findByPriceRange(min, max);
	}

	@Override
	@Transactional
	public void updateProductStock(Long productId, int quantity) {
		int updated = repository.updateStock(productId, quantity);
		if (updated == 0) {
			throw new RuntimeException("Product not found");
		}
	}
}

