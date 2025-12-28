package org.telusko.springpro.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.telusko.springpro.entity.Grade;

public interface GradeRepository extends JpaRepository<Grade, Long> {
}
