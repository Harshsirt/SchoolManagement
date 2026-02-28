package Management.contoller;


import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import Management.service.*;


@WebServlet("/edit")
public class Edit extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int id = Integer.parseInt(req.getParameter("id"));
        req.setAttribute("student", new Studentservice().getById(id));
        req.getRequestDispatcher("edit.jsp").forward(req, resp);
    }
}