<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>

<html lang="en">
<head>
<meta charset="UTF-8">
<title>Principal Dashboard</title>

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


<!-- ****************To display student and teacher id after submitting the forms**************  -->
<h3> student Id is : ${studentID}</h3>
<br>
<h3> Teacher Id is : ${teacherID}</h3>

<!--   *******************************************    -->








<div class="header">
<h1>Principal Dashboard</h1>
<form action="/logout" method="post">
    <button type="submit">Logout</button>
</form>
</div>

<div class="container">

<div class="sidebar">

<button onclick="openForm('knowStudentDetails')"> Know Student Details </button>
<button onclick="openForm('knowTeacherDetails')">Know Teacher Details </button>

<button onclick="openForm('addStudent')">Add Students</button>

<button onclick="openForm('removeStudent')">Remove Students</button>

<button onclick="openForm('updateStudent')">Update Student Details</button>

<button onclick="openForm('addTeacher')">Add Teachers</button>

<button onclick="openForm('removeTeacher')">Remove Teachers</button>

<button onclick="openForm('updateTeacher')">Update Teacher Details</button>

</div>




		<!-- know student details -->

<div class="form-box" id="knowStudentDetails">
<h2> Know Student Details</h2>


 <form action="principalKnowStudentDetails" method="post">
 
 <input type="number" name="studentId" placeholder="enter student id">
 
<button class="submit-btn">Submit</button>

 </form>

</div>




		<!-- know teacher details -->
		
		
<div class="form-box" id="knowTeacherDetails" >
<h2>Know Teacher Details</h2>

<form action="knowTeacherDetails" method="post">

<input type="number" name="teacherId" placeholder="enter teachers Id">

<button class="submit-btn"> Submit</button>


</form>

</div>
		
		
		

<!-- Add Student -->

<div class="form-box" id="addStudent">

<h2>Add Student</h2>

<form action="principalAddStudentForm" method="post">

<input type="text" name="principalAddStudent_Name" placeholder="Student Name">

<input type="number" name="principalAddStudent_Age" placeholder="Age">

<input type="number" name="principalAddStudent_Class" placeholder="Class">

<input type="text" name="principalAddStudent_ParentName" placeholder="Parent Name">

<input type="number" name="principalAddStudent_ParentNumber" placeholder="Parent Number">

<input type="date" name="principalAddStudent_DateOfBirth">


<button class="submit-btn">Submit</button>

</form>

</div>


<!-- Remove Student -->

<div class="form-box" id="removeStudent">

<h2>Remove Student</h2>

<form action="principalRemoveStudentForm" method="post">
<h3 style="color:green;" th:text="${message}"></h3>

<input type="number" name="studentId" placeholder="Student ID">

<button class="submit-btn">Submit</button>

</form>

</div>

<!-- Update Student -->

<div class="form-box" id="updateStudent">

<h2>Update Student Details</h2>

<form action="principalUpdateStudentForm" method="post">

<input type="number" name="studentId" placeholder="Student ID">

<input type="text" name="studentName" placeholder="New Student Name">

<input type="number" name="studentAge" placeholder="New Age">

<input type="number" name="studentClass" placeholder="New Class">

<input type="text" name="studentParentName" placeholder="New Parent Name">

<input type="number" name="studentParentNumber" placeholder="New Parent Number">

<input type="date" name="student_DateOfBirth">

<button class="submit-btn">Update</button>

</form>

</div>

<!-- Add Teacher -->

<div class="form-box" id="addTeacher">

<h2>Add Teacher</h2>

<form action="principalAddTeachersForm" method="post">

<input type="text" name="teacherName" placeholder="Teacher Name">

<input type="text" name="teacherSubject" placeholder="Subject">

<input type="number" name="teacherPassword" placeholder="password" required>        <!-- number -->

<input type="number" name="teacherMobilNumber" placeholder="mobile" required>

<input type="date" name="teacherDob">

<button class="submit-btn">Submit</button>

</form>

</div>

<!-- Remove Teacher -->

<div class="form-box" id="removeTeacher">

<h2>Remove Teacher</h2>

<form action="principalRemoveTeacherForm" method="post">

<input type="number" name="teacherId" placeholder="Teacher ID">

<button class="submit-btn">Submit</button>

</form>

</div>

