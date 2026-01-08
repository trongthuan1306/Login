<%-- 
    Document   : index.jsp
    Created on : Jan 8, 2026, 5:28:32 PM
    Author     : ASUS
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <h1>Đăng Nhập</h1>
        <form action="process" method="POST">
            UserName:<input type="text" name="name" value="" /> <br><!-- comment -->
            PassWord:<input type="password" name="pw" value="" /><br><!-- comment -->
            <input type="submit" value="Đăng nhập" />
        </form>
        <%
            String res = (String) request.getAttribute("result");
            if (res == "1") {     %>
            <%= "Login successfully" %>
            <%} if(res == "0") {%>
            <%="Login Failed!!!"%>
            <%}%>
   
    </body>
</html>
