
<%@ page import="com.student.dao.StudentDAO,java.util.*" %>

<%
StudentDAO dao = new StudentDAO();
String message = "";
String action = request.getParameter("action");

try {
    if (action != null) {
        int roll = Integer.parseInt(request.getParameter("roll_no"));

        if ("add".equals(action)) {
            int n = dao.addStudent(roll,
                request.getParameter("name"),
                request.getParameter("email"),
                Integer.parseInt(request.getParameter("age")));

            message = n > 0 ? "Student added successfully." : "Not added.";
        }

        else if ("update".equals(action)) {
            int n = dao.updateStudent(roll,
                request.getParameter("name"),
                request.getParameter("email"),
                Integer.parseInt(request.getParameter("age")));

            message = n > 0 ? "Student updated successfully."
                            : "Student not found.";
        }

        else if ("delete".equals(action)) {
            int n = dao.deleteStudent(roll);
            message = n > 0 ? "Student deleted successfully."
                            : "Student not found.";
        }
    }
} catch (Exception e) {
    message = "Error: " + e.getMessage();
}

List<String[]> records = new ArrayList<>();

try {
    records = dao.getAllStudents();
} catch (Exception e) {
    if (message.isEmpty())
        message = "Error: " + e.getMessage();
}
%>

<html>
<head>
    <title>Student CRUD</title>
</head>
<body>

<h2>Student CRUD</h2>

<h3><%= message %></h3>

<form method="post">

    Roll No: <input type="number" name="roll_no"><br><br>
    Name: <input type="text" name="name"><br><br>
    Email: <input type="email" name="email"><br><br>
    Age: <input type="number" name="age"><br><br>

    <button type="submit" name="action" value="add">Add</button>
    <button type="submit" name="action" value="update">Update</button>
    <button type="submit" name="action" value="delete">Delete</button>

</form>

<h3>Student Records</h3>

<%
for (String[] s : records) {
%>
    Roll No: <%= s[0] %><br>
    Name: <%= s[1] %><br>
    Email: <%= s[2] %><br>
    Age: <%= s[3] %><br>
    <hr>
<%
}
%>


</table>

</body>
</html>
