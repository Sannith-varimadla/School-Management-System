<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>

<html lang="en">
<head>
<meta charset="UTF-8">
<title>Teacher Dashboard</title>

<style>

body{
margin:0;
font-family:Arial;
background:#eef1f5;
}

.header{
text-align:center;
background:white;
padding:25px;
box-shadow:0 2px 5px rgba(0,0,0,0.1);
}

.container{
display:flex;
width:1000px;
margin:40px auto;
gap:30px;
}

.sidebar{
width:220px;
display:flex;
flex-direction:column;
gap:15px;
}

.sidebar button{
padding:15px;
border:none;
background:#cfd6de;
font-weight:bold;
border-radius:8px;
cursor:pointer;
font-size:16px;
}

.sidebar button:hover{
background:#b7c0c9;
}

.form-box{
flex:1;
background:white;
padding:35px;
border-radius:12px;
box-shadow:0 3px 10px rgba(0,0,0,0.1);
display:none;
}

.form-box h2{
text-align:center;
margin-bottom:25px;
}

input{
width:100%;
padding:12px;
margin-bottom:18px;
border-radius:6px;
border:1px solid #ccc;
background:#dfe5ec;
}

.submit-btn{
width:100%;
padding:14px;
background:#2f4054;
border:none;
color:white;
font-size:17px;
border-radius:6px;
cursor:pointer;
}

.submit-btn:hover{
background:#1e2c3a;
}

</style>

</head>

<body>










<div class="header">
<h1>Teacher Dashboard</h1>
<form action="/logout" method="post">
    <button type="submit">Logout</button>
</form>
</div>

<div class="container">

<div class="sidebar">

<button onclick="openForm('knowStudentDetails')"> Know Student Details </button>
<button onclick="openForm('addStudentMarks')">Allocate Students Marks</button>
<button onclick="openForm('removeTeacher')">Mark Attendance</button>
<button onclick="openForm('knowAttendance')">Know Attendance </button>


</div>




		<!-- know student details -->

<div class="form-box" id="knowStudentDetails">
<h2> Know Student Details</h2>


 <form action="teacherKnowStudentDetails" method="post">
 
 <input type="number" name="studentId" placeholder="enter student id" required>
 
<button class="submit-btn">Submit</button>

 </form>

</div>




		
		
		

<!-- Allocate Student marks-->

<div class="form-box" id="addStudentMarks">

<h2>Enter Student Marks</h2>

<form action="TeacherenterStudentMarks" method="post">

<input type="text" name="teacherAddMarks_Name" placeholder="Student Name">

<input type="number" name="teacherAddMarks_Class" placeholder="Class">

<input type="number" name="teacherAddMarks_Id" placeholder="Id" required>

<input type="number" name="teacherAddMarks_Marks" placeholder="Marks">

<input type="text" name="studentExameName" placeholder="enter Type of exam">

<button class="submit-btn">Submit</button>

</form>

</div>



<!-- Mark attendance -->

<div class="form-box" id="removeTeacher">

<h2>Mark Attendance</h2>

<form action="teacherAddAttendance" method="post">

<input type="number" name="studentId" placeholder="Student ID" required>

<input type="date" name="attendanceDate" placeholder="attendance date" required>

<!--get entered value into be using "status"-->

<label>Attendance:</label>
<select name="status" required>
    <option value="">--Select--</option>
    <option value="Present">Present</option>
    <option value="Absent">Absent</option>
</select>

<button class="submit-btn">Submit</button>

</form>

</div>





		<!-- know student Attendance -->

<div class="form-box" id="knowAttendance">
<h2> Know Student Attendance</h2>


 <form action="teacherKnowStudentAttendance" method="post">
 
 <input type="number" name="studentId" placeholder="enter student id" required>
 
<button class="submit-btn">Submit</button>

 </form>

</div>

</div>







<script>

function openForm(id){

var forms=document.querySelectorAll(".form-box");

forms.forEach(function(form){

form.style.display="none";

});

document.getElementById(id).style.display="block";

}





/* reopen remove form if message exists */

window.onload=function(){

var message=document.querySelector("h3");

if(message && message.innerText.trim()!=="")
{
openForm("removeStudent");
}

















//----details failed---
   const popup = document.getElementById("popup");
    const popupMsg = document.getElementById("popupMsg");


var detailsNotFound="${detailsNotFound}";  
if(detailsNotFound==="submitted")
	  { 
	  popupMsg.innerText="Details Not Exist";
	  popup.style.display = "block";
	  setTimeout(function () {
		    popup.style.display = "none";
		}, 6000);
	  }




//----Teacher Allocate Attendance Successful---
var marksSubmitSuccessful="${marksSubmitSuccessful}" || "";
var teacherStudentAttendance="${teacherStudentAttendance}" || "";  
if(teacherStudentAttendance==="submitted" || marksSubmitSuccessful==="submitted")
	  { 
	  popupMsg.innerText="Submit Successfull";
	  popup.style.display = "block";
	  setTimeout(function () {
		    popup.style.display = "none";
		}, 6000);
	  }






}


</script>

<!--   this is for  ✅ POPUP -->
<div id="popup" style="
    position:fixed;
    top:20px;
    right:50px;
    background:#2ecc71;
    color:red;
    padding:20px 30px;
    border-radius:9px;
    display:none;
    box-shadow:0 4px 10px rgba(0,0,0,0.2);
    font-family:Arial;
">
    <span id="popupMsg"></span>
</div>


</body>
</html>
    