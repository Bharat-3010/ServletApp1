<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Welcome</title>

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

    .card {
        background: #fff;
        padding: 30px 50px;
        width: 350px;
        text-align: center;
        border-radius: 10px;
        box-shadow: 0px 5px 15px rgba(0,0,0,0.2);
    }

    h2 {
        color: #333;
        margin-bottom: 10px;
        font-size: 24px;
    }

    p {
        color: #555;
        font-size: 18px;
    }

</style>
</head>

<body>

<div class="card">
    <h2>Welcome, ${email}</h2>
    <p>You have successfully logged in.</p>
</div>

</body>
</html>
