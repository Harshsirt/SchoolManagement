package Management.contoller;


import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import Management.entity.*;
import Management.service.*;



@WebServlet("/register")
public class Register extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int id = Integer.parseInt(req.getParameter("id"));
        String name = req.getParameter("name");
        int age = Integer.parseInt(req.getParameter("age"));

        Student st = new Student(id, name, age);
        Studentservice service = new Studentservice();

        service.save(st);

        resp.sendRedirect("index.jsp");
    }
}