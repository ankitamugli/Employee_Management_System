package com.dcl;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/login")
public class Login extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String mail = req.getParameter("mail");
        String password = req.getParameter("password");
        
        try {
			Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/feb_mar","root","tiger");
            PreparedStatement ps = con.prepareStatement("select * from student where mail=? and passward=?");
           
            
            ps.setString(1, mail);
            ps.setString(2, password);
            
            ResultSet rs=ps.executeQuery();
            if(rs.next()) {
//            	resp.getWriter().println("<h1>login successfully,welcome</h1>"+" "+rs.getString("name"));
            	req.setAttribute("sucess","succesfully registered");
                RequestDispatcher rd=req.getRequestDispatcher("login.jsp");
                rd.forward(req,resp);
            }
            else {
//            	resp.getWriter().println("<h1>failed to login</h1>");
            	req.setAttribute("error","failed to login");
                RequestDispatcher rd=req.getRequestDispatcher("login.jsp");
                rd.forward(req,resp);
            }
            
            
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
