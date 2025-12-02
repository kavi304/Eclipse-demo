<html>
<body>

    <h2>Login Form</h2>
    <form action="HelloServlet" method="get"> 
        <!-- You can change method="get" to method="post" if using doPost() -->
        
        <label>Username:</label>
        <input type="text" name="username" required><br><br>

        <label>Password:</label>
        <input type="password" name="password" required><br><br>

        <input type="submit" value="Login">
    </form>

</body>
</html>
