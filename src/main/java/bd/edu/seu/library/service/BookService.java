package bd.edu.seu.library.service;

import bd.edu.seu.library.dto.BookDTO;
import bd.edu.seu.library.model.Book;
import bd.edu.seu.library.model.Category;
import bd.edu.seu.library.model.Vendor;
import bd.edu.seu.library.repository.BookRepository;
import bd.edu.seu.library.repository.CategoryRepository;
import bd.edu.seu.library.repository.VendorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookService {

    @Autowired private BookRepository bookRepository;
    @Autowired private CategoryRepository categoryRepo;
    @Autowired private VendorRepository vendorRepo;


    public List<BookDTO>getAllBooks() {
        return bookRepository.findAll().stream()
                .map(this::convertEntityToDto)
                .collect(Collectors.toList());
    }

    public List<BookDTO>searchBooks(String keyword) {
        return bookRepository.searchBooks(keyword).stream()
                .map(this::convertEntityToDto)
                .collect(Collectors.toList());
    }

    public BookDTO getBookById(int id) {
        Book book = bookRepository.findById(id).orElse(null);
        return convertEntityToDto(book);
    }


    public long getTotalBooks() {
        return bookRepository.count();
    }

    public List<BookDTO> getLowStockBooks() {

        return bookRepository.findByAvailableCopiesLessThanOrderByAvailableCopiesAsc(3)
                .stream()
                .map(this::convertEntityToDto)
                .collect(Collectors.toList());
    }


    @Transactional
    public void saveBook(BookDTO dto) {
        Book book = new Book();
        if(dto.getId() != 0) {
            book = bookRepository.findById(dto.getId()).orElse(new Book());
        }

        book.setTitle(dto.getTitle());
        book.setAuthor(dto.getAuthor());
        book.setIsbn(dto.getIsbn());
        book.setPrice(dto.getPrice());
        book.setTotalCopies(dto.getTotalCopies());
        book.setAvailableCopies(dto.getAvailableCopies());
        book.setCoverImage(dto.getCoverImage());
        Category cat = categoryRepo.findById(dto.getCategoryId()).orElse(null);
        Vendor ven = vendorRepo.findById(dto.getVendorId()).orElse(null);
        book.setCategory(cat);
        book.setVendor(ven);
        bookRepository.save(book);
    }

    @Transactional
    public void deleteBook(int id) {
        bookRepository.deleteById(id);
    }


    private BookDTO convertEntityToDto(Book book) {
        if (book == null) return null;
        BookDTO dto = new BookDTO();
        dto.setId(book.getId());
        dto.setTitle(book.getTitle());
        dto.setAuthor(book.getAuthor());
        dto.setIsbn(book.getIsbn());
        dto.setPrice(book.getPrice());
        dto.setTotalCopies(book.getTotalCopies());
        dto.setAvailableCopies(book.getAvailableCopies());
        dto.setCoverImage(book.getCoverImage());

        if(book.getCategory() != null) {
            dto.setCategoryId(book.getCategory().getId());
            dto.setCategoryName(book.getCategory().getName());
        }
        if(book.getVendor() != null) {
            dto.setVendorId(book.getVendor().getId());
            dto.setVendorName(book.getVendor().getName());
        }
        return dto;
    }
}