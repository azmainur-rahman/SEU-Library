package bd.edu.seu.library.dto;

import lombok.Data;

@Data
public class TeacherDTO {
    private int id;
    private String name;
    private String employeeId;
    private String email;
    private String department;
    private String phone;
}