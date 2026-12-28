package myregistration;

import java.io.IOException;
import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import com.mysql.cj.xdevapi.PreparableStatement;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/regg")
public class Register extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	String name=req.getParameter("user").toLowerCase().trim();
	String pass=req.getParameter("pass").toLowerCase().trim();
	String gmail=req.getParameter("mail").toLowerCase().trim();
	String gender=req.getParameter("gender").toLowerCase().trim();
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		String url="jdbc:mysql://localhost:3306/log";
        Connection con=DriverManager.getConnection(url,"root","root");
		String query="insert into students values (?,?,?,?)";
	   PreparedStatement ps=con.prepareStatement(query);
	   ps.setString(1, name);
	   ps.setString(2, pass);
	   ps.setString(3, gmail);
	   ps.setString(4, gender);
	   int i=ps.executeUpdate();
	   if(i>0) {
		   resp.setContentType("text/html");
		   resp.getWriter().println("You are Successfully Register");
		   RequestDispatcher rd=req.getRequestDispatcher("index.html");
		   rd.include(req, resp);
		   
	   }
	   else {
		   resp.setContentType("text/html");
		   resp.getWriter().println("Registration Failed");
		   RequestDispatcher rd=req.getRequestDispatcher("reg.html");
		   rd.include(req, resp);
	   }
		
		
	}
	catch (Exception e) {
		resp.getWriter().print(e);
		// TODO: handle exception
	}
	}

}
