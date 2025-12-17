package bd.edu.seu.library.service;

import bd.edu.seu.library.model.Book;
import bd.edu.seu.library.model.BorrowTransaction;
import bd.edu.seu.library.model.Student;
import bd.edu.seu.library.model.Teacher;
import bd.edu.seu.library.repository.BookRepository;
import bd.edu.seu.library.repository.BorrowRepository;
import bd.edu.seu.library.repository.StudentRepository;
import bd.edu.seu.library.repository.TeacherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class BorrowService {

    @Autowired private BorrowRepository borrowRepo;
    @Autowired private BookRepository bookRepo;
    @Autowired private StudentRepository studentRepo;
    @Autowired private TeacherRepository teacherRepo;

    public List<BorrowTransaction> getAllTransactions() {
        return borrowRepo.findAll();
    }


    @Transactional
    public void issueBook(int bookId, Integer studentId, Integer teacherId, String dueDateStr) {
        Book book = bookRepo.findById(bookId).orElseThrow(() -> new RuntimeException("Book not found"));

        if (book.getAvailableCopies() <= 0) {
            throw new RuntimeException("Book is out of stock!");
        }

        BorrowTransaction transaction = new BorrowTransaction();
        transaction.setBook(book);
        transaction.setIssueDate(LocalDate.now());
        transaction.setDueDate(LocalDate.parse(dueDateStr));
        transaction.setStatus("ISSUED");


        if (studentId != null) {
            Student student = studentRepo.findById(studentId).orElse(null);
            transaction.setStudent(student);
        } else if (teacherId != null) {
            Teacher teacher = teacherRepo.findById(teacherId).orElse(null);
            transaction.setTeacher(teacher);
        }

        book.setAvailableCopies(book.getAvailableCopies() - 1);
        bookRepo.save(book);
        borrowRepo.save(transaction);
    }

    @Transactional
    public void returnBook(int transactionId) {
        BorrowTransaction transaction = borrowRepo.findById(transactionId).orElse(null);
        if (transaction != null && transaction.getStatus().equals("ISSUED")) {

            transaction.setReturnDate(LocalDate.now());
            transaction.setStatus("RETURNED");

            Book book = transaction.getBook();
            book.setAvailableCopies(book.getAvailableCopies() + 1);

            bookRepo.save(book);
            borrowRepo.save(transaction);
        }
    }
}