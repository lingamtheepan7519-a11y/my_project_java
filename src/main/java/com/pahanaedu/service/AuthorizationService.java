package com.pahanaedu.service;

import com.pahanaedu.model.User;
import java.util.*;

public class AuthorizationService {
    private static AuthorizationService instance;
    
    private AuthorizationService() {}
    
    public static AuthorizationService getInstance() {
        if (instance == null) {
            instance = new AuthorizationService();
        }
        return instance;
    }
    
    // Check if user can access a specific module
    public boolean canAccessModule(User user, String module) {
        if (user == null) return false;
        
        String role = user.getRole().toUpperCase();
        
        switch (module.toLowerCase()) {
            case "dashboard":
                return true; // All roles can access dashboard
                
            case "customers":
                return role.equals("ADMIN") || role.equals("EMPLOYEE");
                
            case "books":
                return true; // All roles can access books
                
            case "sales":
                return role.equals("ADMIN") || role.equals("EMPLOYEE");
                
            case "stock":
                return role.equals("ADMIN") || role.equals("EMPLOYEE");
                
            case "suppliers":
                return role.equals("ADMIN");
                
            case "employees":
                return role.equals("ADMIN");
                
            case "orders":
                return role.equals("ADMIN") || role.equals("EMPLOYEE");
                
            case "billing":
                return role.equals("ADMIN") || role.equals("EMPLOYEE");
                
            default:
                return false;
        }
    }
    
    // Check if user can perform specific actions
    public boolean canPerformAction(User user, String module, String action) {
        if (user == null) return false;
        
        String role = user.getRole().toUpperCase();
        
        // ADMIN has full access to everything
        if (role.equals("ADMIN")) {
            return true;
        }
        
        // USER role - read-only access to books only
        if (role.equals("USER")) {
            if (module.equalsIgnoreCase("books")) {
                return action.equalsIgnoreCase("view") || action.equalsIgnoreCase("search");
            }
            return false;
        }
        
        // EMPLOYEE role - full access to billing, read access to books, limited access to others
        if (role.equals("EMPLOYEE")) {
            switch (module.toLowerCase()) {
                case "books":
                    return action.equalsIgnoreCase("view") || action.equalsIgnoreCase("search");
                case "billing":
                    return true; // Full access to billing
                case "customers":
                    return action.equalsIgnoreCase("view") || action.equalsIgnoreCase("add") || action.equalsIgnoreCase("edit");
                case "sales":
                    return action.equalsIgnoreCase("view") || action.equalsIgnoreCase("create");
                case "stock":
                    return action.equalsIgnoreCase("view") || action.equalsIgnoreCase("update");
                case "orders":
                    return action.equalsIgnoreCase("view") || action.equalsIgnoreCase("create") || action.equalsIgnoreCase("update");
                default:
                    return false;
            }
        }
        
        return false;
    }
    
    // Get accessible modules for a user
    public List<String> getAccessibleModules(User user) {
        List<String> modules = new ArrayList<>();
        
        if (user == null) return modules;
        
        String role = user.getRole().toUpperCase();
        
        // All roles can access dashboard and books
        modules.add("dashboard");
        modules.add("books");
        
        if (role.equals("ADMIN")) {
            // Admin has access to all modules
            modules.addAll(Arrays.asList("customers", "sales", "stock", "suppliers", "employees", "orders", "billing"));
        } else if (role.equals("EMPLOYEE")) {
            // Employee has access to most modules except suppliers and employees management
            modules.addAll(Arrays.asList("customers", "sales", "stock", "orders", "billing"));
        } else if (role.equals("USER")) {
            // User only has access to dashboard and books (view only)
            // No additional modules
        }
        
        return modules;
    }
    
    // Check if user can edit/delete
    public boolean canEdit(User user, String module) {
        return canPerformAction(user, module, "edit");
    }
    
    public boolean canDelete(User user, String module) {
        return canPerformAction(user, module, "delete");
    }
    
    public boolean canAdd(User user, String module) {
        return canPerformAction(user, module, "add");
    }
}