<!-- Update Teacher -->

<div class="form-box" id="updateTeacher">

<h2>Update Teacher Details</h2>

<form action="principalUpdateTeacherForm" method="post">
<input type="number" name="teacherId" placeholder="teacher Id">

<input type="text" name="teacherName" placeholder="Teacher Name">

<input type="text" name="teacherSubject" placeholder="Subject">

<input type="number" name="teacherMobil" placeholder="mobile">

<input type="date" name="teacherDob">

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

}


</script>

<!--   this is for  ✅ POPUP -->
<div id="popup" style="
    position:fixed;
    top:20px;
    right:50px;
    background:#2ecc71;
    color:white;
    padding:30px 40px;
    border-radius:10px;
    display:none;
    box-shadow:0 4px 10px rgba(0,0,0,0.2);
    font-family:Arial;
">
    <span id="popupMsg"></span>
</div>


<script>

// ✅ Single function (removed duplicate)
function openForm(id){
    var forms = document.querySelectorAll(".form-box");

    forms.forEach(function(form){
        form.style.display = "none";
    });

    document.getElementById(id).style.display = "block";
}


// ✅ ONE window.onload (handles everything)
window.onload = function () {

    // 🔹 Popup logic
    const popup = document.getElementById("popup");
    const popupMsg = document.getElementById("popupMsg");

    //----Student Added Successfully---
    var success = "${success}";
    var studentId = "${studentID}";

    if (success === "submitted") {
        popupMsg.innerText = "Student added successfully! student ID: " + studentId;
        popup.style.display = "block";

        setTimeout(function () {
            popup.style.display = "none";
        }, 6000);
    }
    
    
    //----Teacher Added successfully-----
    var teacherStatus = "${teacherStatus}";
var teacherId = "${teacherID}";

if (teacherStatus === "submitted") {
    popupMsg.innerText = "Teacher added successfully! Teacher ID: " + teacherId;
    popup.style.display = "block";

    setTimeout(function () {
        popup.style.display = "none";
    }, 6000);
}
    
    
//---- Student Removed successfully-----
var  removeStudentForm= "${removeStudentForm}";
var studentId = "${studentID}";

if (removeStudentForm === "submitted") {
popupMsg.innerText = "Student removed successfully! Student ID: " + studentId;
popup.style.display = "block";

setTimeout(function () {
    popup.style.display = "none";
}, 6000);
}

    
  //---------Student Updated Successfully-----
  var updateStudentForm="${updateStudentForm}";
  var studentId="${studentID}";
  
  if(updateStudentForm==="submitted")
	  {
	  popupMsg.innerText="Student details updated successfully! StudentID:"+studentId;
	  popup.style.display = "block";
	  setTimeout(function () {
		    popup.style.display = "none";
		}, 6000);
	  }
    
    
//---------Teacher Removed Successfully-----
  var removeTeacherForm="${removeTeacherForm}";
  var teacherId="${teacherID}";
  
  if(removeTeacherForm==="submitted")
	  {
	  popupMsg.innerText="Teacher removed successfully! TeacherID:"+teacherId;
	  popup.style.display = "block";
	  setTimeout(function () {
		    popup.style.display = "none";
		}, 6000);
	  }
  
  updateTeacherForm
  
  
  
//---------Teacher Updated Successfully-----
  var updateTeacherForm="${updateTeacherForm}";
  var teacherId="${teacherID}";
  
  if(updateTeacherForm==="submitted")
	  { 
	  popupMsg.innerText="Teacher Details updated successfully! TeacherID:"+teacherId;
	  popup.style.display = "block";
	  setTimeout(function () {
		    popup.style.display = "none";
		}, 6000);
	  }
  

  
  //----details failed---
  
  var detailsNotFound="${detailsNotFound}";  
  if(detailsNotFound==="submitted")
	  { 
	  popupMsg.innerText="Details Not Exist";
	  popup.style.display = "block";
	  setTimeout(function () {
		    popup.style.display = "none";
		}, 6000);
	  }
  
  
  
  

    // 🔹 Reopen remove form if message exists
    var message = document.querySelector("h3");

    if (message && message.innerText.trim() !== "") {
        openForm("removeStudent");
    }
};

</script>



<!--  above is  for  ✅ POPUP -->










</body>
</html>
    