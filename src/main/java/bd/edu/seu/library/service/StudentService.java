package bd.edu.seu.library.service;

import bd.edu.seu.library.dto.StudentDTO;
import bd.edu.seu.library.model.Student;
import bd.edu.seu.library.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repository;


    public List<StudentDTO> getAllStudents() {
        return repository.findAll().stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    public List<StudentDTO> searchStudents(String keyword) {
        return repository.searchStudents(keyword).stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    public StudentDTO getStudentById(int id) {
        return convertToDTO(repository.findById(id).orElse(null));
    }

    public long getTotalStudents() {
        return repository.count();
    }


    @Transactional
    public void saveStudent(StudentDTO dto) {
        Student student = new Student();
        if (dto.getId() != 0) {
            student = repository.findById(dto.getId()).orElse(new Student());
        }
        student.setName(dto.getName());
        student.setStudentId(dto.getStudentId());
        student.setEmail(dto.getEmail());
        student.setDepartment(dto.getDepartment());
        student.setPhone(dto.getPhone());
        repository.save(student);
    }

    @Transactional
    public void deleteStudent(int id) {
        repository.deleteById(id);
    }


    private StudentDTO convertToDTO(Student s) {
        if (s == null) return null;
        StudentDTO dto = new StudentDTO();
        dto.setId(s.getId());
        dto.setName(s.getName());
        dto.setStudentId(s.getStudentId());
        dto.setEmail(s.getEmail());
        dto.setDepartment(s.getDepartment());
        dto.setPhone(s.getPhone());
        return dto;
    }
}