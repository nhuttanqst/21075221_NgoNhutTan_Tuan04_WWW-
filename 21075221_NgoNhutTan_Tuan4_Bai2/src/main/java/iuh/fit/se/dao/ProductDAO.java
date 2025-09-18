package iuh.fit.se.dao;

import java.util.List;

import iuh.fit.se.models.Product;

public interface ProductDAO {
	public List<Product> getAllProducts();
	public Product getProductById(String id);
	public boolean addProduct(Product p);
}