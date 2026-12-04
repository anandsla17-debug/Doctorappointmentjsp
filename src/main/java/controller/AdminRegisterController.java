package controller;





import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Adminmodel;
import service.AdminService;

@WebServlet("/Adminregister") //=>api path =>jsp connection
public class AdminRegisterController extends HttpServlet{
	AdminService adminService= new AdminService();
	@Override
	public void doPost(HttpServletRequest request,HttpServletResponse response) throws IOException {
	String id=	 request.getParameter("id");// 1
	String name=request.getParameter("name");//2
	String role=request.getParameter("role");//3
	String password=request.getParameter("password");//4=>jsp
	Adminmodel adminmodel= new Adminmodel(id, name, role, password);//=>constructor
String result	=adminService.adminregisterlogic(adminmodel);

if(result.equals("Staff register successfull")) {
	response.sendRedirect("Adminlogin.jsp");
}else {

	response.setContentType("text/html"); //=>html page
	PrintWriter out=response.getWriter();//=>message
	out.println("<h1 style='color:green'>"+result+"</h1>");
	
}
	}
	
	

}

