package com.Servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import com.foodies.models.User;

@WebServlet("/callingservlet")
public class SignupServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // Handle the login functionality
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        // Retrieve the email and password from the request parameters
        String email = req.getParameter("email");
        String password = req.getParameter("password");

        // Initialize session and attempt count
        HttpSession session = req.getSession();
        Integer count = (Integer) session.getAttribute("attempts");
        if (count == null) {
            count = 3;  // Initial attempts count
            session.setAttribute("attempts", count);
        }

        // Validate user credentials
        if (validateUser(email, password)) {
            // If login is successful
            User loggedInUser = getUserByEmail(email);  // Fetch the full user details from DB
            session.setAttribute("user", loggedInUser);  // Store user object in session

            session.removeAttribute("attempts");  // Reset attempts on successful login
            resp.sendRedirect("home");  // Redirect to checkout page after successful login
        } else {
            // If login fails, check remaining attempts
            if (count > 1) {
                out.println("Invalid email or password. " + (count - 1) + " attempts left.");
                session.setAttribute("attempts", count - 1);  // Decrease attempts count
                RequestDispatcher rd = req.getRequestDispatcher("index.html");
                rd.include(req, resp);
            } else {
                out.println("Your attempts have failed. Please contact the admin.");
                session.removeAttribute("attempts");  // Remove attempts after failure
                RequestDispatcher rd = req.getRequestDispatcher("index.html");
                rd.include(req, resp);
            }
        }
    }

    // Method to validate user credentials (email and password)
    private static boolean validateUser(String email, String password) {
        boolean isValid = false;

        try {
            // Database connection parameters
            String url = "jdbc:mysql://127.0.0.1:3305/foodies";  // Database URL
            String username = "root";  // DB username
            String dbPassword = "root";  // DB password

            // Load JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish connection to the database
            try (Connection connection = DriverManager.getConnection(url, username, dbPassword)) {
                String SELECT = "SELECT * FROM user WHERE email=? AND password=?";
                PreparedStatement pstmt = connection.prepareStatement(SELECT);
                pstmt.setString(1, email);
                pstmt.setString(2, password);  // In a real application, hash the password before checking

                ResultSet res = pstmt.executeQuery();
                if (res.next()) {
                    isValid = true;  // User found in database, login is valid
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return isValid;
    }

    // Method to fetch user details by email from the database
    private static User getUserByEmail(String email) {
        User user = null;

        try {
            // Database connection parameters
            String url = "jdbc:mysql://127.0.0.1:3305/foodies";  // Database URL
            String username = "root";  // DB username
            String dbPassword = "root";  // DB password

            // Load JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish connection to the database
            try (Connection connection = DriverManager.getConnection(url, username, dbPassword)) {
                String SELECT = "SELECT * FROM user WHERE email=?";
                PreparedStatement pstmt = connection.prepareStatement(SELECT);
                pstmt.setString(1, email);

                ResultSet res = pstmt.executeQuery();
                if (res.next()) {
                    // Retrieve user details from the result set
                    int userId = res.getInt("userId");
                    String userEmail = res.getString("email");
                    String userName = res.getString("name");  // Assuming 'name' field exists in the user table

                    // Create a new User object with the retrieved details
                    user = new User(userId, userEmail, userName);  // Return the fully populated user object
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return user;  // Return the User object with details populated
    }
}
