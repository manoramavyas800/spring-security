package org.telusko.springpro.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.telusko.springpro.dao.BookRepository;
import org.telusko.springpro.dto.request.BookRequestDto;
import org.telusko.springpro.dto.response.BookResponseDto;
import org.telusko.springpro.entity.Books;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class BookService {
@Autowired
 BookRepository bookRepository;
    public String add(BookRequestDto bookRequestDto) {
        Books book = new Books();
        book.setAuthor(bookRequestDto.getAuthor());
        book.setTitle(bookRequestDto.getTitle());
        book.setPrice(bookRequestDto.getPrice());
        book.setPublisher(bookRequestDto.getPublisher());
        bookRepository.save(book);
        return "success";

    }

    public List<BookResponseDto> getall() {
        List<Books> kitabdata=new ArrayList<>();
        kitabdata.addAll(bookRepository.findAll()) ;
        List<BookResponseDto>kitabdtos=new ArrayList<>();

        kitabdata.forEach(e->{
            BookResponseDto kitabdto =new BookResponseDto();
            kitabdto.setId(e.getId());
            kitabdto.setAuthor(e.getAuthor());
            kitabdto.setTitle(e.getTitle());
            kitabdto.setPrice(e.getPrice());
            kitabdto.setPublisher(e.getPublisher());
            kitabdtos.add(kitabdto);
        });
        return kitabdtos;
    }

    public BookResponseDto getById(int id) {

        Books book = bookRepository.findById((long) id)
                .orElseThrow(() -> new RuntimeException("Book not found with id: " + id));

        BookResponseDto dto = new BookResponseDto();
        dto.setId(book.getId());
        dto.setAuthor(book.getAuthor());
        dto.setTitle(book.getTitle());
        dto.setPrice(book.getPrice());
        dto.setPublisher(book.getPublisher());

        return dto;
    }

    public String update(int id, BookRequestDto dto) {

        Books book = bookRepository.findById((long) id)
                .orElseThrow(() -> new RuntimeException("Book not found with id: " + id));

        // PUT = Replace all fields
        book.setAuthor(dto.getAuthor());
        book.setTitle(dto.getTitle());
        book.setPrice(dto.getPrice());
        book.setPublisher(dto.getPublisher());

        bookRepository.save(book);

        return "Book updated successfully!";
    }

    public String delete(int id) {
        bookRepository.deleteById((long) id);
        return "Book deleted successfully!";
    }
    public String patch(int id, BookRequestDto dto) {

        Books book = bookRepository.findById((long) id)
                .orElseThrow(() -> new RuntimeException("Book not found with id: " + id));
        if (dto.getAuthor() != null)
            book.setAuthor(dto.getAuthor());

        if (dto.getTitle() != null)
            book.setTitle(dto.getTitle());

        if (dto.getPrice() != null)
            book.setPrice(dto.getPrice());

        if (dto.getPublisher() != null)
            book.setPublisher(dto.getPublisher());

        bookRepository.save(book);

        return "Book partially updated successfully!";
    }



}
