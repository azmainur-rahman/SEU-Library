package bd.edu.seu.library.dto;

import lombok.Data;

@Data
public class StudentDTO {
    private int id;
    private String name;
    private String studentId;
    private String email;
    private String department;
    private String phone;
}