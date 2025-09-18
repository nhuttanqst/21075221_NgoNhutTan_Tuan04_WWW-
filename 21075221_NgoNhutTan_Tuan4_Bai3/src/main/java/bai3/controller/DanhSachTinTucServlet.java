package bai3.controller;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import bai3.dao.DanhMucDAO;
import bai3.dao.DanhSachTinTucQuanLyDAO;
import bai3.daoImpl.DanhMucDAOImpl;
import bai3.daoImpl.DanhSachTinTucQuanLyDAOImpl;
import bai3.models.DanhMuc;
import bai3.models.TinTuc;
import bai3.utils.EntityManagerFactoryUtils;

@WebServlet(urlPatterns = "/listTinTuc")
public class DanhSachTinTucServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    private EntityManagerFactoryUtils entityManagerFactoryUtils;
    private DanhSachTinTucQuanLyDAO danhSachTinTucQuanLyDAO;
    private DanhMucDAO danhMucDAO;
    public DanhSachTinTucServlet() {
        super();
    }
    
    @Override
    public void init(ServletConfig config) throws ServletException {
    	super.init(config);
    	this.entityManagerFactoryUtils = new EntityManagerFactoryUtils();
    	this.danhSachTinTucQuanLyDAO = new DanhSachTinTucQuanLyDAOImpl(this.entityManagerFactoryUtils.getEntityManager());
    	this.danhMucDAO = new DanhMucDAOImpl(this.entityManagerFactoryUtils.getEntityManager());
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String maDM = request.getParameter("maDM");
        List<DanhMuc> danhMucList = danhMucDAO.getAllDanhMuc();
        Map<DanhMuc, List<TinTuc>> tinTucMap = new HashMap<>();

        if (maDM != null && !maDM.isEmpty()) {
            DanhMuc selectedDanhMuc = danhMucDAO.getDanhMucByMa(maDM);
            if (selectedDanhMuc != null) {
                List<TinTuc> tinTucList = danhSachTinTucQuanLyDAO.getTinTucByDanhMuc(maDM);
                tinTucMap.put(selectedDanhMuc, tinTucList);
            }
        } else {
            for (DanhMuc danhMuc : danhMucList) {
                List<TinTuc> tinTucList = danhSachTinTucQuanLyDAO.getTinTucByDanhMuc(danhMuc.getMaDM());
                tinTucMap.put(danhMuc, tinTucList);
            }
        }

        request.setAttribute("tinTucMap", tinTucMap);
        request.setAttribute("danhMucList", danhMucList);
        request.getRequestDispatcher("/views/DanhSachTinTuc.jsp").forward(request, response);
    }

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}
	
	@Override
	public void destroy() {
		entityManagerFactoryUtils.close();
		super.destroy();
	}
}
