package org.telusko.springpro.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import org.telusko.springpro.entity.Books;

@Repository
public interface BookRepository extends JpaRepository<Books, Long> {
}
