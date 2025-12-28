package org.telusko.springpro.dto.response;

import lombok.*;
import org.telusko.springpro.entity.Books;

import java.util.Optional;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class BookResponseDto {
    private Long id;
    private String title;
    private String author;
    private String publisher;
    private Double price;


}
