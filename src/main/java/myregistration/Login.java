package myregistration;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/log")
public class Login extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String name=req.getParameter("user").toLowerCase().trim();
		String pass=req.getParameter("pass").toLowerCase().trim();
		int flag=0;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			String url="jdbc:mysql://localhost:3306/log";
	        Connection con=DriverManager.getConnection(url,"root","root");
			String query="select * from students";
		   PreparedStatement ps=con.prepareStatement(query);
		   ResultSet rs=ps.executeQuery();
		   while(rs.next()) {
			   
			   String rsname=rs.getString("name").toLowerCase().trim();
			  String rspass=rs.getString("pass").toLowerCase().trim();
			   if(name.equals(rsname) && pass.equals(rspass)) {
				   resp.getWriter().println("Login Succsessfully");
				   flag=1;
				 
			   }
		   }
		   if(flag==0) {
			   resp.setContentType("text/html");
			resp.getWriter().println("Dear "+name+" You are not register Please Register");
		   RequestDispatcher rd=req.getRequestDispatcher("reg.html");
		   rd.include(req, resp);
		   }
		   
	}
		catch(Exception e) {
			resp.getWriter().print(e);
		}

}
}
