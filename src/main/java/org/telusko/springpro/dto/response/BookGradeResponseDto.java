package org.telusko.springpro.dto.response;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookGradeResponseDto {
    private Long id;
    private Long bookId;
    private String bookTitle;
    private String gradeName;
    private Long gradeId;
}

