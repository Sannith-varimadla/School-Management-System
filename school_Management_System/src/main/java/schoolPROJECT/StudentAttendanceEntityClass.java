package schoolPROJECT;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="student_attendance")
public class StudentAttendanceEntityClass {

	
	private String studentAttendanceName;
	private int studentAttendanceId;
	@Id
	private LocalDate attendanceDateTime;
	private String attendanceStatus;
	
	
	public String getStudentAttendanceName() {
		return studentAttendanceName;
	}
	public void setStudentAttendanceName(String studentAttendanceName) {
		this.studentAttendanceName = studentAttendanceName;
	}
	public int getStudentAttendanceId() {
		return studentAttendanceId;
	}
	public void setStudentAttendanceId(int studentAttendanceId) {
		this.studentAttendanceId = studentAttendanceId;
	}
	
	public String getAttendanceStatus() {
		return attendanceStatus;
	}
	public void setAttendanceStatus(String attendanceStatus) {
		this.attendanceStatus = attendanceStatus;
	}
	public StudentAttendanceEntityClass(String studentAttendanceName, 
			LocalDate attendanceDateTime, String attendanceStatus , int studentAttendanceId) {
		super();
		this.studentAttendanceName = studentAttendanceName;
		this.setAttendanceDateTime(attendanceDateTime);
		this.attendanceStatus = attendanceStatus;
		this.studentAttendanceId=studentAttendanceId;
	}
	public StudentAttendanceEntityClass() {
		super();
	}
	public LocalDate getAttendanceDateTime() {
		return attendanceDateTime;
	}
	public void setAttendanceDateTime(LocalDate attendanceDateTime) {
		this.attendanceDateTime = attendanceDateTime;
	}
	
	
	
}
