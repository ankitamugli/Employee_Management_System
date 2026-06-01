package com.dcl;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class Register extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String name = req.getParameter("name");
        String phone = req.getParameter("phone");
        String mail = req.getParameter("mail");
        String password = req.getParameter("password");
        String cnfmPassword = req.getParameter("confirm");

        String query = "insert into student values (0,?,?,?,?)";
        int i = 0;

        if (password.equals(cnfmPassword)) {

            try {

                Class.forName("com.mysql.cj.jdbc.Driver");

                Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/feb_mar","root","tiger");

                PreparedStatement ps = con.prepareStatement(query);

                ps.setString(1, name);
                long phn = Long.parseLong(phone);
                ps.setLong(2, phn);
                ps.setString(3, mail);
                ps.setString(4, password);
                i = ps.executeUpdate();
                
               

            } catch (Exception e) {
                e.printStackTrace();
            }

            if (i > 0) {
//                resp.getWriter().println("<h1>Data Added Successfully</h1>");
            	req.setAttribute("sucess","succesfully registered");
                RequestDispatcher rd=req.getRequestDispatcher("register.jsp");
                rd.forward(req,resp);
            } else {
//                resp.getWriter().println("<h1>Failed To Add Data</h1>");
            	req.setAttribute("failed"," failed to registered");
                RequestDispatcher rd=req.getRequestDispatcher("register.jsp");
                rd.forward(req,resp);
            }

        } else {
//            resp.getWriter().println("<h1>Password Mismatch</h1>");
        	req.setAttribute("error","failed to register");
            req.getRequestDispatcher("register.jsp").forward(req,resp);
        }
    }
}