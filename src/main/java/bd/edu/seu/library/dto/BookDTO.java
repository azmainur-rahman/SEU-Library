package bd.edu.seu.library.dto;

import lombok.Data;

@Data
public class BookDTO {
    private int id;
    private String title;
    private String author;
    private String isbn;

    private Integer categoryId;
    private Integer vendorId;

    private int totalCopies;
    private int availableCopies;
    private double price;
    private String coverImage;

    private String categoryName;
    private String vendorName;
}