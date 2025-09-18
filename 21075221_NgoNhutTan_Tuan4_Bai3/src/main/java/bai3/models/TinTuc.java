package bai3.models;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "tin_tuc")
public class TinTuc implements Serializable {
	private static final long serialVersionUID = 9017602316365718604L;

	@Id
	@Column(name = "ma_tin_tuc")
	@NotNull(message = "Mã tin tức không được rỗng")
	@NotEmpty(message = "Mã tin tức không được để trống")
	private String maTT;
	@NotNull(message = "Tiêu đề không được rỗng")
	@NotEmpty(message = "Tiêu đề không được để trống")
	@Column(name = "tieu_de")
	private String tieuDe;
	@Column(name = "noi_dung_tt")
	@NotNull(message = "Nội dung không được rỗng")
	@NotEmpty(message = "Nội dung không được để trống")
	@Size(max = 255, message = "Nội dung không được vượt quá 255 ký tự.")
	private String noidungTT;
	@Column(name = "lien_ket")
	@NotNull(message = "Liên kết không được rỗng")
	@NotEmpty(message = "Liên kết không được để trống")
	@Pattern(regexp = "^http://.+$",  message = "Liên kết phải bắt đầu bằng 'http://'.")
	private String lienKet;
	@ManyToOne
	@JoinColumn(name = "ma_danh_muc")
	@NotNull(message = "Danh mục tin không được rỗng")
	private DanhMuc danhMuc;

	public TinTuc() {
		super();
		// TODO Auto-generated constructor stub
	}

	public TinTuc(String maTT, String tieuDe, String noidungTT, String lienKet, DanhMuc danhMuc) {
		super();
		this.maTT = maTT;
		this.tieuDe = tieuDe;
		this.noidungTT = noidungTT;
		this.lienKet = lienKet;
		this.danhMuc = danhMuc;
	}

	public String getMaTT() {
		return maTT;
	}

	public void setMaTT(String maTT) {
		this.maTT = maTT;
	}

	public String getTieuDe() {
		return tieuDe;
	}

	public void setTieuDe(String tieuDe) {
		this.tieuDe = tieuDe;
	}

	public String getNoidungTT() {
		return noidungTT;
	}

	public void setNoidungTT(String noidungTT) {
		this.noidungTT = noidungTT;
	}

	public String getLienKet() {
		return lienKet;
	}

	public void setLienKet(String lienKet) {
		this.lienKet = lienKet;
	}

	public DanhMuc getDanhMuc() {
		return danhMuc;
	}

	public void setDanhMuc(DanhMuc danhMuc) {
		this.danhMuc = danhMuc;
	}

	@Override
	public String toString() {
		return "TinTuc [maTT=" + maTT + ", tieuDe=" + tieuDe + ", noidungTT=" + noidungTT + ", lienKet=" + lienKet
				+ ", danhMuc=" + danhMuc + "]";
	}

}