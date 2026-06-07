package schoolPROJECT;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="students_marks")
public class StudentsMarksEntityClass {

	
	
	@Id
	private String assessmentName;
	
	    private int studentId;
	
		private int telugu;
	    private int hindi;
	    private int english;
		private int maths;
	    private int science;
	    private int social;
	    private int biology;
		public String getAssessmentName() {
			return assessmentName;
		}
		public void setAssessmentName(String assessmentName) {
			this.assessmentName = assessmentName;
		}
		public int getStudentId() {
			return studentId;
		}
		public void setStudentId(int studentId) {
			this.studentId = studentId;
		}
		public int getTelugu() {
			return telugu;
		}
		public void setTelugu(int telugu) {
			this.telugu = telugu;
		}
		public int getHindi() {
			return hindi;
		}
		public void setHindi(int hindi) {
			this.hindi = hindi;
		}
		public int getEnglish() {
			return english;
		}
		public void setEnglish(int english) {
			this.english = english;
		}
		public int getMaths() {
			return maths;
		}
		public void setMaths(int maths) {
			this.maths = maths;
		}
		public int getScience() {
			return science;
		}
		public void setScience(int science) {
			this.science = science;
		}
		public int getSocial() {
			return social;
		}
		public void setSocial(int social) {
			this.social = social;
		}
		public int getBiology() {
			return biology;
		}
		public void setBiology(int biology) {
			this.biology = biology;
		}
	
		public StudentsMarksEntityClass(String assessmentName, int studentId, int telugu, int hindi, int english,
				int maths, int science, int social, int biology) {
			super();
			this.assessmentName = assessmentName;
			this.studentId = studentId;
			this.telugu = telugu;
			this.hindi = hindi;
			this.english = english;
			this.maths = maths;
			this.science = science;
			this.social = social;
			this.biology = biology;
		}
		public StudentsMarksEntityClass() {
			super();
		}
		
		
}
