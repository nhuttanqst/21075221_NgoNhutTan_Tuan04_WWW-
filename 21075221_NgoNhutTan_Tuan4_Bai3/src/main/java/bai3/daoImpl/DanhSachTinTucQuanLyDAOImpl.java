package bai3.daoImpl;

import java.util.List;

import bai3.dao.DanhSachTinTucQuanLyDAO;
import bai3.models.TinTuc;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.transaction.TransactionalException;

public class DanhSachTinTucQuanLyDAOImpl implements DanhSachTinTucQuanLyDAO{
	private EntityManager en;
	
	public DanhSachTinTucQuanLyDAOImpl(EntityManager en) {
		this.en = en;
	}

	@Override
	public List<TinTuc> getTinTucByDanhMuc(String maDM) {
		String jpql = "SELECT t FROM TinTuc t WHERE t.danhMuc.maDM = :maDM";
		return en.createQuery(jpql, TinTuc.class)
				.setParameter("maDM", maDM)
				.getResultList();
	}

	@Override
	public boolean addTinTuc(TinTuc tinTuc) {
		EntityTransaction trans = null;
		try {
			trans = en.getTransaction();
			trans.begin();
			en.persist(tinTuc);
			trans.commit();
			return true;
		} catch (TransactionalException e) {
			if(trans!=null || trans.isActive()) {
				trans.rollback();
			}
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public boolean deleteTinTuc(String maTT) {
		EntityTransaction trans = null;
	    try {
	        trans = en.getTransaction();
	        trans.begin();
	        TinTuc tinTuc = en.find(TinTuc.class, maTT);
	        if (tinTuc != null) {
	            en.remove(tinTuc); 
	        }

	        trans.commit();
	        return true;
	    } catch (TransactionalException e) {
	        if (trans != null && trans.isActive()) {
	            trans.rollback();
	        }
	        e.printStackTrace();
	    }
	    return false;
	}

	@Override
	public List<TinTuc> getAllTinTuc() {
		return en.createQuery("FROM TinTuc", TinTuc.class).getResultList();
	}
}