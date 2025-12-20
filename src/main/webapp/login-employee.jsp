<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login</title>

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
    input[type="password"] {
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
    <h2>Login Here</h2>

<p style="color:red">${msg}</p>

    <form action="login-employee" method="post">
        <label>Enter Email :</label>
        <input type="text" placeholder="Enter Email" name="email"/>

        <label>Enter Password :</label>
        <input type="password" placeholder="Enter Password" name="password"/>

        <input type="submit" value="Login">
    </form>
</div>

</body>
</html>
