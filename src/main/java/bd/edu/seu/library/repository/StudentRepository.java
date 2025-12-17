package bd.edu.seu.library.repository;

import bd.edu.seu.library.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {

    @Query("SELECT s FROM Student s WHERE " +
            "s.name LIKE %:keyword% OR " +
            "s.studentId LIKE %:keyword% OR " +
            "s.department LIKE %:keyword% OR " +
            "s.email LIKE %:keyword%")
    List<Student> searchStudents(String keyword);
}