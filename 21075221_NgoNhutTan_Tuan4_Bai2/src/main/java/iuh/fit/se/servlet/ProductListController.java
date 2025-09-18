package iuh.fit.se.servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import iuh.fit.se.dao.ProductDAO;
import iuh.fit.se.daoImpl.ProductDAOImpl;
import iuh.fit.se.utils.EntityManagerFactoryUtils;


@WebServlet(urlPatterns = {"/product" })
public class ProductListController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private EntityManagerFactoryUtils entityManagerFactoryUtils;
	private ProductDAO productDAO;
	
	public ProductListController() {
		super();
	}

	@Override
	public void init(ServletConfig config) throws ServletException {
		super.init(config);
		this.entityManagerFactoryUtils = new EntityManagerFactoryUtils();
		this.productDAO = new ProductDAOImpl(this.entityManagerFactoryUtils.getEntityManager());
	}
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {				
//		Product sp1 = new Product("PRO01", "Nokia Lumia", "", 10, 99000, "resources/images/nokia-lumia.jpg");
//		productDAO.addProduct(sp1);	
//		Product sp2 = new Product("PRO82", "BlackBerry Passport", "", 10, 48000, "resources/images/blackberry-passport.jpg");
//		productDAO.addProduct(sp2);
//		Product sp3 = new Product("PRO83", "Sony Xperia Z5", "", 10, 52000, "resources/images/sony-xperia-z5.jpg");
//		productDAO.addProduct(sp3);
//		Product sp4 = new Product("PRO84", "HTC One M9", "", 10, 83000, "resources/images/htc-one-m9.jpg");
//		productDAO.addProduct(sp4);
//		Product sp5 = new Product("PRO85", "Samsung Galaxy Note 5", "", 10, 71000, "resources/images/samsung-galaxy-note5.jpg");
//		productDAO.addProduct(sp5);
//		Product sp6 = new Product("PRO86", "iPhone 7 Jet Black Plus", "", 10, 120000, "resources/images/iphone-7-jet-black-plus.jpg");
//		productDAO.addProduct(sp6);
		request.setAttribute("products", productDAO.getAllProducts());
		RequestDispatcher rd = getServletContext().getRequestDispatcher("/views/ModelList.jsp");
		rd.forward(request, response);
	} 

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		doGet(request, response);
	}

}
