package schoolPROJECT;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="teachers_Details")
public class TeachersDetailsEntityClass {

	   @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private int teachersId;
	   
	   private String teacherName;
	  
	   private String subject;
	   private String dob;
	   private String password;  //int
	   private long teacherMobilNumber;
	   
	public long getTeacherMobilNumber() {
		return teacherMobilNumber;
	}
	public void setTeacherMobilNumber(long teacherMobilNumber) {
		this.teacherMobilNumber = teacherMobilNumber;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getDob() {
		return dob;
	}
	public void setDob(String dob) {
		this.dob = dob;
	}
	public int getTeachersId() {
		return teachersId;
	}
	public void setTeachersId(int teachersId) {
		this.teachersId = teachersId;
	}
	public String getTeacherName() {
		return teacherName;
	}
	public void setTeacherName(String teacherName) {
		this.teacherName = teacherName;
	}
	
	public String getSubject() {
		return subject;
	}
	public void setSubject(String subject) {
		this.subject = subject;
	}
	public TeachersDetailsEntityClass( String teacherName,  String subject,String dob,String password,long teacherMobilNumber) {
		super();
		
		this.teacherName = teacherName;
		
		this.subject = subject;
		this.dob=dob;
		this.password=password;
		this.teacherMobilNumber=teacherMobilNumber;
	}
	public TeachersDetailsEntityClass() {
		super();
	}
	   
	
}
