package org.telusko.springpro.Service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.telusko.springpro.dao.GradeRepository;
import org.telusko.springpro.dto.request.GradeRequestDto;
import org.telusko.springpro.dto.response.GradeResponseDto;
import org.telusko.springpro.entity.Grade;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


@Service
@RequiredArgsConstructor
public class GradeService {

        private final GradeRepository gradeRepository;


    public GradeRequestDto addGrade(GradeRequestDto gradeRequestDto) {
        Grade grade=new Grade();
        grade.setName(gradeRequestDto.getGrade());
        gradeRepository.save(grade);
        return gradeRequestDto;


    }

    public List<GradeResponseDto> findAll() {
        List<Grade> grades=gradeRepository.findAll();
        List<GradeResponseDto> dtos=grades.stream().map(grade -> GradeResponseDto.builder()
                .id(grade.getId())
                .grade(grade.getName())
                .build()).toList();
        return dtos;



    }

    public GradeResponseDto findById(int id) {
        Optional<Grade> grade=gradeRepository.findById((long) id);
        GradeResponseDto gradeResponseDto= GradeResponseDto.builder().
                id(grade.get().getId())
                .grade(grade.get().getName())
                .build();
        return gradeResponseDto;

    }
}
