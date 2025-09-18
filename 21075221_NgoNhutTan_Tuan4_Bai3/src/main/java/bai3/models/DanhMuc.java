package bai3.models;

import java.io.Serializable;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "danh_muc")
public class DanhMuc implements Serializable {
	private static final long serialVersionUID = 1L;
	@Id
	@Column(name = "ma_danh_muc")
	private String maDM;
	@Column(name = "ten_danh_muc")
	private String tenDM;
	@Column(name = "nguoi_quan_ly")
	private String nguoiQuanLy;
	@Column(name = "ghi_chu")
	private String ghiChu;
	@OneToMany(mappedBy = "danhMuc")
	private List<TinTuc> tinTucs;

	public DanhMuc() {
		super();
	}

	public DanhMuc(String maDM, String tenDM, String nguoiQuanLy, String ghiChu, List<TinTuc> tinTucs) {
		super();
		this.maDM = maDM;
		this.tenDM = tenDM;
		this.nguoiQuanLy = nguoiQuanLy;
		this.ghiChu = ghiChu;
		this.tinTucs = tinTucs;
	}

	public String getMaDM() {
		return maDM;
	}

	public void setMaDM(String maDM) {
		this.maDM = maDM;
	}

	public String getTenDM() {
		return tenDM;
	}

	public void setTenDM(String tenDM) {
		this.tenDM = tenDM;
	}

	public String getNguoiQuanLy() {
		return nguoiQuanLy;
	}

	public void setNguoiQuanLy(String nguoiQuanLy) {
		this.nguoiQuanLy = nguoiQuanLy;
	}

	public String getGhiChu() {
		return ghiChu;
	}

	public void setGhiChu(String ghiChu) {
		this.ghiChu = ghiChu;
	}

	@Override
	public String toString() {
		return "DanhMuc [maDM=" + maDM + ", tenDM=" + tenDM + ", nguoiQuanLy=" + nguoiQuanLy + ", ghiChu=" + ghiChu
				+ ", tinTucs=" + tinTucs + "]";
	}
}