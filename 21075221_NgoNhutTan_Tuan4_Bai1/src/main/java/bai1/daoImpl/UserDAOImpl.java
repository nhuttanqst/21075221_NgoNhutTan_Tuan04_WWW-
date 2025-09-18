package bai1.daoImpl;

import bai1.dao.UserDAO;
import bai1.models.User;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.transaction.TransactionalException;

public class UserDAOImpl implements UserDAO {
	private EntityManager en;

	public UserDAOImpl(EntityManager en) {
		this.en = en;
	}

	@Override
	public User add(User user) {
		EntityTransaction trans = null;
		try {
			trans = en.getTransaction();
			trans.begin();
			en.persist(user);
			trans.commit();
			return user;
		} catch (TransactionalException e) {
			if(trans != null || trans.isActive()) {
				trans.rollback();
			}
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public boolean isEmailExists(String email) {
		String jpql = "SELECT COUNT(u) FROM User u WHERE u.email = :email";
	    Long count = en.createQuery(jpql, Long.class)
	                              .setParameter("email", email)
	                              .getSingleResult();
	    return count > 0;
	}

}
