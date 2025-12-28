package org.telusko.springpro.Controller;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.telusko.springpro.Service.GradeService;
import org.telusko.springpro.dto.request.GradeRequestDto;
import org.telusko.springpro.dto.response.GradeResponseDto;
import org.telusko.springpro.entity.Grade;

import java.util.List;

@RestController
@RequestMapping("/grades")
@RequiredArgsConstructor
public class GradeController {

        private final GradeService gradeService;

        @PostMapping("/add")
        public GradeRequestDto addGrade(@RequestBody GradeRequestDto gradeRequestDto) {
            return gradeService.addGrade(gradeRequestDto);
        }

        @GetMapping("/all")
        public List<GradeResponseDto> getAllGrades() {
            return gradeService.findAll();
        }

        @GetMapping("/{id}")
        public GradeResponseDto getGradeById(@PathVariable int id) {
            return gradeService.findById(id);
       }

       @PutMapping("/{id}")
        public Grade updateGrade(@PathVariable int id, @RequestBody Grade updatedGrade) {
            Grade grade = gradeService.findById(id);
            grade.setName(updatedGrade.getName());
            return gradeService.addGrade(grade);
        }



}


