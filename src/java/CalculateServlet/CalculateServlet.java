package CalculateServlet;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "CalculateServlet", urlPatterns = {"/CalculateServlet"})
public class CalculateServlet extends HttpServlet {

  
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet CalculateServlet</title>");            
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet CalculateServlet at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }

 
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        PrintWriter out = response.getWriter();

        out.println("Calculator");

        int n3 = 0;

        String n1 = request.getParameter("no1");

        String n2 = request.getParameter("no2");

        String opt = request.getParameter("opt");

        if (opt.equals("p")) {

            n3 = Integer.parseInt(n1) + Integer.parseInt(n2);

            out.println(n1 + " + " + n2 + " = " + n3);

        } else if (opt.equals("m")) {

            n3 = Integer.parseInt(n1) - Integer.parseInt(n2);

            out.println(n1 + " - " + n2 + " = " + n3);

        } else if (opt.equals("mul")) {

            n3 = Integer.parseInt(n1) * Integer.parseInt(n2);

            out.println(n1 + " * " + n2 + " = " + n3);

        } else if (opt.equals("d")) {

            n3 = Integer.parseInt(n1) / Integer.parseInt(n2);

            out.println(n1 + " / " + n2 + " = " + n3);


        }
    }

  
    @Override
    public String getServletInfo() {
        return "Short description";
    }

}
