 Location: Java Resources/src/com/studentcrud/DBConnection.java
   
package com.studentcrud;

import java.sql.*;

public class DBConnection {

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("JDBC driver not found", e);
        }

        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/bookdb3",
            "root",
            "root123"
        );
    }
}

Database: 
mysql -u root -p root123

CREATE DATABASE bookdb3;
USE bookdb3;
CREATE TABLE students (
roll_no INT PRIMARY KEY,
name VARCHAR(50),
email VARCHAR(100),
age INT
);




<%@ page import="java.sql.*,java.util.*" %>
<%@ page import="com.studentcrud.DBConnection" %>

<%
String message = "";
List<String[]> students = new ArrayList<>();

try (Connection c = DBConnection.getConnection()) {

    String action = request.getParameter("action");

    if (action != null) {

        int r = Integer.parseInt(request.getParameter("roll"));

        if ("add".equals(action)) {
            String sql = "INSERT INTO students VALUES(?,?,?,?)";

            try (PreparedStatement p = c.prepareStatement(sql)) {
                p.setInt(1, r);
                p.setString(2, request.getParameter("name"));
                p.setString(3, request.getParameter("email"));
                p.setInt(4, Integer.parseInt(request.getParameter("age")));

                int n = p.executeUpdate();
                message = n > 0 ? "Student added successfully." : "Not added.";
            }
        }

        else if ("update".equals(action)) {
            String sql = "UPDATE students SET name=?, email=?, age=? WHERE roll_no=?";

            try (PreparedStatement p = c.prepareStatement(sql)) {
                p.setString(1, request.getParameter("name"));
                p.setString(2, request.getParameter("email"));
                p.setInt(3, Integer.parseInt(request.getParameter("age")));
                p.setInt(4, r);

                int n = p.executeUpdate();
                message = n > 0 ? "Student updated successfully." : "Student not found.";
            }
        }

        else if ("delete".equals(action)) {
            String sql = "DELETE FROM students WHERE roll_no=?";

            try (PreparedStatement p = c.prepareStatement(sql)) {
                p.setInt(1, r);

                int n = p.executeUpdate();
                message = n > 0 ? "Student deleted successfully." : "Student not found.";
            }
        }
    }

    try (Statement s = c.createStatement();
         ResultSet rs = s.executeQuery("SELECT * FROM students")) {

        while (rs.next()) {
            students.add(new String[] {
                rs.getString("roll_no"),
                rs.getString("name"),
                rs.getString("email"),
                rs.getString("age")
            });
        }
    }

} catch (Exception e) {
    message = "Error: " + e.getMessage();
}
%>

<html>
<body>

<h2>Student CRUD</h2>

<p><%= message %></p>

<h3>Student Details</h3>

<form method="post">
    Roll No: <input type="number" name="roll" required><br><br>
    Name: <input type="text" name="name"><br><br>
    Email: <input type="email" name="email"><br><br>
    Age: <input type="number" name="age"><br><br>

    <button name="action" value="add">Add</button>
    <button name="action" value="update">Update</button>
    <button name="action" value="delete">Delete</button>
</form>

<hr>

<h3>Student Records</h3>

<%
if (students.isEmpty()) {
    out.println("No student records found.");
}

for (String[] st : students) {
%>

Roll No: <%= st[0] %><br>
Name: <%= st[1] %><br>
Email: <%= st[2] %><br>
Age: <%= st[3] %><br>

<hr>

<%
}
%>

</body>
</html>
