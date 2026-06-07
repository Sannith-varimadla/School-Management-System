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
    <h1>Know Your Student Details</h1>

    <!-- Student Info -->
    <table>
        <tr>
            <th>Student Name :</th>
            <td>${stuName}</td>
        </tr>
        <tr>
            <th>Student Id :</th>
            <td>${stuId}</td>
        </tr>
        <tr>
            <th>Student Class :</th>
            <td>${stuClass}</td>
        </tr>
        <tr>
            <th>Parent Name :</th>
            <td>${stuParentName}</td>
        </tr>
        <tr>
            <th>Mobile :</th>
            <td>${stuMobil}</td>
        </tr>
        <tr>
            <th>Student DOB :</th>
            <td>${stuAge}</td>
        </tr>
        <tr>
            <th>Exam Name :</th>
            <td>${examName}</td>
        </tr>
    </table>

    <br><br>
    
     
    

    <!-- Marks Table (All Assessments) -->
    <h2>Marks of All Assessments</h2>
    <table>
        <tr>
            <th>Assessment</th>
            <th>Telugu</th>
            <th>Hindi</th>
            <th>English</th>
            <th>Maths</th>
            <th>Science</th>
            <th>Social</th>
            <th>Biology</th>
        </tr>

        <c:forEach var="m" items="${marksList}">
            <tr>
            	
                <td>${m.assessmentName}</td>
                <td>${m.telugu}</td>
                <td>${m.hindi}</td>
                <td>${m.english}</td>
                <td>${m.maths}</td>
                <td>${m.science}</td>
                <td>${m.social}</td>
                <td>${m.biology}</td>
            </tr>
        </c:forEach>
    </table>
</div>

</body>
</html>