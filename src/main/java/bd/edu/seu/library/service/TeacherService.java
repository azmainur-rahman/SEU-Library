package bd.edu.seu.library.service;

import bd.edu.seu.library.dto.TeacherDTO;
import bd.edu.seu.library.model.Teacher;
import bd.edu.seu.library.repository.TeacherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TeacherService {

    @Autowired private TeacherRepository repository;

    public List<TeacherDTO> getAllTeachers() {
        return repository.findAll().stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    public List<TeacherDTO> searchTeachers(String keyword) {
        return repository.searchTeachers(keyword).stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    public TeacherDTO getTeacherById(int id) {
        return convertToDTO(repository.findById(id).orElse(null));
    }

    public long getTotalTeachers() {
        return repository.count();
    }

    @Transactional
    public void saveTeacher(TeacherDTO dto) {
        Teacher teacher = new Teacher();
        if (dto.getId() != 0) {
            teacher = repository.findById(dto.getId()).orElse(new Teacher());
        }
        teacher.setName(dto.getName());
        teacher.setEmployeeId(dto.getEmployeeId());
        teacher.setEmail(dto.getEmail());
        teacher.setDepartment(dto.getDepartment());
        teacher.setPhone(dto.getPhone());
        repository.save(teacher);
    }

    @Transactional
    public void deleteTeacher(int id) {
        repository.deleteById(id);
    }

    private TeacherDTO convertToDTO(Teacher t) {
        if (t == null) return null;
        TeacherDTO dto = new TeacherDTO();
        dto.setId(t.getId());
        dto.setName(t.getName());
        dto.setEmployeeId(t.getEmployeeId());
        dto.setEmail(t.getEmail());
        dto.setDepartment(t.getDepartment());
        dto.setPhone(t.getPhone());
        return dto;
    }
}