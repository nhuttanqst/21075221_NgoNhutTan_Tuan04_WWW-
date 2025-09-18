package bai3.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import bai3.dao.DanhSachTinTucQuanLyDAO;
import bai3.daoImpl.DanhSachTinTucQuanLyDAOImpl;
import bai3.models.TinTuc;
import bai3.utils.EntityManagerFactoryUtils;

import java.io.IOException;
import java.util.List;

@WebServlet(urlPatterns = "/quanLyTinTuc")
public class QuanLyFormServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private EntityManagerFactoryUtils entityManagerFactoryUtils;
    private DanhSachTinTucQuanLyDAO danhSachTinTucQuanLyDAO;

    public QuanLyFormServlet() {
        super();
    }

    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        this.entityManagerFactoryUtils = new EntityManagerFactoryUtils();
        this.danhSachTinTucQuanLyDAO = new DanhSachTinTucQuanLyDAOImpl(this.entityManagerFactoryUtils.getEntityManager());
    }

    public void destroy() {
        entityManagerFactoryUtils.close();
        super.destroy();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<TinTuc> tinTucList = danhSachTinTucQuanLyDAO.getAllTinTuc();
        request.setAttribute("tinTucList", tinTucList);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/views/QuanLyForm.jsp");
        dispatcher.forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String maTT = request.getParameter("maTT");
        if (maTT != null) {
            danhSachTinTucQuanLyDAO.deleteTinTuc(maTT);
        }
        response.sendRedirect(request.getContextPath() + "/quanLyTinTuc");
    }
}
