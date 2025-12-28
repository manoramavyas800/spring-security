package org.telusko.springpro.dto.request;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class GradeRequestDto {
    private Long id;
    private String grade;
}
