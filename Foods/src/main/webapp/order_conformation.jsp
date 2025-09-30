<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Order Confirmation - Food Delivery</title>
    <style>
    /* General styles for the page */
body {
    font-family: Arial, sans-serif;
    background-color: #f8f8f8;
    margin: 0;
    padding: 0;
}

/* Centering the confirmation card */
.confirmation-container {
    display: flex;
    justify-content: center;
    align-items: center;
    height: 100vh;
}

/* Confirmation card styles */
.confirmation-card {
    background-color: white;
    padding: 20px;
    border-radius: 10px;
    box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
    text-align: center;
    width: 350px;
}

h1 {
    color: #e65b1d;
}

.thank-you {
    color: #555;
    margin-bottom: 20px;
}

button.back-home-btn {
    background-color:#e65b1d;
    color: white;
    border: none;
    padding: 10px 20px;
    font-size: 16px;
    border-radius: 5px;
    cursor: pointer;
    margin-top: 20px;
    transition: background-color 0.3s;
}

button.back-home-btn:hover {
    background-color:black ;
}
a
{
text-decoration:none;
color:white;
}
    
    </style>
</head>
<body>

    <div class="confirmation-container">
        <div class="confirmation-card">
            <h1>Order Confirmed!</h1>
            <p class="thank-you">Thank you for your order! We're preparing your food and will deliver it shortly.</p>
            <button class="back-home-btn"><a href="home">Back to Home</a></button>
        </div>
    </div>

</body>
</html>
    