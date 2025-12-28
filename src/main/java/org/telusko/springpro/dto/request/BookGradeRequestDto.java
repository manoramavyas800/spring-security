package org.telusko.springpro.dto.request;

import lombok.*;


@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class BookGradeRequestDto {
    private Long id;
    private Long bookId;
    private Long gradeId;



}
