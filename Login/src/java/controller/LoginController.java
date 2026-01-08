/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author ASUS
 */
@WebServlet(name = "NewServlet", urlPatterns = {"/process"})
public class LoginController extends HttpServlet {

   
 

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String name = request.getParameter("name"); 
        String pw = request.getParameter("pw"); 
        if(name.equals("Admin")&&pw.equals("123")){
            String msg = "1"; 
            request.setAttribute("result",msg);
            request.getRequestDispatcher("index.jsp").forward(request, response);
        }else{
            String msg = "0";
             request.setAttribute("result",msg);
            request.getRequestDispatcher("index.jsp").forward(request, response);
    }

   
    }
}
