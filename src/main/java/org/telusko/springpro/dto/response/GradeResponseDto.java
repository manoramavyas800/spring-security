package org.telusko.springpro.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class GradeResponseDto {
    private Long id;
    private String grade;
}
