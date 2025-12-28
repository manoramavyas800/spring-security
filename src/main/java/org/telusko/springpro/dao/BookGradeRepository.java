package org.telusko.springpro.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.telusko.springpro.entity.BookGrade;
@Repository
public interface BookGradeRepository extends JpaRepository<BookGrade, Long> {
}
