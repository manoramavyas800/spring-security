package org.telusko.springpro.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.telusko.springpro.Service.BookService;
import org.telusko.springpro.dto.request.BookRequestDto;
import org.telusko.springpro.dto.response.BookResponseDto;

import java.util.List;

@RequestMapping("book")
@RestController
public class BookController {
    @Autowired
    public BookService bookService;
    @PostMapping("/pustak")
    public String add(@RequestBody BookRequestDto bookRequestDto){

        return bookService.add(bookRequestDto);
    }

    @GetMapping("/pustak-data")
    public List<BookResponseDto> getall(){
        return bookService.getall();
    }

    @GetMapping("/book/{id}")
    public BookResponseDto getById(@PathVariable int id){
        return bookService.getById(id);
    }

    @DeleteMapping("/book/{id}")
    public void delete(@PathVariable int id){
        bookService.delete(id);
    }
    @PutMapping("/book/{id}")
    public String update(@PathVariable int id, @RequestBody BookRequestDto bookRequestDto){
        return bookService.update(id, bookRequestDto);
    }
    @PatchMapping("/pustak/{id}")
    public String patch(@PathVariable int id, @RequestBody BookRequestDto bookRequestDto){
        return bookService.patch(id, bookRequestDto);
    }


}
