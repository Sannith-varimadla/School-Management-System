package schoolPROJECT;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface RepositoryStudentAttendanceInterface extends JpaRepository<StudentAttendanceEntityClass,Integer>{
	List<StudentAttendanceEntityClass> findByStudentAttendanceId(int studentAttendanceId);
	
	Optional<StudentAttendanceEntityClass> findByStudentAttendanceIdAndAttendanceDateTime(int studentAttendanceId, LocalDate attendanceDateTime);
}
