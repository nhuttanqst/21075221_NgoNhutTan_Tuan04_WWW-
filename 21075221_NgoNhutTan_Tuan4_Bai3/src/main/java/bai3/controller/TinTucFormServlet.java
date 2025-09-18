package bai3.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;

import java.io.IOException;
import java.util.Set;

import bai3.dao.DanhMucDAO;
import bai3.dao.DanhSachTinTucQuanLyDAO;
import bai3.daoImpl.DanhMucDAOImpl;
import bai3.daoImpl.DanhSachTinTucQuanLyDAOImpl;
import bai3.models.DanhMuc;
import bai3.models.TinTuc;
import bai3.utils.EntityManagerFactoryUtils;

@WebServlet(urlPatterns = "/tinTuc")
public class TinTucFormServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private EntityManagerFactoryUtils entityManagerFactoryUtils;
	private DanhSachTinTucQuanLyDAO danhSachTinTucQuanLyDAO;
	private DanhMucDAO danhMucDAO;

	public TinTucFormServlet() {
		super();
	}

	public void init(ServletConfig config) throws ServletException {
		super.init(config);
		this.entityManagerFactoryUtils = new EntityManagerFactoryUtils();
		this.danhSachTinTucQuanLyDAO = new DanhSachTinTucQuanLyDAOImpl(
				this.entityManagerFactoryUtils.getEntityManager());
		this.danhMucDAO = new DanhMucDAOImpl(this.entityManagerFactoryUtils.getEntityManager());
	}

	public void destroy() {
		entityManagerFactoryUtils.close();
		super.destroy();
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.getRequestDispatcher("/views/TinTucForm.jsp").forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {
	    String maTT = request.getParameter("maTT");
	    String tieuDe = request.getParameter("tieuDe");
	    String lienKet = request.getParameter("lienKet");
	    String noiDung = request.getParameter("noiDung");
	    String danhMuc = request.getParameter("danhMuc");

	    TinTuc tinTuc = new TinTuc();
	    tinTuc.setMaTT(maTT);
	    tinTuc.setTieuDe(tieuDe);
	    tinTuc.setLienKet(lienKet);
	    tinTuc.setNoidungTT(noiDung);
	    
	    DanhMuc dm = danhMucDAO.getDanhMucByMa(danhMuc);
	    if (dm == null) {
	        request.setAttribute("errors", "Danh mục không hợp lệ.");
	        request.getRequestDispatcher("/views/TinTucForm.jsp").forward(request, response);
	        return;
	    }
	    tinTuc.setDanhMuc(dm);
	    
	    ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
	    Validator validator = factory.getValidator();
	    Set<ConstraintViolation<TinTuc>> violations = validator.validate(tinTuc);
	    if (violations.isEmpty()) {
	        danhSachTinTucQuanLyDAO.addTinTuc(tinTuc);
	        request.getSession().setAttribute("tinTuc", tinTuc);
	        response.sendRedirect(request.getContextPath() + "/listTinTuc");
	    } else {
	        StringBuilder stringBuilder = new StringBuilder();
	        violations.forEach(violation -> {
	            stringBuilder.append(violation.getPropertyPath() + ": " + violation.getMessage());
	            stringBuilder.append("<br/>");
	        });

	        request.setAttribute("tinTuc", tinTuc);
	        request.setAttribute("errors", stringBuilder);
	        RequestDispatcher dispatcher = request.getRequestDispatcher("/views/TinTucForm.jsp");
	        dispatcher.forward(request, response);
	    }
	}

}
