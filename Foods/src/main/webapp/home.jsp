<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="java.util.List,com.foodies.models.Resturant" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <meta http-equiv="X-UA-Compatible" content="ie=edge">
    <title>Swiggy-like Restaurant Page</title>
   
 <style>
 @charset "UTF-8";
 body {
            font-family: Arial, sans-serif;
            margin: 0;
            padding: 0;
            background-color: #f4f4f9;
        }
        header {
            color: white;
            padding: 20px;
            text-align: center;
            background:#ff8800;
           
            
           
        }
        header h1 {
            margin: 0;
            font-size: 70px;
           
        }
        header p {
            margin-top: 5px;
        }

        /* Container for Restaurant Cards */
        .restaurant-container {
            display: flex;
            flex-wrap: wrap;
            justify-content: space-evenly;
            padding: 20px;
        }

        /* Restaurant Card Style */
        .restaurant-card {
            width: 280px;
            margin: 15px;
            background-color: #ffffff;
            border-radius: 10px;
            box-shadow: 0 0 15px rgba(0, 0, 0, 0.1);
            overflow: hidden;
            transition: transform 0.3s ease, box-shadow 0.3s ease;
        }
        .restaurant-card:hover {
            transform: scale(1.05);
            box-shadow: 0 0 25px rgba(0, 0, 0, 0.2);
        }
        .restaurant-card img {
            width: 100%;
            height: 200px;
            object-fit: cover;
            border-bottom: 2px solid #ff8800;
        }
        .restaurant-card-content {
            padding: 15px;
        }
        .restaurant-card-content h3 {
            margin: 0;
            font-size: 22px;
            color: #333;
        }
        .restaurant-card-content p {
            margin: 8px 0;
            color: #777;
        }
        .restaurant-card-content .rating {
            font-weight: bold;
            color: #ff6600;
        }
        .restaurant-card-content .address {
            font-size: 14px;
            color: #444;
        }
          .restaurant-card-content .active {
            font-size: 14px;
            color: green;
            }
        .restaurant-card-content .delivery-time {
            font-size: 14px;
            font-weight: bold;
            color: #555;
        }
        .order-button {
            background-color: #ff8800;
            color: white;
            padding: 10px;
            text-align: center;
            font-size: 16px;
            border: none;
            width: 100%;
            cursor: pointer;
            border-radius: 5px;
            margin-top: 15px;
        }
        .order-button:hover {
            background-color: #e65c00;
        }

        /* Swiggy Highlight Section */
        .swiggy-highlight {
            text-align: center;
            padding: 40px;
            color: black;
            font-size: 24px;
        }
         .emoji {
      font-size: 3rem;
      margin-right: 10px;
    }
    a
    {
    text-decoration:none;
    }
 </style>
</head>
<body>

<header>

    <h1>TastyBites</h1>
    <p>Delicious food, delivered fast!</p>
</header>

<div class="swiggy-highlight">
    
    <p>Discover Your Favorite Restaurants! Order Now and Enjoy</p>
</div>

<div class="restaurant-container">
    <!-- Restaurant Card 1 -->
    <% 
    
    List<Resturant> resturants=(List<Resturant>)request.getAttribute("resturant");
    if(resturants !=null)
    {
    for(Resturant rest:resturants)
    {
    %>
    <a href="menu?resturantId=<%=rest.getResturantId() %>">
    <div class="restaurant-card">
        <img src="<%= rest.getImagePath() %>" alt="Restaurant Image">
        <div class="restaurant-card-content">
            <h3><%= rest.getName() %></h3>
            <p class="cuisine-type"><%= rest.getCusinieType() %></p>
            <p class="rating"><%=rest.getRating() %>★</p>
            <p class="delivery-time"><%= rest.getDeliveryTime() %> mins</p>
            <p class="address"><%= rest.getAddress() %></p>
             <p class="active"><%= rest.getIsActive() %></p>
        </div>
    </div>
    </a>
<%} 
}
else
{%>
<p>No resturants</p>
<%} %>
  </div>  

</body>
</html>