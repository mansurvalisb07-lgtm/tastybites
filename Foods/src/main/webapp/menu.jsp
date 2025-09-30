<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="java.util.List,com.foodies.models.Menu" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Swiggy Menu</title>
    <style>
        body {
    font-family: Arial, sans-serif;
    background-color: #f4f4f4;
    margin: 0;
    display: flex;
    justify-content: center;
    align-items: center;
    flex-direction: column;
    min-height: 100vh;
}

header
{
background-color:#ff8800;
width: 100%;
  height: 100%;
  box-sizing: border-box;
}
h1
{
text-align:center;
color:white;
font-size:50px;
}
  

.menu-container {
    display: flex;
            flex-wrap: wrap;
            gap:10px;
            justify-content: space-evenly;
            padding: 20px;
}

.menu-card {
     width: 280px;
            margin: 15px;
            background-color: #ffffff;
            border-radius: 10px;
            box-shadow: 0 0 15px rgba(0, 0, 0, 0.1);
            overflow: hidden;
            transition: transform 0.3s ease, box-shadow 0.3s ease;
}

.menu-card:hover {
    transform: scale(1.05);
}

.menu-item-image {
    width: 100%;
    height: 200px;
    object-fit: cover;
}

.menu-item-details {
    padding: 15px;
    flex: 1;
}

.item-name {
    font-size: 1.2em;
    margin: 0;
    font-weight: bold;
}

.item-name:nth-child(odd) {
    color: ; /* Green for odd headers */
}

.item-name:nth-child(even) {
    color: #ff5722; /* Orange for even headers */
}

.item-description {
    color: black;
    margin: 10px 0;
    font-size: 0.95em;
}

.item-price-rating {
    display: flex;
    justify-content: space-between;
    align-items: center;
}

.item-price {
    font-size: 1.0em;
    font-weight: bold;
    color: olive;
}

.item-rating {
    color: maroon;
    font-size: 1.0em;
}

/* Button Styling */
.add-to-cart-btn {
    background-color: #ff5722;
    color: white;
    padding: 12px 20px;
    border: none;
    border-radius: 5px;
    font-size: 1.1em;
    cursor: pointer;
    width: 100%;
    margin-top: 15px;
    transition: background-color 0.3s ease;
}

.add-to-cart-btn:hover {
    background-color: #e64a19;
}

/* Add responsive design */
@media (max-width: 768px) {
    .menu-container {
        flex-direction: column;
        align-items: center;
    }

    .menu-card {
        width: 90%;
    }
}

    </style>
</head>
<body>

<header>
<h1>Menu</h1>
</header>
    <div class="menu-container">
     <% 
    
    List<Menu> menus=(List<Menu>)request.getAttribute("menu");
     if(menus !=null)
     {
    for(Menu m:menus)
    {
    %>
        <!-- Card 1 -->
        <div class="menu-card">
            <img src="<%=m.getImagePath() %>" alt="Item 1" class="menu-item-image">
            <div class="menu-item-details">
                <h3 class="item-name"><%=m.getItemName() %></h3>
                <p class="item-description"><%=m.getDescription() %></p>
                <div class="item-price-rating">
                    <p class="item-price">₹<%=m.getPrice() %></p>
                    <p class="item-rating"><%=m.getRatings() %>★</p>
                </div>
                
                <form action="cart" method="post">
                <input type="hidden" name="resturantId" value="<%=m.getResturantId() %>">
                <input type="hidden" name="itemId" value="<%=m.getMenuId() %>">
                <input type="hidden" name="quantity" value="1" min="1">
                <input type="hidden" name="action" value="add">

                <button class="add-to-cart-btn">Add to Cart</button>
                </form>
            </div>
        </div>
        <%} 
        }
        else
        {%>
        <p>No menus found</p>
        <%} %>
    </div>
</body>
</html>
    