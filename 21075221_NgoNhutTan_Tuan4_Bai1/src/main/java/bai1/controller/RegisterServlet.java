package bai1.controller;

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
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Set;

import bai1.dao.UserDAO;
import bai1.daoImpl.UserDAOImpl;
import bai1.models.User;
import bai1.utils.EntityManagerFactoryUtil;

@WebServlet(urlPatterns = "/register")
public class RegisterServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private EntityManagerFactoryUtil entityMangerFactoryUtil;
	private UserDAO userDAO;
	public RegisterServlet() {
        super();
    }
    
    @Override
    public void init(ServletConfig config) throws ServletException {
    	super.init(config);
    	this.entityMangerFactoryUtil = new EntityManagerFactoryUtil();
    	this.userDAO = new UserDAOImpl(entityMangerFactoryUtil.getEntityManager());
    }
    
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String firstName = request.getParameter("firstname");
		String lastName = request.getParameter("lastname");
		String email = request.getParameter("email");
		String reemail = request.getParameter("reemail");
		String password = request.getParameter("password");
		String month = request.getParameter("month");
		String day = request.getParameter("day");
		String year = request.getParameter("year");
		String gender = request.getParameter("gender");
		
		if (day == null || day.isEmpty() || month == null || month.isEmpty() || year == null || year.isEmpty()) {
	        request.setAttribute("errorMessage", "Please enter complete date of birth information.");
	        RequestDispatcher rd = request.getRequestDispatcher("/views/user/register.jsp");
	        rd.forward(request, response);
	        return;
	    }
		
		if (Integer.parseInt(day) < 10) {
	        day = "0" + day;
	    }
	    if (Integer.parseInt(month) < 10) {
	        month = "0" + month;
	    }
		String birthDayStr = day + "/" + month + "/" + year;
		Date birthDay = null;
		try {
			SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy");
			birthDay = format.parse(birthDayStr);
		} catch (ParseException e) {
			e.printStackTrace();
		}
		if (!email.equals(reemail)) {
	        request.setAttribute("errorMessage", "The re-entered email does not match.");
	        RequestDispatcher rd = request.getRequestDispatcher("/views/user/register.jsp");
	        rd.forward(request, response);
	        return;
	    }

		if(userDAO.isEmailExists(email)) {
			request.setAttribute("errorMessage", "Email has been registered with another account.");
			RequestDispatcher rd = request.getRequestDispatcher("/views/user/register.jsp");
	        rd.forward(request, response);
	        return;
		}
		User newUser = new User();
		newUser.setFirstName(firstName);
		newUser.setLastName(lastName);
		newUser.setPassword(password);
		newUser.setBirthDay(birthDay);
		newUser.setGender(gender);
		newUser.setEmail(email);
		
		ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
		Validator validator = factory.getValidator();
		Set<ConstraintViolation<User>> violations = validator.validate(newUser);
		if(violations.isEmpty()) {
			userDAO.add(newUser);
			request.getSession().setAttribute("user", newUser);
			response.sendRedirect(request.getContextPath() + "/views/user/accountList.jsp");
		} else {
			RequestDispatcher dispatcher = request.getRequestDispatcher("views/user/register.jsp");
            
            StringBuilder stringBuilder = new StringBuilder();
            violations.forEach(violation -> {
            	stringBuilder.append(violation.getPropertyPath() + ": " + violation.getMessage());
            	stringBuilder.append("<br />");
            });
            
            request.setAttribute("user", newUser);
            request.setAttribute("errors", stringBuilder);
            dispatcher.forward(request, response);
		}
	}
	
	@Override
	public void destroy() {
		this.entityMangerFactoryUtil.close();
		super.destroy();
	}
}
