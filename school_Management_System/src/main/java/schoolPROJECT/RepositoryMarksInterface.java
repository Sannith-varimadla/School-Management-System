package schoolPROJECT;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface RepositoryMarksInterface extends JpaRepository<StudentsMarksEntityClass,Integer>{
	List<StudentsMarksEntityClass> findByStudentId(int studentId);
	Optional<StudentsMarksEntityClass> findByStudentIdAndAssessmentName(int studentId, String assessmentName);
}
