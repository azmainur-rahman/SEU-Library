package bd.edu.seu.library.repository;

import bd.edu.seu.library.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Integer> {

    @Query("SELECT b FROM Book b WHERE " + "b.title LIKE %:keyword% OR " + "b.author LIKE %:keyword% OR " + "b.isbn LIKE %:keyword%")
    List<Book> searchBooks(String keyword);

    List<Book> findByAvailableCopiesLessThanOrderByAvailableCopiesAsc(int count);
}