package bd.edu.seu.library.repository;

import bd.edu.seu.library.model.BorrowTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface BorrowRepository extends JpaRepository<BorrowTransaction, Integer> {

    List<BorrowTransaction> findByStatus(String status);
}