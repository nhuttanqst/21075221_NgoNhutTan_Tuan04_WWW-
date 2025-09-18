package bai3.dao;

import java.util.List;

import bai3.models.DanhMuc;

public interface DanhMucDAO {
	public List<DanhMuc> getAllDanhMuc();
	public DanhMuc getDanhMucByMa(String maDanhMuc);
}
