package bai3.daoImpl;

import java.util.List;

import bai3.dao.DanhMucDAO;
import bai3.models.DanhMuc;
import jakarta.persistence.EntityManager;

public class DanhMucDAOImpl implements DanhMucDAO {
	private EntityManager en;

	public DanhMucDAOImpl(EntityManager en) {
		this.en = en;
	}

	@Override
	public DanhMuc getDanhMucByMa(String maDanhMuc) {
		try {
			return en.find(DanhMuc.class, maDanhMuc);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public List<DanhMuc> getAllDanhMuc() {
		return en.createQuery("FROM DanhMuc", DanhMuc.class).getResultList();
	}
}