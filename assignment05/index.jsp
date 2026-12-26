<!DOCTYPE html>
<html>
<head>
    <title>Complaint Form</title>
</head>
<body>

<h2>Submit Complaint</h2>

<form action="mpjass05" method="post">
    Complaint ID: <input type="text" name="id"><br><br>
    Category: <input type="text" name="category"><br><br>
    Description: <input type="text" name="description"><br><br>
    Status: <input type="text" name="status"><br><br>
    
    <input type="submit" value="Submit">
</form>

<br>

<h2>Check Status</h2>
<form action="mpjass05" method="get">
    Complaint ID: <input type="text" name="searchId">
    <input type="submit" value="Check">
</form>

</body>
</html>