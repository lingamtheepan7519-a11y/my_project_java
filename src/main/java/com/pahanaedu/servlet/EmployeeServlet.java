package com.pahanaedu.servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.pahanaedu.model.Employee;
import com.pahanaedu.pattern.SingletonService;
import com.pahanaedu.service.EmployeeServiceMySQL;

public class EmployeeServlet extends HttpServlet {
    private EmployeeServiceMySQL employeeService;

    @Override
    public void init() throws ServletException {
        employeeService = SingletonService.getEmployeeService();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        if (action == null) {
            action = "list";
        }

        switch (action) {
            case "list":
                listEmployees(request, response);
                break;
            case "edit":
                showEditEmployeeForm(request, response);
                break;
            case "delete":
                deleteEmployee(request, response);
                break;
            default:
                listEmployees(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        switch (action) {
            case "add":
                addEmployee(request, response);
                break;
            case "update":
                updateEmployee(request, response);
                break;
            default:
                response.sendRedirect(request.getContextPath() + "/employees");
                break;
        }
    }

    private void listEmployees(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Employee> employees = employeeService.getAllEmployees();

        // Calculate statistics
        int managers = 0;
        int salesStaff = 0;
        int administrators = 0;

        if (employees != null && !employees.isEmpty()) {
            for (Employee employee : employees) {
                if (employee.getPosition() != null) {
                    String position = employee.getPosition().toLowerCase();
                    if (position.contains("manager")) {
                        managers++;
                    } else if (position.contains("sales")) {
                        salesStaff++;
                    } else if (position.contains("admin")) {
                        administrators++;
                    }
                }
            }
        }

        request.setAttribute("employees", employees);
        request.setAttribute("managers", managers);
        request.setAttribute("salesStaff", salesStaff);
        request.setAttribute("administrators", administrators);

        request.getRequestDispatcher("/employees.jsp").forward(request, response);
    }

    private void showEditEmployeeForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String employeeId = request.getParameter("id");
        Employee employee = employeeService.getEmployee(employeeId);

        request.setAttribute("employee", employee);
        request.getRequestDispatcher("/edit-employee.jsp").forward(request, response);
    }

    private void addEmployee(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String firstName = request.getParameter("firstName");
        String lastName = request.getParameter("lastName");
        String email = request.getParameter("email");
        String phoneNumber = request.getParameter("phoneNumber");
        String address = request.getParameter("address");
        String position = request.getParameter("position");

        String employeeId = employeeService.generateEmployeeId();
        Employee employee = new Employee(employeeId, firstName, lastName, email, phoneNumber, address, position);

        if (employeeService.addEmployee(employee)) {
            request.setAttribute("message", "Employee added successfully!");
        } else {
            request.setAttribute("error", "Failed to add employee!");
        }

        response.sendRedirect(request.getContextPath() + "/employees");
    }

    private void updateEmployee(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String employeeId = request.getParameter("employeeId");
        String firstName = request.getParameter("firstName");
        String lastName = request.getParameter("lastName");
        String email = request.getParameter("email");
        String phoneNumber = request.getParameter("phoneNumber");
        String address = request.getParameter("address");
        String position = request.getParameter("position");

        Employee employee = new Employee(employeeId, firstName, lastName, email, phoneNumber, address, position);

        if (employeeService.updateEmployee(employee)) {
            request.setAttribute("message", "Employee updated successfully!");
        } else {
            request.setAttribute("error", "Failed to update employee!");
        }

        response.sendRedirect(request.getContextPath() + "/employees");
    }

    private void deleteEmployee(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String employeeId = request.getParameter("id");

        if (employeeService.deleteEmployee(employeeId)) {
            request.setAttribute("message", "Employee deleted successfully!");
        } else {
            request.setAttribute("error", "Failed to delete employee!");
        }

        response.sendRedirect(request.getContextPath() + "/employees");
    }
}
