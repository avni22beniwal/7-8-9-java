<!DOCTYPE html>
<html>
<head>
    <title>User Login</title>
</head>
<body>
    <h1>Login</h1>
    <form action="LoginServlet" method="post">
        Username: <input type="text" name="username"><br><br>
        Password: <input type="password" name="password"><br><br>
        <input type="submit" value="Login">
    </form>
</body>
</html>
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        // Hardcoded credentials for demonstration
        if ("admin".equals(username) && "password".equals(password)) {
            out.println("<h1>Welcome, " + username + "!</h1>");
        } else {
            out.println("<h1>Invalid Credentials. Please try again.</h1>");
        }
    }
}
CREATE DATABASE nimbus_db;
USE nimbus_db;

CREATE TABLE Employee (
    EmpID INT PRIMARY KEY,
    Name VARCHAR(255),
    Salary DOUBLE
);

INSERT INTO Employee (EmpID, Name, Salary) VALUES
(101, 'Alice', 50000),
(102, 'Bob', 60000),
(103, 'Charlie', 75000);
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/EmployeeServlet")
public class EmployeeServlet extends HttpServlet {
    private static final String JDBC_URL = "jdbc:mysql://localhost:3306/nimbus_db";
    private static final String JDBC_USER = "root"; // Replace with your database username
    private static final String JDBC_PASSWORD = "root"; // Replace with your database password

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<h1>Employee Records</h1>");
        out.println("<form action='EmployeeServlet' method='get'>");
        out.println("Search by Employee ID: <input type='text' name='empId'>");
        out.println("<input type='submit' value='Search'>");
        out.println("</form><br>");

        String empIdParam = request.getParameter("empId");

        try (Connection conn = DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASSWORD)) {
            if (empIdParam != null && !empIdParam.isEmpty()) {
                // Search by Employee ID
                int empId = Integer.parseInt(empIdParam);
                String sql = "SELECT * FROM Employee WHERE EmpID = ?";
                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setInt(1, empId);
                    ResultSet rs = ps.executeQuery();
                    if (rs.next()) {
                        out.println("<h2>Employee Details:</h2>");
                        out.println("<table border='1'>");
                        out.println("<tr><th>ID</th><th>Name</th><th>Salary</th></tr>");
                        out.println("<tr><td>" + rs.getInt("EmpID") + "</td><td>" + rs.getString("Name") + "</td><td>" + rs.getDouble("Salary") + "</td></tr>");
                        out.println("</table>");
                    } else {
                        out.println("<p>No employee found with ID: " + empId + "</p>");
                    }
                }
            } else {
                // Display all employees
                String sql = "SELECT * FROM Employee";
                try (PreparedStatement ps = conn.prepareStatement(sql);
                     ResultSet rs = ps.executeQuery()) {
                    out.println("<h2>All Employees:</h2>");
                    out.println("<table border='1'>");
                    out.println("<tr><th>ID</th><th>Name</th><th>Salary</th></tr>");
                    while (rs.next()) {
                        out.println("<tr><td>" + rs.getInt("EmpID") + "</td><td>" + rs.getString("Name") + "</td><td>" + rs.getDouble("Salary") + "</td></tr>");
                    }
                    out.println("</table>");
                }
            }
        } catch (SQLException | NumberFormatException e) {
            out.println("<p>Error: " + e.getMessage() + "</p>");
        }
    }
}
USE nimbus_db;

CREATE TABLE Attendance (
    StudentID INT,
    AttendanceDate DATE,
    Status VARCHAR(10),
    PRIMARY KEY (StudentID, AttendanceDate)
);
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Student Attendance Portal</title>
</head>
<body>
    <h1>Mark Student Attendance</h1>
    <form action="AttendanceServlet" method="post">
        Student ID: <input type="text" name="studentId"><br><br>
        Date: <input type="date" name="attendanceDate"><br><br>
        Status:
        <input type="radio" name="status" value="Present" checked> Present
        <input type="radio" name="status" value="Absent"> Absent<br><br>
        <input type="submit" value="Submit Attendance">
    </form>

    <%
        String message = (String) request.getAttribute("message");
        if (message != null) {
            out.println("<p style='color: green;'>" + message + "</p>");
        }
        String error = (String) request.getAttribute("error");
        if (error != null) {
            out.println("<p style='color: red;'>" + error + "</p>");
        }
    %>
</body>
</html>
public class Course {
    private String name;

    public Course(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void displayCourseInfo() {
        System.out.println("Course Name: " + name);
    }
        }
public class Student {
    private String name;
    private Course course;

    public Student(String name, Course course) {
        this.name = name;
        this.course = course;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    public void displayStudentInfo() {
        System.out.println("Student Name: " + name);
        course.displayCourseInfo();
    }
}
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public Course courseBean() {
        return new Course("Computer Science");
    }

    @Bean
    public Student studentBean() {
        return new Student("Alice", courseBean()); // Injecting Course into Student
    }
}
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApp {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        Student student = context.getBean(Student.class);
        student.displayStudentInfo();
    }
}
import javax.persistence.*;

@Entity
@Table(name = "students")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name")
    private String name;

    @Column(name = "age")
    private int age;

    // Constructors, Getters, and Setters
    public Student() {}

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
}
<!DOCTYPE hibernate-configuration PUBLIC
        "-//Hibernate/Hibernate Configuration DTD 3.0//EN"
        "http://www.hibernate.org/dtd/hibernate-configuration-3.0.dtd">
<hibernate-configuration>
    <session-factory>
        <property name="hibernate.connection.driver_class">com.mysql.cj.jdbc.Driver</property>
        <property name="hibernate.connection.url">jdbc:mysql://localhost:3306/your_database_name</property>
        <property name="hibernate.connection.username">your_username</property>
        <property name="hibernate.connection.password">your_password</property>
        <property name="hibernate.dialect">org.hibernate.dialect.MySQL8Dialect</property>
        <property name="hibernate.hbm2ddl.auto">update</property>
        <property name="hibernate.show_sql">true</property>
        <mapping class="com.example.Student"/> <!-- Replace with your package -->
    </session-factory>
</hibernate-configuration>
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.List;

public class StudentDAO {

    private SessionFactory sessionFactory;

    public StudentDAO() {
        sessionFactory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
    }

    public void createStudent(Student student) {
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            session.save(student);
            session.getTransaction().commit();
        }
    }

    public Student readStudent(Long id) {
        try (Session session = sessionFactory.openSession()) {
            return session.get(Student.class, id);
        }
    }

    public List<Student> readAllStudents() {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery("from Student", Student.class).list();
        }
    }

    public void updateStudent(Student student) {
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            session.update(student);
            session.getTransaction().commit();
        }
    }

    public void deleteStudent(Long id) {
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            Student student = session.get(Student.class, id);
            if (student != null) {
                session.delete(student);
            }
            session.getTransaction().commit();
        }
    }

    public void close() {
        sessionFactory.close();
    }
}
// Account.java
import javax.persistence.*;

@Entity
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String accountNumber;
    private double balance;

    // Constructors, getters, setters
}

// Transaction.java
import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    private Account sourceAccount;
    @ManyToOne
    private Account targetAccount;
    private double amount;
    private LocalDateTime timestamp;

    // Constructors, getters, setters
}
















