package bai3.dao;

import java.util.List;

import bai3.models.TinTuc;

public interface DanhSachTinTucQuanLyDAO {
	public List<TinTuc> getTinTucByDanhMuc(String maDM);
	public boolean addTinTuc(TinTuc tinTuc);
	public boolean deleteTinTuc(String maTT);
	public List<TinTuc> getAllTinTuc();
}