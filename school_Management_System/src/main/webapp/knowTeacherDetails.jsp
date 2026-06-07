<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>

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
		<h1>KNOW TEACHER DETAILS</h1>
		<a href="knowTeacherDetailsToHome">BACK</a>

<table>
		<tr>
			<th>Teacher Name :</th>
			<td>${teachersName}</td>
		</tr>
		
		<tr>
			<th>Teachers Id : </th>
			<td>${teachersId}</td>
		</tr>
		
		<tr>
			<th>Teachers DOB : </th>
			<td>${teachersDob}</td>
		</tr>
		
		<tr>
			<th>Teachers Subject : </th>
			<td> ${teachersSubject} </td>
		</tr>
		
		<tr>
				<th>Teacher Mobile : </th>
				<td>${teacherMobile }  </td>
		</tr>

</table>
</div>
</body>
</html>