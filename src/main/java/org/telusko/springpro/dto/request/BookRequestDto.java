package org.telusko.springpro.dto.request;


import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder

public class BookRequestDto {
    private Long id;
    private String title;
    private String author;
    private String publisher;
    private Double price;

}
