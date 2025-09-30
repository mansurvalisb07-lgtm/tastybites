<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Food Delivery App</title>
    <style>
    /* General Styles */
body {
    font-family: Arial, sans-serif;
    background-color: #f7f7f7;
    margin: 0;
    padding: 0;
}

.container {
    max-width: 600px;
    margin: 20px auto;
    padding: 20px;
    background-color: white;
    border-radius: 8px;
    box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
}

h1 {
    text-align: center;
    color: #333;
}

h2 {
    margin-bottom: 10px;
    font-size: 1.2em;
    color: #333;
}

.section {
    margin-bottom: 20px;
}

label {
    display: block;
    margin-bottom: 5px;
    font-size: 1em;
    color: #666;
}

select, textarea, input {
    width: 100%;
    padding: 10px;
    margin-bottom: 15px;
    border: 1px solid #ddd;
    border-radius: 4px;
}

button {
    width: 100%;
    padding: 15px;
    background-color:  #e65b1d;
    color: white;
    font-size: 1.2em;
    border: none;
    border-radius: 4px;
    cursor: pointer;
}

button:hover {
    background-color: black;
}

textarea {
    height: 80px;
}

/* Responsive Design */
@media (max-width: 480px) {
    .container {
        padding: 15px;
    }

    h1 {
        font-size: 1.5em;
    }
}
    
    </style>
</head>
<body>
    <div class="container">
        <h1>Food Delivery Checkout</h1>
        <form action="checkout" method="post">
        <!-- Address Form -->
        <div class="section">
            <h2>Delivery Address</h2>
            <textarea id="new-address-text" placeholder="Enter your address here..." name="address" required></textarea>
        </div>
        
        <!-- Payment Method Form -->
        <div class="section">
            <h2>Payment Method</h2>
            <select id="payment-method" name="paymentMethod">
                <option value="card" name="paymentMethod">Credit/Debit Card</option>
                <option value="paypal" name="paymentMethod">PayPal</option>
                <option value="cash" name="paymentMethod">Cash on Delivery</option>
            </select>
            <div id="card-details" style="display: none;">
                <label for="card-number">Card Number:</label>
                <input type="text" id="card-number" placeholder="XXXX XXXX XXXX XXXX">
                <label for="expiry-date">Expiry Date:</label>
                <input type="text" id="expiry-date" placeholder="MM/YY">
                <label for="cvv">CVV:</label>
                <input type="text" id="cvv" placeholder="XXX">
            </div>
        </div>

        <!-- Summary and Confirm -->
        <div class="section">
            <button id="confirm-order" type="submit">Confirm Order</button>
        </div>
        </form>
    </div>

   
</body>
</html>
    