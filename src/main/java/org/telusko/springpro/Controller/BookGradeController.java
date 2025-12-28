package org.telusko.springpro.Controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.telusko.springpro.Service.BookGradeService;
import org.telusko.springpro.dao.BookGradeRepository;
import org.telusko.springpro.dto.request.BookGradeRequestDto;
import org.telusko.springpro.dto.response.BookGradeResponseDto;
import org.telusko.springpro.entity.BookGrade;

import java.util.List;


@RestController
@RequestMapping("/book-grade")
@RequiredArgsConstructor
public class BookGradeController {

    private final BookGradeService bookGradeService;

    @PostMapping("add-data")
    public BookGradeResponseDto add(@RequestBody BookGradeRequestDto dto) {
        return bookGradeService.add(dto);
    }

    @GetMapping("test")
    public List<BookGradeResponseDto> findAll() {
        return bookGradeService.findAll();
    }
}



