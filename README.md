 # CSC584 Individual Assignment 2

## Personal Profile Management System

### Student Information

- Student Name: Iman Hazirah Binti Shahran
- Student ID: 2025396633

### Project Description

Personal Profile Management System is a web application developed for the CSC584 Enterprise Programming course. The system allows users to submit their personal information through an HTML form and store the information in a database.

The application uses Java Servlet to process form submissions, JavaBean to manage profile information, and JDBC to connect to the Java Derby database. JSP pages are used to display individual profile information and all saved profile records.

The system also provides a search function that allows users to find profiles using Student ID or Name.

### Technologies Used

- HTML5
- CSS3
- Java Servlet
- JavaServer Pages (JSP)
- JavaBean
- JDBC
- Java Derby Database
- Java Development Kit (JDK) 8
- Java EE 7 Web
- NetBeans IDE 8.2
- GlassFish Server 4.1.1

### Application Features

- Personal profile form with six fields: Full Name, Student ID, Programme, Email Address, Hobbies, and Short Self-Introduction.
- Form submission using the HTTP POST method.
- Java Servlet processes the submitted information.
- JavaBean stores and manages profile information.
- JDBC connects the application to the database.
- Profile information is inserted into the Profile table.
- Individual profile information is displayed using `profile.jsp`.
- All saved profile records are displayed using `viewProfiles.jsp`.
- Search profiles by Student ID.
- Search profiles by Name.
- Prevents users from registering the same Student ID more than once.
- CSS styling is applied to provide a consistent user interface.

### Database Information

**Database Name:** StudentProfilesDB

**Table Name:** Profile

| Field | Data Type |
|---|---|
| studentID | VARCHAR(20) |
| name | VARCHAR(100) |
| programme | VARCHAR(100) |
| email | VARCHAR(100) |
| hobbies | VARCHAR(255) |
| introduction | VARCHAR(500) |

The database connection uses JDBC with Java Derby Database.

### Project Structure

The main files used in this project are:

- `web/index.html` - Contains the personal profile form.
- `web/profile.jsp` - Displays the submitted profile information.
- `web/viewProfiles.jsp` - Displays all profile records and provides the search form.
- `web/style.css` - Contains the CSS styling for the application.
- `src/java/com/personalprofile/ProfileBean.java` - Stores profile information using private attributes, getters, and setters.
- `src/java/com/personalprofile/ProfileServlet.java` - Processes form submissions, inserts profile information, checks existing Student IDs, and retrieves profile records.
- `database.sql` - Contains the SQL statement to create the Profile table.
- `screenshots/` - Contains screenshots of the application.

### How to Run the Application

1. Install JDK 8 and NetBeans IDE 8.2.
2. Add and configure GlassFish Server 4.1.1 in NetBeans.
3. Create the Java Derby database named `StudentProfilesDB`.
4. Open NetBeans and select **File > Open Project**.
5. Choose the `PersonalProfile` project folder.
6. Make sure GlassFish Server 4.1.1 is selected as the project server.
7. Ensure that the Profile table has been created using the provided `database.sql` file.
8. Right-click the project and select **Clean and Build**.
9. After a successful build, right-click the project and select **Run**.
10. If the browser does not open automatically, enter:

    `http://localhost:8080/PersonalProfile/`

11. Fill in the personal profile form and click **Generate My Profile**.
12. To view all saved profiles, open:

    `http://localhost:8080/PersonalProfile/ProfileServlet`

13. Use the search fields to find profiles by Student ID or Name.

### Screenshots

The `screenshots` folder contains:

- `profile-form.png` - Shows the empty personal profile form.
- `filled-form.png` - Shows the completed profile form.
- `profile-output.png` - Shows the submitted profile information.
- `view-all-profiles.png` - Shows all saved student profiles.
- `search-results.png` - Shows the search results.

### Notes

- The application uses Java Derby Database to store profile information.
- JDBC is used to connect the Java Servlet to the database.
- The system follows the Model-View-Controller (MVC) concept.
- ProfileBean acts as the Model.
- JSP pages act as the View.
- ProfileServlet acts as the Controller.
- The project was developed using NetBeans IDE 8.2 and GlassFish Server 4.1.1.
