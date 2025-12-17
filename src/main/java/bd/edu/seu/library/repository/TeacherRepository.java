package bd.edu.seu.library.repository;

import bd.edu.seu.library.model.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TeacherRepository extends JpaRepository<Teacher, Integer> {
    @Query("SELECT t FROM Teacher t WHERE " +
            "t.name LIKE %:keyword% OR " +
            "t.employeeId LIKE %:keyword% OR " +
            "t.department LIKE %:keyword%")
    List<Teacher> searchTeachers(String keyword);
}