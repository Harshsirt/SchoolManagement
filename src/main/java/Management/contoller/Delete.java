package Management.contoller;


import java.io.IOException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import Management.service.*;

@WebServlet("/delete")
public class Delete extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        new Studentservice().delete(id);
        resp.sendRedirect("display");
    }
}