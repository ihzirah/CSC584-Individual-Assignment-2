<%@page import="java.util.ArrayList"%>
<%@page import="com.personalprofile.ProfileBean"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <title>View All Profiles</title>
    <link rel="stylesheet" href="style.css">
</head>

<body>

    <div class="container">

        <h1>Student Profiles</h1>

        <h2>Search Profile</h2>

        <form action="ProfileServlet" method="get">

            <label>Student ID:</label><br>
            <input type="text" name="studentID"
                   value="<%= request.getParameter("studentID") == null ? "" : request.getParameter("studentID") %>">
            <br><br>

            <label>Name:</label><br>
            <input type="text" name="name"
                   value="<%= request.getParameter("name") == null ? "" : request.getParameter("name") %>">
            <br><br>

            <input type="submit" value="Search">

            <a href="ProfileServlet">Clear Search</a>

        </form>

        <h2>All Saved Profiles</h2>

        <%
            ArrayList<ProfileBean> profiles =
                    (ArrayList<ProfileBean>) request.getAttribute("profiles");

            if (profiles != null && !profiles.isEmpty()) {
                for (ProfileBean profile : profiles) {
        %>

        <p><b>Student ID:</b> <%= profile.getStudentID() %></p>
        <p><b>Name:</b> <%= profile.getName() %></p>
        <p><b>Programme:</b> <%= profile.getProgramme() %></p>
        <p><b>Email:</b> <%= profile.getEmail() %></p>
        <p><b>Hobbies:</b> <%= profile.getHobbies() %></p>
        <p><b>Introduction:</b> <%= profile.getIntroduction() %></p>

        <hr>

        <%
                }
            } else {
        %>

        <p>No profiles found.</p>

        <%
            }
        %>

        <br>
        <a href="index.html">Back to Profile Form</a>

    </div>

</body>
</html>
