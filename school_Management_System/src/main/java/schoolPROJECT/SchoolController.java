package schoolPROJECT;
import org.springframework.ui.Model;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MulticastSocket;
import java.net.URL;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.aspectj.lang.annotation.After;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import io.jsonwebtoken.Claims;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.transaction.Transactional;

 @Controller 
//@RestController
public class SchoolController {

     @Autowired
     private StringRedisTemplate redisTemplate;
	
     @Autowired
     private RedisService redisService;
			 
	 @Autowired
	 JWTtokenGenerationClass jwtTokenGenerationClass;
	 
	 @Autowired
	 RepositoryTokensInterface repositoryTokensObject;
	 
	@Autowired
	RepositoryClass repositoryClassObject;
	
	@Autowired
	RepositoryTeachersInterface teachersRepositoryClassObject;
	
	@Autowired
	RepositoryMarksInterface repositoryMarksInterface;
	
	
	@Autowired
	RepositoryStudentAttendanceInterface repositoryStudentAttendanceInterface;
	
	@GetMapping("/sunnySchool")
	public String service(HttpServletRequest req)
	{
		return "schoolPROJECT_mainPAge.html";
	}
	
	
	
	//=======================LOGOUT =======================================
	
	@Transactional          //annotaion is needed to do update ,delete operations
	@PostMapping("/logout")
	public String logout(HttpSession session) {

	    String username = (String) session.getAttribute("username");
	    String teacherLoginName=(String)session.getAttribute("recentTeacherLogin");
	    String studentLoginName=(String)session.getAttribute("recentStudentLogin");

	    if (username != null  ) {
	        repositoryTokensObject.deleteByTokenUserName(username);
	    }
	    if(teacherLoginName !=null)
	    {
	    	redisService.deleteToken("teacher:"+teacherLoginName);
			redisTemplate.delete("teacher:"+studentLoginName); 

	    
	    }
	    if(studentLoginName!=null)
	    {	    	
	    	redisService.deleteToken("student:"+studentLoginName);			
			redisTemplate.delete("student:"+studentLoginName); 

	    }

	    session.invalidate();
	    return "redirect:/schoolPROJECT_mainPAge.html";	
	    }
	
	
	//====================================================================
	
	//======================================principal section===================================================================
	
	
	
