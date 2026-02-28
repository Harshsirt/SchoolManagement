package Management.contoller;

import java.io.IOException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import Management.entity.Student;
import Management.service.*;

@WebServlet("/update")
public class Update extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {

        Student st = new Student(
                Integer.parseInt(req.getParameter("id")),
                req.getParameter("name"),
                Integer.parseInt(req.getParameter("age")));

        new Studentservice().update(st);

        resp.sendRedirect("display");
    }
}
