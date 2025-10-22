<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Pipeline Test App</title>
</head>
<body>
    <div style="text-align: center; padding: 50px;">
        <h1>Application Deployed Successfully!</h1>
        <h2>This WAR file was built by Jenkins Maven and deployed to Tomcat.</h2>
        <p>Current Time on Server: <%= new java.util.Date() %></p>
        <p>Try accessing the servlet: <a href="hello">/hello</a></p>
    </div>
</body>
</html>
