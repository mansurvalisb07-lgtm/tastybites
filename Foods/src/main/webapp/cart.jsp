<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="com.foodies.models.Cart,com.foodies.models.Cartitem,java.util.*" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Cart Items - Swiggy-like Format</title>
    <style>
    
    /* Reset some basic styling */
* {
    margin: 0;
    padding: 0;
    box-sizing: border-box;
}

body {
    font-family: Arial, sans-serif;
    background-color: #f4f4f4;
    padding: 20px;
}

/* Cart Container */
.cart-container {
    max-width: 600px;
    margin: auto;
    background-color: #fff;
    padding:20px;
    border-radius: 8px;
    box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
}

h1 {
    text-align: center;
    margin-bottom: 20px;
}

/* Cart Item Layout */
.cart-item {
    display: flex;
    align-items: center;
    justify-content: space-between;
    margin-bottom: 20px;
    padding: 10px;
    border-bottom: 1px solid #ddd;
}

.cart-item:last-child {
    border-bottom: none;
}


.item-details {
    flex-grow: 1;
    padding-left: 20px;
}

.item-details h2 {
    font-size: 18px;
    color: #333;
}

.item-details p {
    font-size: 14px;
    color: #777;
}

.item-quantity {
    display: flex;
    align-items: center;
    justify-content: center;
    margin-right:200px;
}

.item-quantity button {
    background-color: #f0f0f0;
    border: 1px solid #ddd;
    padding: 5px 10px;
    font-size: 18px;
    cursor: pointer;
    margin: 0 5px;
    border-radius: 4px;
}

.item-quantity span {
    font-size: 16px;
    margin: 0 5px;
}

/* Item price */
.item-price {
    font-size: 18px;
    font-weight: bold;
    color: #333;
}

/* Total section */
.total-section {
    display: flex;
    justify-content: space-between;
    align-items: center;
    margin-top: 20px;
}

.total-price h2 {
    font-size: 20px;
    color: #333;
}

.total-price span {
    font-size: 22px;
    font-weight: bold;
    color: #f57224;
}

.checkout-btn {
    background-color: #f57224;
    color: white;
    border: none;
    padding: 10px 20px;
    font-size: 18px;
    cursor: pointer;
    border-radius: 4px;
}

.checkout-btn:hover {
    background-color: #e65b1d;
}
a{
text-decoration:none;
color:white;
}
    
    </style>
</head>
<body>
  <div class="cart-container">
        <h1>Cart</h1>

<%
  Cart cart=(Cart)session.getAttribute("cart");
  Integer resturantId=(Integer)session.getAttribute("resturantId");

if(cart!=null && !cart.getItems().isEmpty()){
	for(Cartitem item:cart.getItems().values()){
%>

  
       <div class="cart-item">
    <div class="item-details">
       <div><h2><%= item.getItemName() %></h2></div> 
        <div class="item-quantity">
        <form action="cart" method="post">
            <input type="hidden" name="itemId" value="<%= item.getItemId() %>">
             <input type="hidden" name="resturantId" value="<%= item.getResturantId() %>">
            <input type="hidden" name="action" value="update">
            <input type="hidden" name="quantity" value="<%= item.getQuantity() - 1 %>">
            <button class="minus" <% if (item.getQuantity() == 1) { %>disabled<% } %>>-</button>
        </form>
        
        <!-- Display Current Quantity -->
        <p><%= item.getQuantity() %></p>
        <!-- Form to Increase Quantity -->
        <form action="cart" method="post">
            <input type="hidden" name="itemId" value="<%= item.getItemId() %>">
             <input type="hidden" name="resturantId" value="<%= item.getResturantId() %>">
            <input type="hidden" name="action" value="update">
            <input type="hidden" name="quantity" value="<%= item.getQuantity() + 1 %>">
            <button class="plus">+</button>
        </form>
    </div>
        
  

    <!-- Price Display -->
      <div class="item-price">₹<%= item.getItemprice() %></div> 
      <div class="item-price">Total:<%=item.getItemprice()*item.getQuantity() %></div>
      
        
        
    </div>
    
    <!-- Quantity Section -->
    
    <!-- Remove Item Button -->
    <div>
        <form action="cart" method="post">
            <input type="hidden" name="itemId" value="<%= item.getItemId() %>">
            <input type="hidden" name="resturantId" value="<%= item.getResturantId() %>">
            <input type="hidden" name="action" value="remove">
            <button class="checkout-btn">Remove</button>
        </form>
    </div>
</div>

    <%
    }%>
      <div class="total-section">
            <div class="total-price">
                <h2>GrandTotal:</h2>
                <span><%=cart.getTotalPrice() %></span>
            </div>
          
            <div class="add-more-items"><button class="checkout-btn"><a href="menu?resturantId=<%=session.getAttribute("resturantId") %>" class="btn add-more-items">Add More Items</a></button></div>
             </div>
             <%} %> 
            <% if(session.getAttribute("cart") !=null){ %>
            <form action="checkout.jsp" method="post">
            <button type="submit" class="checkout-btn">Proceed to Checkout</button>
       </form>
        <%}else{ %>
         <h2>No items found</h2>
        <%} %>
       
     </div>
    
  

</body>
</html>