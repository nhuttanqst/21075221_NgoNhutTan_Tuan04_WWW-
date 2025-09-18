package bai3.utils;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class EntityManagerFactoryUtils {
	private EntityManagerFactory entityManagerFactory;
	private EntityManager en;

	public EntityManagerFactoryUtils() {
		entityManagerFactory = Persistence.createEntityManagerFactory("QUANLYDANHMUC");
		en = entityManagerFactory.createEntityManager();
	}

	public EntityManager getEntityManager() {
		return en;
	}

	public void close() {
		en.close();
		entityManagerFactory.close();
	}
}