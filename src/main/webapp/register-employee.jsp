<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Register</title>

<style>
    body {
        margin: 0;
        padding: 0;
        font-family: Arial, sans-serif;
        background: #f2f2f2;
        display: flex;
        justify-content: center;
        align-items: center;
        height: 100vh;
    }

    .container {
        background: #fff;
        padding: 25px 35px;
        width: 350px;
        border-radius: 10px;
        box-shadow: 0 0 10px rgba(0,0,0,0.2);
    }

    h2 {
        text-align: center;
        color: #444;
        background: #ffeb3b;
        padding: 10px;
        border-radius: 5px;
        margin-bottom: 20px;
    }

    label {
        font-weight: bold;
        display: block;
        margin-bottom: 5px;
        color: #333;
    }

    input[type="text"],
    input[type="password"],
    input[type="email"] {
        width: 100%;
        padding: 10px;
        margin-bottom: 15px;
        border-radius: 5px;
        border: 1px solid #ccc;
    }

    input[type="submit"] {
        width: 100%;
        padding: 10px;
        background: #4CAF50;
        border: none;
        color: white;
        font-size: 16px;
        border-radius: 5px;
        cursor: pointer;
    }

    input[type="submit"]:hover {
        background: #45a049;
    }
</style>
</head>

<body>

<div class="container">

<h3 style="color:purple;">${message}</h3>

    <h2>Register Here</h2>

    <form action="register-employee" method="post">
        <label>Enter Name :</label>
        <input type="text" placeholder="Enter Name" name="name" required="name">

        <label>Enter Email :</label>
        <input type="email" placeholder="Enter Email" name="email" required="email">

        <label>Enter Password :</label>
        <input type="password" placeholder="Enter Password" name="password" required="password">
         
         <label>Gender :</label>
         <input type="radio" name="gender" value="Male" required="required">Male
         <input type="radio" name="gender" value="Female" required="required">Female
<br><br>

         <label>City : </label>  
         <select name="city" required="required">
         
         <option>Pune</option>
         <option>Mumbai</option>
         <option>Delhi</option>
         <option>Nagpur</option>
         
         
         
         </select>


        <input type="submit" value="Register">
    </form>
</div>

</body>
</html>
