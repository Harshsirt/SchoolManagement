package Management.contoller;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import Management.service.*;

@WebServlet("/display")
public class Display extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        Studentservice service = new Studentservice();
        req.setAttribute("list", service.getAll());
        req.getRequestDispatcher("display.jsp").forward(req, resp);
    }
}
