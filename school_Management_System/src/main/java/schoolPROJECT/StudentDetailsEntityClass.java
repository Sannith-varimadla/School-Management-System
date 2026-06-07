//package schoolPROJECT;
//
//import jakarta.persistence.Entity;
//import jakarta.persistence.GeneratedValue;
//import jakarta.persistence.GenerationType;
//import jakarta.persistence.Id;
//import jakarta.persistence.Table;
//
//@Entity
//@Table(name="studentDetails")
//public class StudentDetailsEntityClass {
//
//	
//	@Id
//	@GeneratedValue(strategy = GenerationType.IDENTITY)
//	private int id;
//	
//	private String studentName;
//	private int studentAge;
//	
//	
//	
//	
//	public String getStudentName() {
//		return studentName;
//	}
//	public void setStudentName(String studentName) {
//		this.studentName = studentName;
//	}
//	public int getStudentAge() {
//		return studentAge;
//	}
//	public void setStudentAge(int studentAge) {
//		this.studentAge = studentAge;
//	}
//	public StudentDetailsEntityClass(String studentName, int studentAge) {
//		super();
//		this.studentName = studentName;
//		this.studentAge = studentAge;
//	}
//	public StudentDetailsEntityClass() {
//		super();
//	}
//	
//	
//}




package schoolPROJECT;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="student_details")
public class StudentDetailsEntityClass {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;   // Primary Key

    private String studentName;
    private int studentAge;
    private int className;
    private String parentName;
    private long parentNumber;
    private String dob;
    
    
   
    private String studentExamName;
   

    
    
    
    
    
	
	
	public String getStudentExamName() {
		return studentExamName;
	}
	public void setStudentExamName(String studentExamName) {
		this.studentExamName = studentExamName;
	}
	
	public String getDob() {
		return dob;
	}
	public void setDob(String dob) {
		this.dob = dob;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getStudentName() {
		return studentName;
	}
	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}
	public int getStudentAge() {
		return studentAge;
	}
	public void setStudentAge(int studentAge) {
		this.studentAge = studentAge;
	}
	public int getClassName() {
		return className;
	}
	public void setClassName(int className) {
		this.className = className;
	}
	public String getParentName() {
		return parentName;
	}
	public void setParentName(String parentName) {
		this.parentName = parentName;
	}
	public long getParentNumber() {
		return parentNumber;
	}
	public void setParentNumber(long parentNumber) {
		this.parentNumber = parentNumber;
	}
	public StudentDetailsEntityClass(String studentName, int studentAge, int className, String parentName,
			long parentNumber,String dob) {
		super();
		
		this.studentName = studentName;
		this.studentAge = studentAge;
		this.className = className;
		this.parentName = parentName;
		this.parentNumber = parentNumber;
		this.dob=dob;
	}
	public StudentDetailsEntityClass() {
		super();
	}
    
    
    
    
}