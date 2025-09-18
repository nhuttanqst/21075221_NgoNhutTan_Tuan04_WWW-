package iuh.fit.se.daoImpl;

import java.util.List;

import iuh.fit.se.dao.ProductDAO;
import iuh.fit.se.models.Product;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.transaction.TransactionalException;

public class ProductDAOImpl implements ProductDAO {
	private EntityManager en;

	public ProductDAOImpl(EntityManager en) {
		this.en = en;
	}

	@Override
	public List<Product> getAllProducts() {
		String jpql = "SELECT p FROM Product p";
	    return en.createQuery(jpql, Product.class).getResultList();
	}

	@Override
	public Product getProductById(String id) {
	    String jpql = "SELECT p FROM Product p WHERE p.id = :id";
	    return en.createQuery(jpql, Product.class)
	             .setParameter("id", id)
	             .getSingleResult();
	}

	@Override
	public boolean addProduct(Product p) {
		EntityTransaction trans = null;
		try {
			trans = en.getTransaction();
			trans.begin();
			en.persist(p);
			trans.commit();
			return true;
		} catch (TransactionalException e) {
			if(trans !=null || trans.isActive()) {
				trans.rollback();
			}
			e.printStackTrace();
		}
		return false;
	}
}