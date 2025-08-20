package com.pahanaedu.servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.pahanaedu.model.Supplier;
import com.pahanaedu.pattern.SingletonService;
import com.pahanaedu.service.SupplierServiceMySQL;

public class SupplierServlet extends HttpServlet {
    private SupplierServiceMySQL supplierService;

    @Override
    public void init() throws ServletException {
        supplierService = SingletonService.getSupplierService();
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
                listSuppliers(request, response);
                break;
            case "edit":
                showEditSupplierForm(request, response);
                break;
            case "delete":
                deleteSupplier(request, response);
                break;
            default:
                listSuppliers(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        switch (action) {
            case "add":
                addSupplier(request, response);
                break;
            case "update":
                updateSupplier(request, response);
                break;
            default:
                response.sendRedirect(request.getContextPath() + "/suppliers");
                break;
        }
    }

    private void listSuppliers(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Supplier> suppliers = supplierService.getAllSuppliers();

        // Calculate statistics
        int withEmail = 0;
        int withPhone = 0;
        int withAddress = 0;

        if (suppliers != null && !suppliers.isEmpty()) {
            for (Supplier supplier : suppliers) {
                if (supplier.getSupplierEmail() != null && !supplier.getSupplierEmail().isEmpty()) {
                    withEmail++;
                }
                if (supplier.getSupplierPhoneNumber() != null && !supplier.getSupplierPhoneNumber().isEmpty()) {
                    withPhone++;
                }
                if (supplier.getAddress() != null && !supplier.getAddress().isEmpty()) {
                    withAddress++;
                }
            }
        }

        request.setAttribute("suppliers", suppliers);
        request.setAttribute("withEmail", withEmail);
        request.setAttribute("withPhone", withPhone);
        request.setAttribute("withAddress", withAddress);

        request.getRequestDispatcher("/suppliers.jsp").forward(request, response);
    }

    private void showEditSupplierForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String supplierId = request.getParameter("id");
        Supplier supplier = supplierService.getSupplier(supplierId);

        request.setAttribute("supplier", supplier);
        request.getRequestDispatcher("/edit-supplier.jsp").forward(request, response);
    }

    private void addSupplier(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String name = request.getParameter("name");
        String phoneNumber = request.getParameter("phoneNumber");
        String email = request.getParameter("email");
        String address = request.getParameter("address");

        String supplierId = supplierService.generateSupplierId();
        Supplier supplier = new Supplier(supplierId, name, phoneNumber, email, address);

        if (supplierService.addSupplier(supplier)) {
            request.setAttribute("message", "Supplier added successfully!");
        } else {
            request.setAttribute("error", "Failed to add supplier!");
        }

        response.sendRedirect(request.getContextPath() + "/suppliers");
    }

    private void updateSupplier(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String supplierId = request.getParameter("supplierId");
        String name = request.getParameter("name");
        String phoneNumber = request.getParameter("phoneNumber");
        String email = request.getParameter("email");
        String address = request.getParameter("address");

        Supplier supplier = new Supplier(supplierId, name, phoneNumber, email, address);

        if (supplierService.updateSupplier(supplier)) {
            request.setAttribute("message", "Supplier updated successfully!");
        } else {
            request.setAttribute("error", "Failed to update supplier!");
        }

        response.sendRedirect(request.getContextPath() + "/suppliers");
    }

    private void deleteSupplier(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String supplierId = request.getParameter("id");

        if (supplierService.deleteSupplier(supplierId)) {
            request.setAttribute("message", "Supplier deleted successfully!");
        } else {
            request.setAttribute("error", "Failed to delete supplier!");
        }

        response.sendRedirect(request.getContextPath() + "/suppliers");
    }
}
