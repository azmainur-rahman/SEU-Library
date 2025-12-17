package bd.edu.seu.library.dto;

import lombok.Data;

@Data
public class VendorDTO {
    private int id;
    private String name;
    private String contact;
    private String email;
    private String address;
}