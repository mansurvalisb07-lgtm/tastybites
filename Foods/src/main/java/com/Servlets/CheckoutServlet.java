package com.Servlets;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import com.foodies.Dao.OrderDetails;
import com.foodies.models.Cart;
import com.foodies.models.Cartitem;
import com.foodies.models.Order;
import com.foodies.models.Orderitem;
import com.foodies.models.User;
import com.foodies.userImpl.OrderImpl;
import com.foodies.userImpl.OrderitemImpl;

@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private OrderDetails orderDetails;

    @Override
    public void init() throws ServletException {
        // Initialize the orderDetails DAO (Data Access Object)
        orderDetails = new OrderImpl();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");  // Get the logged-in user from the session
        Cart cart = (Cart) session.getAttribute("cart");  // Get the cart from the session

        // Debugging: Check user and cart
        if (user == null) {
            System.out.println("User is not logged in.");
            response.sendRedirect("index.html");  // Redirect to login if the user is not logged in
            return;
        }

        if (cart == null || cart.getItems().isEmpty()) {
            System.out.println("Cart is empty.");
            response.sendRedirect("cart.jsp");  // Redirect to cart page if the cart is empty
            return;
        }

        // Retrieve the payment method and shipping address from the request
        String paymentMethod = request.getParameter("paymentMethod");
        String address = request.getParameter("address");

        // Validate the parameters
        if (paymentMethod == null || address == null || paymentMethod.isEmpty() || address.isEmpty()) {
            System.out.println("Payment method or address is missing or empty.");
            response.sendRedirect("cart.jsp"); // Redirect to cart page if missing or empty
            return;
        }
        // Create a new order
        Order order = new Order();
        order.setResturantId((int) session.getAttribute("resturantId"));  
        order.setUserId(user.getUserId());
        // Assuming restaurant ID is stored in session
        // Calculate the total amount
        int totalAmount = 0;
        for (Cartitem item : cart.getItems().values()) {
            totalAmount += item.getItemprice() * item.getQuantity();
        }
        order.setTotalAmount(totalAmount);
        order.setStatus("pending");
        order.setPaymentMethod(paymentMethod);

       

        // Add the order to the database
        int orderId = orderDetails.addOrder(order);

        // Add the order items to the database
        for (Cartitem item : cart.getItems().values()) {
            int itemId = item.getItemId();
            int quantity = item.getQuantity();
            int price = item.getItemprice();
            int totalPrice = price * quantity;

            Orderitem orderItem = new Orderitem(orderId, itemId, quantity, totalPrice);
            OrderitemImpl orderItemImpl = new OrderitemImpl();
            orderItemImpl.addOrderitem(orderItem);  // Add each item to the order
        }

        // Clear the cart from the session
        session.removeAttribute("cart");

        // Store the order in the session for order confirmation
        session.setAttribute("order", order);

        // Redirect to the order confirmation page
        response.sendRedirect("order_conformation.jsp");
    }
}
