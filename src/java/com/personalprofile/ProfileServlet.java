 package com.personalprofile;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "ProfileServlet", urlPatterns = {"/ProfileServlet"})
public class ProfileServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String name = request.getParameter("name");
        String studentID = request.getParameter("studentID");
        String programme = request.getParameter("programme");
        String email = request.getParameter("email");
        String hobbies = request.getParameter("hobbies");
        String introduction = request.getParameter("introduction");

        try {
            Connection conn = DriverManager.getConnection(
                    "jdbc:derby://localhost:1527/StudentProfilesDB", "app", "app123");

            PreparedStatement check = conn.prepareStatement(
                    "SELECT * FROM Profile WHERE studentID = ?");
            check.setString(1, studentID);

            ResultSet rs = check.executeQuery();

            if (rs.next()) {
                response.getWriter().println("Student ID already exists!");
                conn.close();
                return;
            }

            PreparedStatement ps = conn.prepareStatement(
                    "INSERT INTO Profile VALUES (?, ?, ?, ?, ?, ?)");

            ps.setString(1, studentID);
            ps.setString(2, name);
            ps.setString(3, programme);
            ps.setString(4, email);
            ps.setString(5, hobbies);
            ps.setString(6, introduction);

            ps.executeUpdate();

            conn.close();

            request.setAttribute("name", name);
            request.setAttribute("studentID", studentID);
            request.setAttribute("programme", programme);
            request.setAttribute("email", email);
            request.setAttribute("hobbies", hobbies);
            request.setAttribute("introduction", introduction);

            RequestDispatcher dispatcher = request.getRequestDispatcher("profile.jsp");
            dispatcher.forward(request, response);

        } catch (Exception e) {
            response.getWriter().println(e.getMessage());
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String studentID = request.getParameter("studentID");
        String name = request.getParameter("name");

        ArrayList<ProfileBean> profiles = new ArrayList<ProfileBean>();

        try {
            Connection conn = DriverManager.getConnection(
                    "jdbc:derby://localhost:1527/StudentProfilesDB", "app", "app123");

            PreparedStatement ps;

            if ((studentID == null || studentID.isEmpty())
                    && (name == null || name.isEmpty())) {

                ps = conn.prepareStatement("SELECT * FROM Profile");

            } else if (studentID != null && !studentID.isEmpty()
                    && (name == null || name.isEmpty())) {

                ps = conn.prepareStatement(
                        "SELECT * FROM Profile WHERE studentID LIKE ?");
                ps.setString(1, "%" + studentID + "%");

            } else if ((studentID == null || studentID.isEmpty())
                    && name != null && !name.isEmpty()) {

                ps = conn.prepareStatement(
                        "SELECT * FROM Profile WHERE name LIKE ?");
                ps.setString(1, "%" + name + "%");

            } else {

                ps = conn.prepareStatement(
                        "SELECT * FROM Profile WHERE studentID LIKE ? AND name LIKE ?");
                ps.setString(1, "%" + studentID + "%");
                ps.setString(2, "%" + name + "%");
            }

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                ProfileBean profile = new ProfileBean();

                profile.setStudentID(rs.getString("studentID"));
                profile.setName(rs.getString("name"));
                profile.setProgramme(rs.getString("programme"));
                profile.setEmail(rs.getString("email"));
                profile.setHobbies(rs.getString("hobbies"));
                profile.setIntroduction(rs.getString("introduction"));

                profiles.add(profile);
            }

            conn.close();

            request.setAttribute("profiles", profiles);

            RequestDispatcher dispatcher = request.getRequestDispatcher("viewProfiles.jsp");
            dispatcher.forward(request, response);

        } catch (Exception e) {
            response.getWriter().println(e.getMessage());
        }
    }
}
