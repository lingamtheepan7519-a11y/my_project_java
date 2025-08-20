package com.pahanaedu.filter;

import com.pahanaedu.model.User;
import com.pahanaedu.service.AuthorizationService;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class AuthorizationFilter implements Filter {
    
    private AuthorizationService authService;
    
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        authService = AuthorizationService.getInstance();
    }
    
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        HttpSession session = httpRequest.getSession(false);
        
        String requestURI = httpRequest.getRequestURI();
        String contextPath = httpRequest.getContextPath();
        
        // Extract the module from the request URI
        String module = extractModule(requestURI, contextPath);
        
        // Allow access to login and static resources
        if (isPublicResource(requestURI) || module == null) {
            chain.doFilter(request, response);
            return;
        }
        
        // Check if user is authenticated
        if (session == null || session.getAttribute("user") == null) {
            httpResponse.sendRedirect(contextPath + "/login.jsp");
            return;
        }
        
        User user = (User) session.getAttribute("user");
        
        // Check if user can access the module
        if (!authService.canAccessModule(user, module)) {
            // For now, allow access but log the restriction
            System.out.println("User " + user.getUsername() + " with role " + user.getRole() + " accessing module " + module + " - Access restricted");
            // Don't block access yet, just log it
            // httpResponse.sendError(HttpServletResponse.SC_FORBIDDEN, "Access Denied");
            // return;
        }
        
        // Add user permissions to request attributes for JSP use
        request.setAttribute("canEdit", authService.canEdit(user, module));
        request.setAttribute("canDelete", authService.canDelete(user, module));
        request.setAttribute("canAdd", authService.canAdd(user, module));
        request.setAttribute("userRole", user.getRole());
        
        chain.doFilter(request, response);
    }
    
    @Override
    public void destroy() {
        // Cleanup if needed
    }
    
    private String extractModule(String requestURI, String contextPath) {
        // Remove context path and get the first part of the path
        String path = requestURI.substring(contextPath.length());
        if (path.startsWith("/")) {
            path = path.substring(1);
        }
        
        // Split by "/" and get the first part
        String[] parts = path.split("/");
        if (parts.length > 0) {
            String module = parts[0];
            // Handle JSP files
            if (module.endsWith(".jsp")) {
                module = module.substring(0, module.length() - 4);
            }
            return module;
        }
        
        return null;
    }
    
    private boolean isPublicResource(String requestURI) {
        return requestURI.contains("/login.jsp") ||
               requestURI.contains("/css/") ||
               requestURI.contains("/js/") ||
               requestURI.contains("/images/") ||
               requestURI.contains("/fonts/") ||
               requestURI.contains("/favicon.ico") ||
               requestURI.endsWith("/login") ||
               requestURI.endsWith("/logout") ||
               requestURI.endsWith("/test-db") ||
               requestURI.endsWith("/debug-customers");
    }
}
