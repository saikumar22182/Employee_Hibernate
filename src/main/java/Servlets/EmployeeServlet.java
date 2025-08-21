package Servlets;

import DAO.EmployeeDAO;
import Model.Employee2;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class EmployeeServlet extends HttpServlet {
    private final EmployeeDAO employeeDAO = new EmployeeDAO();

    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            String firstName = req.getParameter("firstName");
            String lastName = req.getParameter("lastName");
            int age = Integer.parseInt(req.getParameter("age"));
            String dob = req.getParameter("dob");
            int sal = Integer.parseInt(req.getParameter("sal"));
            String location = req.getParameter("location");

            Employee2 employee2 = new Employee2(firstName, lastName, age, dob, sal, location);
            employeeDAO.insert(employee2);

            res.setContentType("text/plain");
            res.getWriter().write("Employee inserted successfully.");
        } catch (Exception e) {
            throw new ServletException("Error while inserting employee", e);
        }

    }

}
