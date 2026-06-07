<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Student Details</title>

    <style>
        .class1 {
            background-color: aqua;
            text-align: center;
            padding: 20px;
        }

        table {
            margin: auto;
            border-collapse: collapse;
        }

        th, td {
            border: 2px solid green;
            padding: 10px;
        }
    </style>
</head>
<body>

<div class="class1">
    <h1>Know Your Student Attendance</h1>
 
    <table>
        <tr>
            <th>Date</th>
            <th>Student Id</th>
            <th>Student Name</th>
            <th>Status</th>
         
        </tr>

        <c:forEach var="m" items="${attendanceList}">
            <tr>
                <td>${m.attendanceDateTime}</td>
                <td>${m.studentAttendanceId}</td>
                <td>${m.studentAttendanceName}</td>
                <td>${m.attendanceStatus}</td>					
                
            </tr>
        </c:forEach>
    </table>
</div>

</body>
</html>