	@PostMapping("/principalLogin")
	public String principalValidation(
	        @RequestParam("principalName") String principalName,
	        @RequestParam("principalPassword") int principalPassword,							//1-get entered credientials
	        HttpSession session) {																//2-validate that credientials
																								//3-if correct-->get tokens on that name from database--if exist=validate that token--if yes--allow access
																									//	if Not|-->stay on same page		|->if not delet token
	    try {

	        // ✅ Step 1: Validate credentials
	        if (principalName.equals("admin") && principalPassword == 1234) {

	            // ✅ Step 2: Get existing tokens
	            List<TokensEntityClass> existing =
	                    repositoryTokensObject.findBytokenUserName(principalName);

	            boolean validTokenExists = false;

	            // ✅ Step 3: Check token validity (IMPORTANT FIX)
	            for (TokensEntityClass t : existing) 
	            {
	                try {
	                    jwtTokenGenerationClass.validateToken(t.getAllTokens());			//validate the token by getting it from database ,tokens entity class
	                    validTokenExists = true; // still valid
	                    break;

	                } catch (Exception e) {
	                    // ❌ token expired → delete from DB...if token is not valid then delet
	                    repositoryTokensObject.delete(t);
	                    System.out.println("Expired token removed");
	                }
	            }

	            // ✅ Step 4: If valid token exists → block login
	            if (!validTokenExists) {

	                // ✅ Step 5: Generate token
	                String token = jwtTokenGenerationClass.generateToken(principalName, "principal");

	                // ✅ Step 6: Store username in session
	                session.setAttribute("username", principalName);

	                // ✅ Step 7: Validate new token
	                Claims claims = jwtTokenGenerationClass.validateToken(token);
	                String tokenUsername = claims.getSubject();

	                if (principalName.equals(tokenUsername)) {

	                    // ✅ Step 8: Save token (REAL-TIME SAFE)
	                    TokensEntityClass tokenObj = new TokensEntityClass();
	                    tokenObj.setTokenUserName(tokenUsername);
	                    tokenObj.setAllTokens(token);

	                    try {
	                        repositoryTokensObject.save(tokenObj);

	                        // ✅ Step 9: Store token in session
	                        session.setAttribute("token", token);

	                        System.out.println("Login successful");

	                        return "principalDashboard.jsp";

	                    } catch (Exception e) {
	                        // 🔥 handles parallel login
	                        System.out.println("User already logged in (DB blocked)");
	                        return "redirect:/schoolPROJECT_mainPAge.html";
	                    }

	                } else {
	                    return "redirect:/schoolPROJECT_mainPAge.html";
	                }

	            } else {
	                System.out.println("Already logged in - blocked");
	                return "redirect:/schoolPROJECT_mainPAge.html?loginFail=submitted";
	            }

	        } else {
                return "redirect:/schoolPROJECT_mainPAge.html?loginFail=submitted";
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
            return "redirect:/schoolPROJECT_mainPAge.html?loginFail=submitted";
	    }
	}
	
	
	
	

		//<-------ADD STUDENTS----------------->
	
	@PostMapping("/principalAddStudentForm")
	public String addStudentForm(@RequestParam("principalAddStudent_Name") String stuName,
								@RequestParam("principalAddStudent_Age")  int stuAge,
								@RequestParam("principalAddStudent_Class") int stuClass,
								@RequestParam("principalAddStudent_ParentName") String stuParentName,
								@RequestParam("principalAddStudent_ParentNumber") long stuParentNumber,
								@RequestParam("principalAddStudent_DateOfBirth") String dob,
								HttpServletRequest request
			)
	{
		
		StudentDetailsEntityClass studentDetails=new StudentDetailsEntityClass(stuName,stuAge,stuClass,stuParentName,stuParentNumber,dob);
		repositoryClassObject.save(studentDetails);				//@@@@@@@@@@@@@@@@@to add students data @@@@@@@@@@@@@@@@@@@
		
		
		//============print student id after submitting the add student form==============
		
		int stuID=studentDetails.getId();
			
		request.setAttribute("studentID",stuID);
		//==================================================
		
		//this is for popup message--
		request.setAttribute("success", "submitted");
	    request.setAttribute("studentID", stuID);
		return "principalDashboard.jsp";
	}
	
	//<-------REMOVE STUDENTS----------------->

	
	@PostMapping("/principalRemoveStudentForm")
	public String removeStudentForm(@RequestParam("studentId") int stuId,
										HttpServletRequest request
	                               )
	{
		
		
		if (repositoryClassObject.existsById(stuId)) 
		{
		    repositoryClassObject.deleteById(stuId);	//@@@@@@@@@@@@@@@@@@@@@@ to detlete students@@@@@@@@@@@@@@@
		    
		    request.setAttribute("removeStudentForm", "submitted");
		    request.setAttribute("studentID", stuId);
		    return "principalDashboard.jsp";
		} else
	    {
	    	//if details not found,this is for popup
	    	 request.setAttribute("detailsNotFound", "submitted");
	        return "principalDashboard.jsp";

	    }
	    
	   			//for popup message

	}
	
	//<-------UPDATE STUDENTS----------------->

	
	@PostMapping("/principalUpdateStudentForm")
	public String updateStudent(@RequestParam("studentId") int id,
	                            @RequestParam("studentName") String name,
	                            @RequestParam("studentAge") int age,
	                            @RequestParam("studentClass") int studentClass,
	                            @RequestParam("studentParentName") String parentName,
	                            @RequestParam("studentParentNumber") long parentNumber,
	                            @RequestParam("student_DateOfBirth") String dob,
	                            HttpServletRequest request)
	{

	    Optional<StudentDetailsEntityClass> student =
	            repositoryClassObject.findById(id);

	    if(student.isPresent())
	    {
	        StudentDetailsEntityClass s = student.get();

	        s.setStudentName(name);
	        s.setStudentAge(age);
	        s.setClassName(studentClass);
	        s.setParentName(parentName);
	        s.setParentNumber(parentNumber);
	        s.setDob(dob);

	        repositoryClassObject.save(s); // @@@@@@@@@@@@@@@@@@@@@@@ for update i used setters @@@@@@@@@@@@@@@@
	        //this is for popup message
	        request.setAttribute("updateStudentForm", "submitted");
	        request.setAttribute("studentID", id);
	        
	        return "principalDashboard.jsp";
	    }
	    else
	    {
	    	//if details not found,this is for popup
	    	 request.setAttribute("detailsNotFound", "submitted");
	        return "principalDashboard.jsp";

	    }
	    
	}
	
	
	
	//<-------ADD TEACHERS----------------->
	
	
	
	@PostMapping("principalAddTeachersForm")
	public String addTeacher(@RequestParam("teacherName") String teacherName,
							 @RequestParam("teacherSubject") String teacherSubject,
							 @RequestParam("teacherDob") String teacherDob,
							 @RequestParam("teacherPassword") int teacherPassword,
							 @RequestParam("teacherMobilNumber") long teacherMobilNumber,
							 HttpServletRequest request) 
	{
		
		
		
		
		//======================BCrypt hashing=========================
		
		String enteredPass=Integer.toString(teacherPassword);
		String encoded=encoder.encode(enteredPass);
		
		
		//==============================================================
		
		
		TeachersDetailsEntityClass teachersDetails=new TeachersDetailsEntityClass(teacherName,teacherSubject,teacherDob,encoded,teacherMobilNumber);
		
		teachersRepositoryClassObject.save(teachersDetails);
						
		//=======after submitting the add teacher form teacher id is displayed============
		int teacherId=teachersDetails.getTeachersId();
		
		request.setAttribute("teacherStatus", "submitted");
		request.setAttribute("teacherID", teacherId);
		
	    return "principalDashboard.jsp";

	}
	
	//<-------REMOVE TEACHERS----------------->

	
	@PostMapping("principalRemoveTeacherForm")
	public String removeTeacher(@RequestParam("teacherId") int teacherId,
								HttpServletRequest request)
	{
		
		if(teachersRepositoryClassObject.existsById(teacherId))				//if teacher details exist on that id then only you need to update
		{
			teachersRepositoryClassObject.deleteById(teacherId);
			//-this is for popup--
			request.setAttribute("removeTeacherForm", "submitted");
			request.setAttribute("teacherID", teacherId);
			
			return "principalDashboard.jsp";		
		}
		 else {			 													//if teacher details not found,this is for popup
		    	 request.setAttribute("detailsNotFound", "submitted");
		        return "principalDashboard.jsp";

		    }
		
	}
	
	//<-------UPDATE TEACHERS----------------->

	
	@PostMapping("principalUpdateTeacherForm")
	public String updateTeacher(@RequestParam("teacherId") int teacherId,
							 @RequestParam("teacherName") String teacherName,
							 @RequestParam("teacherSubject") String teacherSubject,
							 @RequestParam("teacherDob") String teacherDob,
							 @RequestParam("teacherMobil") long teacherMobil,
							 HttpServletRequest request)
	{
		
		Optional<TeachersDetailsEntityClass> teachersObject =teachersRepositoryClassObject.findById(teacherId);
		
		if(teachersObject.isPresent())
		{
			TeachersDetailsEntityClass teachersDetailsClassObj=teachersObject.get();
			teachersDetailsClassObj.setTeacherName(teacherName);
			teachersDetailsClassObj.setSubject(teacherSubject);
			teachersDetailsClassObj.setDob(teacherDob);
			teachersDetailsClassObj.setTeacherMobilNumber(teacherMobil);
			
				teachersRepositoryClassObject.save(teachersDetailsClassObj);
				//-this is for popup--
				request.setAttribute("updateTeacherForm", "submitted");
				request.setAttribute("teacherID", teacherId);
				
				return "principalDashboard.jsp";
		}
		else {			 													//if teacher details not found,this is for popup
	    	 request.setAttribute("detailsNotFound", "submitted");
	        return "principalDashboard.jsp";

	    }
		

	}
	
	//<-------KNOW STUDENT DETAILS----------------->

	
	@PostMapping("/principalKnowStudentDetails")
	public String knowStudentDetails(Model model,HttpServletRequest request,
			@RequestParam("studentId") int studentId)
			
	{
		
		
		Optional<StudentDetailsEntityClass> studentDetails =repositoryClassObject.findById(studentId);
		List<StudentsMarksEntityClass> list =  repositoryMarksInterface.findByStudentId(studentId);
		
		if(studentDetails.isPresent())
		{
			request.setAttribute("marksList", list);
			StudentDetailsEntityClass knowstudentDetailsObject =studentDetails.get();
		
		String name=knowstudentDetailsObject.getStudentName();
		int id=knowstudentDetailsObject.getId();
		int stuClass=knowstudentDetailsObject.getClassName();
		String parentName=knowstudentDetailsObject.getParentName();
		long parentNumber=knowstudentDetailsObject.getParentNumber();
		String dob=knowstudentDetailsObject.getDob();
		
		
		request.setAttribute("stuName",name);
		request.setAttribute("stuId",id );
		request.setAttribute("stuClass",stuClass);
		request.setAttribute("stuParentName", parentName);
		request.setAttribute("stuMobil", parentNumber);
		request.setAttribute("stuAge",dob);
	
		return "knowStudentDetailsPage.jsp";
		}
		else {			 													//if student details not found,this is for popup
	    	 request.setAttribute("detailsNotFound", "submitted");
	        return "principalDashboard.jsp";

	    }
	}

	
	//-**__*_*_*_*_*_*  HOME BUTTON FUNCTIONALITY FOR ALL _*_*_*_*_*_*_*
	
	@GetMapping({"/knowStudentDetailsFormToHome" ,"/knowTeacherDetailsToHome" ,"//TeacherDashboardToHome"})
	public String knowStudentDetailsToHomePage()
	{
	    return "principalDashboard.jsp";
	}
	//-**__*_*_*_*_*_*-**__*_*_*_*_*_*-**__*_*_*_*_*_*-**__*_*_*_*_*_*

	//<-------KNOW TEACHER DETAILS----------------->
	
	
	@PostMapping("/knowTeacherDetails")
	public String knowTeacherDetails(HttpServletRequest request,
			@RequestParam("teacherId") int teacherId)
	{
		Optional<TeachersDetailsEntityClass> teacherDetailsObject= teachersRepositoryClassObject.findById(teacherId);
		
		
		if(teacherDetailsObject.isPresent())
		{
			TeachersDetailsEntityClass teacherDetails =teacherDetailsObject.get();
			
			String teachersName =teacherDetails.getTeacherName();
			int teachersId=teacherDetails.getTeachersId();
			String teachersDob=teacherDetails.getDob();
			String teachersSubject=teacherDetails.getSubject();
			long teacherMobile=teacherDetails.getTeacherMobilNumber();
			
			request.setAttribute("teachersName",teachersName);
			request.setAttribute("teachersId", teachersId);
			request.setAttribute("teachersDob", teachersDob);
			request.setAttribute("teachersSubject", teachersSubject);
			request.setAttribute("teacherMobile" , teacherMobile);
			
			return "knowTeacherDetails.jsp";
		}
		else {			 													//if details not found,this is for popup
	    	 request.setAttribute("detailsNotFound", "submitted");
	        return "principalDashboard.jsp";

	    }
		
	}
	
	
	//###################### TEACHER SECTION #######################################
	
	
	//------- teacher login validation-------------------
												//step-1:get all parameters from frontend
												//step-2:check the parameters entered with existing values in database
												//step-3:	if Exist-->generate a token and store in redis and session and allow access
												//step-4:     if Not-->denay access and stay on homePage
				
	
	
	//-------------------------------Teacher login Validation using Redis-----------------------------
	
	
	
	@PostMapping("/schoolPjt")
	public String teacherLoginValidation12(   @RequestParam("teacherLoginId") int teacherLoginId,
									        @RequestParam("teacherLoginName") String teacherLoginName,
									        @RequestParam("teacherLoginPass") String teacherLoginPass,
									        HttpSession session) 
		{

	    Optional<TeachersDetailsEntityClass> teacherTable = teachersRepositoryClassObject.findById(teacherLoginId);

	    if (teacherTable.isPresent()) 
	    {
	    		//1--get details from database with login id
	        TeachersDetailsEntityClass teacher = teacherTable.get();
	        String teacherName = teacher.getTeacherName();
	        int teacherId = teacher.getTeachersId();
	        String encryptedPassword = teacher.getPassword();

	        // 2--Validate credentials entered and credientials from database
	        if (teacherName.equals(teacherLoginName) && teacherLoginId == teacherId   && encoder.matches(teacherLoginPass, encryptedPassword)) 
	        {

	            //3--- ALWAYS generate new token if details matches
	            String token = jwtTokenGenerationClass.generateToken(teacherName, "teacher");
	            
	            
	            
	            //store token in redis and in session
	            String key = "teacher:" + teacherLoginName;
	            redisTemplate.opsForValue().set(key, token,100, TimeUnit.MINUTES);	            	//after token expire time you cant perform any actions	,,,best for like you need to do a task within 10 min or for exams		//teacher:sunnyTeacher:eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJzdW5ueVRlYWNoZXIiLCJyb2xlIjoidGVhY2hlciIsImlhdCI6MTc3NTc0MDM2MywiZXhwIjoxNzc1NzQwMzkzfQ.fkkLeuViabCeIrZ4f1F5BfO3FwrUTh6tg61VPW4F85s
	            System.out.println("toekn stored in redis");
	            
	            //store in session for future operations
	            session.setAttribute("teacherSubject", teacher.getSubject());  //for updating marks at student without asking teacher subject
	            session.setAttribute("teacherName",teacherLoginName);
	            session.setAttribute("recentTeacherLogin",teacherLoginName);	//for logout
         
	            return "teacherDashboard.jsp";

	      }
	    
	    }	    
	    	//for popup if login fails this type is used when we use redirect	    	
        return "redirect:/schoolPROJECT_mainPAge.html?loginFail=submitted";

		}
		
	
	
		//redis token validation for teacher and student
	
	public boolean redisTokenValidation(String token, String teacherName,String userType) {			

	    if (token == null || teacherName == null) return false;

	    try {
	        Claims claims = jwtTokenGenerationClass.validateToken(token);
	        String nameFromToken = claims.getSubject();

	        String redisToken = redisTemplate.opsForValue().get(userType+":"+ teacherName);			//we pass key,but key="teacher:" + teacherLoginName;

	        return nameFromToken.equals(teacherName)&& token.equals(redisToken);

	    } catch (Exception e) {
	        return false;
	    }
	}
	
	//--------------------------------------------------above is Redis using teacher section login-----------------------------

	
	//-------------teacher.. know student details----------------
	
	@PostMapping("/teacherKnowStudentDetails")
	public String teacherKnowStudentDetails(Model model,HttpServletRequest request,
											@RequestParam("studentId") int studentId,
											HttpSession session) 
	{
				
				//------token authorization--------
		try {
		    String tName = (String) session.getAttribute("teacherName");

		    if (tName == null) 
		    {
		        return "redirect:/schoolPROJECT_mainPAge.html";					//-----step1-session validation;;get name from session and see whether is exist or not
		    }																	// ---- Step2- Redis token ;;;get radis token and verify wether the token on that name exist or not using the method present in this class
		    
		    String key = "teacher:" + tName;									//-----step3- JWT validation;;; verify the token using JWt and get user name from jwt and compare with session name
		    String token = redisTemplate.opsForValue().get(key);

		    if (token == null) {
	            return "teacherDashboard.jsp";
		    }

		    // ---- Step 3: JWT validation ----
		    Claims claims = jwtTokenGenerationClass.validateToken(token);
		    String tokenUserName = claims.getSubject();

		    // ---- Step 4: Final validation ----
		    if (!redisTokenValidation(token, tName,"teacher") || !tokenUserName.equals(tName)) {
		        System.out.println("Token validation failed");
	            return "teacherDashboard.jsp";
		    }

		  //------token authorization--------
		
		

		
		//student details get from details entity class
		Optional<StudentDetailsEntityClass> studentdetails=repositoryClassObject.findById(studentId);
		//get marks of students from studentMarks entity class
		List<StudentsMarksEntityClass> list =  repositoryMarksInterface.findByStudentId(studentId);
		
		
		if(studentdetails.isPresent() )
		{
			StudentDetailsEntityClass knowstudentDetailsObject =studentdetails.get();
			
			String name=knowstudentDetailsObject.getStudentName();
			int id=knowstudentDetailsObject.getId();
			int stuClass=knowstudentDetailsObject.getClassName();
			String parentName=knowstudentDetailsObject.getParentName();
			long parentNumber=knowstudentDetailsObject.getParentNumber();
			String dob=knowstudentDetailsObject.getDob();
			String examName =knowstudentDetailsObject.getStudentExamName();

			//send values to frontend page
			request.setAttribute("stuName",name);
			request.setAttribute("stuId",id );
			request.setAttribute("stuClass",stuClass);
			request.setAttribute("stuParentName", parentName);
			request.setAttribute("stuMobil", parentNumber);
			request.setAttribute("stuAge",dob);
			request.setAttribute("examName", examName);
			
			request.setAttribute("marksList", list);
		
			return "knowStudentDetailsPage.jsp";
		}
		else {			 													//if details not found,this is for popup
	    	 request.setAttribute("detailsNotFound", "submitted");
	    	 return "teacherDashboard.jsp";	

	    }
	
	} catch (Exception e) {
	    System.out.println("JWT Exception: " + e.getMessage());
        return "teacherDashboard.jsp";								//intimate the user that his session was expired and loging off
	}
	}
	
	//--------------Teacher..Allocate student marks-------------
	
	//if student details exist in the table then only you allocate marks
	//allocate marks only at that particular subject(depends on which subject teacher login)
	//if subject spelling equals equals to english then add at english column,if maths them add at maths column
	
	@PostMapping("/TeacherenterStudentMarks")
	public String addMarksByTeacher(@RequestParam("teacherAddMarks_Name") String studentName,
								  @RequestParam("teacherAddMarks_Class") int studentClass,
								  @RequestParam("teacherAddMarks_Id") int studentId,
								  @RequestParam("teacherAddMarks_Marks") int studentMarks,
								  @RequestParam("studentExameName") String studentExamName,
								  HttpSession session,
								  HttpServletRequest request
								   )
	{
		
		//------token authorization--------
		try {
		    String tName = (String) session.getAttribute("teacherName");

		    if (tName == null) 
		    {
		        return "redirect:/schoolPROJECT_mainPAge.html";					//-----step1-session validation;;get name of teacher,student from session and see whether is exist or not
		    }																	// ---- Step2- Redis token ;;;get radis token and verify wether the token on that name exist or not using the method present in this class
		    
		    String key = "teacher:" + tName;									//-----step3- JWT validation;;; verify the token using JWt and get user name from jwt and compare with session name
		    String token = redisTemplate.opsForValue().get(key);

		    if (token == null) {
	            return "teacherDashboard.jsp";
		    }

		    // ---- Step 3: JWT validation ----
		    Claims claims = jwtTokenGenerationClass.validateToken(token);
		    String tokenUserName = claims.getSubject();

		    // ---- Step 4: Final validation ----
		    if (!redisTokenValidation(token, tName,"teacher")  || !tokenUserName.equals(tName)) {
		        System.out.println("Token validation failed");
	            return "teacherDashboard.jsp";
		    }

		  //------token authorization--------

		    
		Optional<StudentDetailsEntityClass> studentDetailsObj= repositoryClassObject.findById(studentId);
		
		if(studentDetailsObj.isPresent())
		{
			StudentDetailsEntityClass studentObj=studentDetailsObj.get();
			
			//Optional<StudentsMarksEntityClass> studentMarksObj=repositoryMarksInterface.findById(studentId);
			Optional<StudentsMarksEntityClass> studentMarksObj =   repositoryMarksInterface.findByStudentIdAndAssessmentName(studentId, studentExamName);
			StudentsMarksEntityClass studentsMarks = new StudentsMarksEntityClass();
			
			if(studentMarksObj.isPresent())
			{
				studentsMarks=studentMarksObj.get();
			}
			else
			{
				studentsMarks=new StudentsMarksEntityClass();
				 studentsMarks.setStudentId(studentId);
				    studentsMarks.setAssessmentName(studentExamName);
			}
			
			
			String studentsName=studentObj.getStudentName();
			int studentClassName=studentObj.getClassName();
			int studentsId=studentObj.getId();
			
		
			if(studentName.equals(studentsName) && studentClass== studentClassName && studentId==studentsId)
			{
				
				
				//get the subject of teacher login
				String sessionStoredTeacherSubject=(String) session.getAttribute("teacherSubject");
				switch(sessionStoredTeacherSubject.toLowerCase())
				{
				  case "telugu":
				  
					  studentsMarks.setTelugu(studentMarks);
					  break;
				  
				  case "hindi" :
					  	
					  studentsMarks.setHindi(studentMarks);
					  break;
					  
				  case "english":
					  
					  studentsMarks.setEnglish(studentMarks);
					  break;
					  
				  case "maths":
					  
					  studentsMarks.setMaths(studentMarks);
					  break;
					  
				  case "science":
					  
					  studentsMarks.setScience(studentMarks);
					  break;
					  
				  case "social" :
					  
					  studentsMarks.setSocial(studentMarks);
					  break;
					  
				  case "biology":
					  
					  studentsMarks.setBiology(studentMarks);
					  break;
				
				  }
					repositoryMarksInterface.save(studentsMarks);
					request.setAttribute("marksSubmitSuccessful", "submitted");		//if  marks added successfully then display
					return "teacherDashboard.jsp";
			}
			else 
			{
				//if details not found,this is for popup
		    	 request.setAttribute("detailsNotFound", "submitted");
				return "teacherDashboard.jsp";

			}
		}
		else {
														//if details not found,this is for popup
	    	 request.setAttribute("detailsNotFound", "submitted");
	    	 return "teacherDashboard.jsp";	}

		
		} catch (Exception e) {
		    System.out.println("JWT Exception: " + e.getMessage());
	        return "teacherDashboard.jsp";								//intimate the user that his session was expired and loging off
		}
	}

	
	//---------TEACHER ALLOCATE ATTENDANCE----------
	
	//with this entered id i will get student name from studentDetails table and store in attendance table
	
		@PostMapping("/teacherAddAttendance")
		public String teacherAddAttendance( @RequestParam("studentId") int studentId,
											@RequestParam("status") String attendanceStatus,
											@RequestParam("attendanceDate") CharSequence dateFd,
											HttpSession session,
											HttpServletRequest request
										   )
		{
			
			
			//------token authorization--------
			try {
			    String tName = (String) session.getAttribute("teacherName");

			    if (tName == null) 
			    {
			        return "redirect:/schoolPROJECT_mainPAge.html";					//-----step1-session validation;;get name from session and see whether is exist or not
			    }																	// ---- Step2- Redis token ;;;get radis token and verify wether the token on that name exist or not using the method present in this class
			    
			    String key = "teacher:" + tName;									//-----step3- JWT validation;;; verify the token using JWt and get user name from jwt and compare with session name
			    String token = redisTemplate.opsForValue().get(key);

			    if (token == null) {
		            return "teacherDashboard.jsp";
			    }

			    // ---- Step 3: JWT validation ----
			    Claims claims = jwtTokenGenerationClass.validateToken(token);
			    String tokenUserName = claims.getSubject();

			    // ---- Step 4: Final validation ----
			    if (!redisTokenValidation(token, tName,"teacher")  || !tokenUserName.equals(tName)) {
			        System.out.println("Token validation failed");
		            return "teacherDashboard.jsp";
			    }

			  //------token authorization--------
			    
			    
			
			//--get parameters from student details table and check with entered values--
			Optional<StudentDetailsEntityClass> studentDetailsAttendancePurObj =repositoryClassObject.findById(studentId);	
			StudentDetailsEntityClass studentAllDetailsObject=studentDetailsAttendancePurObj.get();
			
			String studentName= studentAllDetailsObject.getStudentName();
			int studentDetailsId=studentAllDetailsObject.getId();
			LocalDate dateObject= LocalDate.parse(dateFd);
			
			//--store in attendance table
	Optional<StudentAttendanceEntityClass> studentAttendanceObj= repositoryStudentAttendanceInterface.findByStudentAttendanceIdAndAttendanceDateTime(studentDetailsId,dateObject);
			StudentAttendanceEntityClass studentAttendanceObject=new StudentAttendanceEntityClass();
			
				if(studentDetailsAttendancePurObj.isPresent())
				{
						if(studentAttendanceObj.isPresent())
						{
							//if the object already there then use existing object
							studentAttendanceObject=studentAttendanceObj.get();
						}
						else
						{
							studentAttendanceObject=new StudentAttendanceEntityClass();
							studentAttendanceObject.setStudentAttendanceId(studentId);
						}
						
						//here setting id is not need because already if that using existing object then already id will be there.and for new one in else condition id will be setted
						studentAttendanceObject.setStudentAttendanceName(studentName);
						studentAttendanceObject.setAttendanceDateTime(dateObject);
						studentAttendanceObject.setAttendanceStatus(attendanceStatus);
						//studentAttendanceObject.setStudentAttendanceId(studentId);
			
						
							repositoryStudentAttendanceInterface.save(studentAttendanceObject);
							request.setAttribute("teacherStudentAttendance", "submitted");		
						return "teacherDashboard.jsp";	
				}
			  else {														//if details not found,this is for popup
				request.setAttribute("detailsNotFound", "submitted");
				return "teacherDashboard.jsp";	
			     }

		

			} catch (Exception e) {
				request.setAttribute("detailsNotFound", "submitted");

			    System.out.println("JWT Exception: " + e.getMessage());
		        return "teacherDashboard.jsp";								//intimate the user that his session was expired and loging off
			}
		}
		
	
		
				
	
		//--------------know Attendance ------------------

	@PostMapping("/teacherKnowStudentAttendance")
	public String teacherKnowAttendance( @RequestParam("studentId") int studentIdAttendance,
											HttpServletRequest request,
											HttpSession session
											
										)
	{
		
		//------token authorization--------
		try {
		    String tName = (String) session.getAttribute("teacherName");

		    if (tName == null) 
		    {
		        return "redirect:/schoolPROJECT_mainPAge.html";					//-----step1-session validation;;get name from session and see whether is exist or not
		    }																	// ---- Step2- Redis token ;;;get radis token and verify wether the token on that name exist or not using the method present in this class
		    
		    String key = "teacher:" + tName;									//-----step3- JWT validation;;; verify the token using JWt and get user name from jwt and compare with session name
		    String token = redisTemplate.opsForValue().get(key);

		    if (token == null) {
	            return "teacherDashboard.jsp";
		    }

		    // ---- Step 3: JWT validation ----
		    Claims claims = jwtTokenGenerationClass.validateToken(token);
		    String tokenUserName = claims.getSubject();

		    // ---- Step 4: Final validation ----
		    if (!redisTokenValidation(token, tName,"teacher") || !tokenUserName.equals(tName)) {
		        System.out.println("Token validation failed");
	            return "teacherDashboard.jsp";
		    }

		  //------token authorization--------
		    
		
        //write these all logic in service class later and call the method here
		List<StudentAttendanceEntityClass> studentAttendance = repositoryStudentAttendanceInterface.findByStudentAttendanceId(studentIdAttendance);
		
		if(studentAttendance.isEmpty())
		{
			//if details not found,this is for popup
				request.setAttribute("detailsNotFound", "submitted");
			   return "teacherDashboard.jsp";	
		}
		else
		{
			request.setAttribute("attendanceList",studentAttendance);
			return "knowAttendancePage.jsp";
			
		}
		} catch (Exception e) {
		    System.out.println("JWT Exception: " + e.getMessage());
	        return "teacherDashboard.jsp";								//intimate the user that his session was expired and loging off
		}
     
	}


	BCryptPasswordEncoder encoder=new BCryptPasswordEncoder();
	
	//========================************ Student Section ********************====================================

		//------------student login validation-----
		
		@PostMapping("/studentLogin")
		public String studentLoginValidation(@RequestParam("studentSName") String studentName,
											 @RequestParam("studenStId") int studentId,
											 HttpSession session,
											 HttpServletRequest request) 
		{
			
			Optional<StudentDetailsEntityClass> studentDetails = repositoryClassObject.findById(studentId);
			
			if(studentDetails.isPresent())
			{
				System.out.println("student details present in database");
				
				StudentDetailsEntityClass studentDetailsObject= studentDetails.get();
				String studentNames=studentDetailsObject.getStudentName();
				int studentIds=studentDetailsObject.getId();
				
				if(studentName.equals(studentNames) && studentId==studentIds )
				{			
					System.out.println("details matched in db");
						//step1:--check for existing tokens			
					String key="student:"+studentName;
					
					//redisTemplate.delete(key);  //to allow multiple login
					
					String existingToken = redisTemplate.opsForValue().get(key);
					System.out.println(existingToken);
					if(existingToken == null)
					{
						 String jwtToken=jwtTokenGenerationClass.generateToken(studentName,"student");
						 
				            redisTemplate.opsForValue().set(key, jwtToken,10, TimeUnit.MINUTES);	    //store in redis
						 
						 session.setAttribute("studentLoginName",studentName);
						 session.setAttribute("studentLoginToken",jwtToken);
						 session.setAttribute("recentStudentLogin",studentName);
						 return "studentDashboard.jsp";
					}
					else
					{
						try {
							   jwtTokenGenerationClass.validateToken(existingToken);
							   System.out.println(existingToken);
							   System.out.println("already a user logined");			
						        return "redirect:/schoolPROJECT_mainPAge.html?loginFail=submitted";
	
							}
							catch(Exception e)
							{
								  System.out.println("Old token expired, creating new");

						            String jwtToken = jwtTokenGenerationClass.generateToken(studentName,"student");

						            redisTemplate.opsForValue().set(key, jwtToken, 5, TimeUnit.MINUTES);

						            session.setAttribute("studentLoginName",studentName);
						            session.setAttribute("studentLoginToken",jwtToken);
									 session.setAttribute("recentStudentLogin",studentName);

						            return "studentDashboard.jsp";
							}
					}
					
					
					
				}
				else{
					
			        return "redirect:/schoolPROJECT_mainPAge.html?loginFail=submitted";
				}			
			}
			else{
		        return "redirect:/schoolPROJECT_mainPAge.html?loginFail=submitted";

			}
		}

			
		
		
		
		//----------student know student details and Marks------------
			
			
			@PostMapping("/studentKnowStudentDetailsAndMarks")
			public String studentKnowStudentDetails( @RequestParam("studentId") int studentId,
													HttpServletRequest request,
													HttpSession session
														)
			{
				//------token authorization--------
				try {
				    String sName = (String) session.getAttribute("studentLoginName");

				    if (sName == null) 
				    {
				        return "redirect:/schoolPROJECT_mainPAge.html";					//-----step1-session validation;;get name from session and see whether is exist or not
				    }																	// ---- Step2- Redis token ;;;get radis token and verify wether the token on that name exist or not using the method present in this class
				    
				    String key = "student:" + sName;									//-----step3- JWT validation;;; verify the token using JWt and get user name from jwt and compare with session name
				    String token = redisTemplate.opsForValue().get(key);

				    if (token == null) {
			            return "studentDashboard.jsp";
				    }

				    // ---- Step 3: JWT validation ----
				    Claims claims = jwtTokenGenerationClass.validateToken(token);
				    String tokenUserName = claims.getSubject();

				    // ---- Step 4: Final validation ----
				    if (!redisTokenValidation(token, sName,"student") || !tokenUserName.equals(sName)) {
				        System.out.println("Token validation failed");
			            return "studentDashboard.jsp";
				    }

				  //------token authorization--------
				
				
				Optional<StudentDetailsEntityClass> studentDetailsObj=repositoryClassObject.findById(studentId);
				List<StudentsMarksEntityClass> studentMarksObj=repositoryMarksInterface.findByStudentId(studentId);
				
				if(studentDetailsObj.isPresent())
				{
					StudentDetailsEntityClass studentDetail=studentDetailsObj.get();
					//StudentsMarksEntityClass studentMarks= studentMarksObj.get();
					
					int stuId=studentDetail.getId();
					
					if(studentId==stuId )
					{
						//************((FIRST WAY))***************get student details from database and set to front end
						
						String name=studentDetail.getStudentName();
						int id=studentDetail.getId();
						int stuClass=studentDetail.getClassName();
						String parentName=studentDetail.getParentName();
						long parentNumber=studentDetail.getParentNumber();
						String dob=studentDetail.getDob();
						
						
						request.setAttribute("stuName",name);
						request.setAttribute("stuId",id );
						request.setAttribute("stuClass",stuClass);
						request.setAttribute("stuParentName", parentName);
						request.setAttribute("stuMobil", parentNumber);
						request.setAttribute("stuAge",dob);
						
						
						//************((second WAY))***************get student marks object at particular id and sent to front end,their using for each loop all values will be retrieved

						request.setAttribute("marksList",studentMarksObj );
						
						return "knowStudentDetailsPage.jsp";
					}
					else
					{
						//if details not found,this is for popup
				    	 request.setAttribute("detailsNotFound", "submitted");
							return "studentDashboard.jsp";
					}
					
				}
				else {
					//if details not found,this is for popup
			    	 request.setAttribute("detailsNotFound", "submitted");
						return "studentDashboard.jsp";
				}	
				} catch (Exception e) {
				    System.out.println("JWT Exception: " + e.getMessage());
					return "studentDashboard.jsp";							//intimate the user that his session was expired and loging off
				}
			}
			
			//-----------student know student attendance-----------
			
			@PostMapping("/studentKnowStudentAttendance")
			public String studentKnowStudentAttendance(@RequestParam("studentId") int studentId,
														HttpServletRequest request,
														HttpSession session)
			{
				
				
				
				//------token authorization--------
				try {
				    String sName = (String) session.getAttribute("studentLoginName");

				    if (sName == null) 
				    {
				        return "redirect:/schoolPROJECT_mainPAge.html";					//-----step1-session validation;;get name from session and see whether is exist or not
				    }																	// ---- Step2- Redis token ;;;get radis token and verify wether the token on that name exist or not using the method present in this class
				    
				    String key = "student:" + sName;									//-----step3- JWT validation;;; verify the token using JWt and get user name from jwt and compare with session name
				    String token = redisTemplate.opsForValue().get(key);

				    if (token == null) {
			            return "studentDashboard.jsp";
				    }

				    // ---- Step 3: JWT validation ----
				    Claims claims = jwtTokenGenerationClass.validateToken(token);
				    String tokenUserName = claims.getSubject();

				    // ---- Step 4: Final validation ----
				    if (!redisTokenValidation(token, sName,"student") || !tokenUserName.equals(sName)) {
				        System.out.println("Token validation failed");
			            return "studentDashboard.jsp";
				    }

				  //------token authorization--------
				
				
				
				
				Optional<StudentDetailsEntityClass> studentDetailsObj=repositoryClassObject.findById(studentId);
				List<StudentAttendanceEntityClass> studentAttendanceList = repositoryStudentAttendanceInterface.findByStudentAttendanceId(studentId);
				
		
				if(studentDetailsObj.isPresent())
				{
					StudentDetailsEntityClass studentDetailsFromDb= studentDetailsObj.get();
					int studentIdFromDb=studentDetailsFromDb.getId();
					
					if(studentId==studentIdFromDb && !studentAttendanceList.isEmpty())
					{
						
						request.setAttribute("attendanceList", studentAttendanceList);
						return "knowAttendancePage.jsp";
					}
					else
					{
						//if details not found,this is for popup
				    	 request.setAttribute("detailsNotFound", "submitted");
						return "studentDashboard.jsp";
					}
				}
				else
				{
					//if details not found,this is for popup
			    	 request.setAttribute("detailsNotFound", "submitted");
					return "studentDashboard.jsp";

				}
				} catch (Exception e) {
				    System.out.println("JWT Exception: " + e.getMessage());
					return "studentDashboard.jsp";							//intimate the user that his session was expired and loging off
				}
			}
			
			
			
			
			//-----------------------for Ai chat ---------------------------------------
			
			
	
			
			
		
			
			
		

			    @PostMapping("/askAI")
			    @ResponseBody
			    public String askAI(@RequestBody String question)
			            throws Exception {

			        String apiKey = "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";

			        URL url = new URL(
			            "https://api.groq.com/openai/v1/chat/completions");

			        HttpURLConnection conn =
			            (HttpURLConnection) url.openConnection();

			        conn.setRequestMethod("POST");

			        conn.setRequestProperty(
			            "Authorization",
			            "Bearer " + apiKey);

			        conn.setRequestProperty(
			            "Content-Type",
			            "application/json");

			        conn.setDoOutput(true);

			        String body = """
			        {
			          "model":"llama-3.1-8b-instant",
			          "messages":[
			            {
			              "role":"user",
			              "content":"%s"
			            }
			          ]
			        }
			        """.formatted(question);

			        conn.getOutputStream().write(body.getBytes());

			        BufferedReader br =
			            new BufferedReader(
			                new InputStreamReader(
			                    conn.getInputStream()));

			        String response = br.readLine();

			        JSONObject json = new JSONObject(response);

			        return json.getJSONArray("choices")
			                .getJSONObject(0)
			                .getJSONObject("message")
			                .getString("content");
			    }
			
			    
			    
			    
			    
			  /*  I implemented an AI chatbot feature in my Spring Boot school management project.

			    The frontend contains a simple chat interface built using HTML, CSS, and JavaScript. When the user sends a message, JavaScript sends the request to the backend using fetch API.

			    In the backend, I created a Spring Boot controller using @Controller and @ResponseBody. The controller receives the user message and calls a real AI API using HttpURLConnection.

			    I integrated the Groq AI API with a Llama model for generating responses. I passed the user question in JSON format and received the AI-generated response.

			    Then I extracted only the required message content using JSONObject and returned it back to the frontend.

			    So the complete flow is:

			    Frontend Chatbox → Spring Boot Controller → Groq AI API → AI Response → Frontend Display

			    This implementation gave my project a real-time AI assistant feature without using paid OpenAI billing.*/


}
	