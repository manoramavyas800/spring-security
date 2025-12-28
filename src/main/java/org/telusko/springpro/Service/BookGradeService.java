package org.telusko.springpro.Service;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.telusko.springpro.dao.BookGradeRepository;
import org.telusko.springpro.dao.BookRepository;
import org.telusko.springpro.dao.GradeRepository;
import org.telusko.springpro.dto.request.BookGradeRequestDto;
import org.telusko.springpro.dto.response.BookGradeResponseDto;
import org.telusko.springpro.entity.BookGrade;
import org.telusko.springpro.entity.Books;
import org.telusko.springpro.entity.Grade;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BookGradeService {

    private final BookGradeRepository bookGradeRepository;
    private final BookRepository bookRepository;
    private final GradeRepository gradeRepository;

    public BookGradeResponseDto add(BookGradeRequestDto dto) {

        Books book = bookRepository.findById(dto.getBookId())
                .orElseThrow(() -> new RuntimeException("Book not found"));

        Grade grade = gradeRepository.findById(dto.getGradeId())
                .orElseThrow(() -> new RuntimeException("Grade not found"));

        BookGrade bookGrade = BookGrade.builder()
                .book(book)
                .grade(grade)
                .build();

        BookGrade saved = bookGradeRepository.save(bookGrade);

        return toDto(saved);
    }

    public List<BookGradeResponseDto> findAll() {
        return bookGradeRepository.findAll()
                .stream()
                .map(this::toDto)
                .toList();
    }

    private BookGradeResponseDto toDto(BookGrade bg) {
        return BookGradeResponseDto.builder()
                .id(bg.getId())
                .bookId(bg.getBook().getId())
                .bookTitle(bg.getBook().getTitle())
                .gradeName(bg.getGrade().getName())
                .build();
    }
}


