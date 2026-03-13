package eiu.edu.vn.FinaExamDemo.repository;

import eiu.edu.vn.FinaExamDemo.model.Major;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MajorRepo extends JpaRepository<Major,Integer> {
}
