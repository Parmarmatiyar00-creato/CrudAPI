package com.example.CrudAPI.Controller;

import com.example.CrudAPI.DTO.AddStudentDto;
import com.example.CrudAPI.DTO.Studentdto;
import com.example.CrudAPI.Services.Services;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
public class Controllers {
    private final Services services;

    @GetMapping("/students")
    public ResponseEntity<List<Studentdto>> getAll(){
        return ResponseEntity.status(HttpStatus.OK).body(services.getAllStudents());
    }

    @GetMapping("/student/{id}")
    public ResponseEntity<Studentdto> getStudentById(@PathVariable("id") Long studentId){
        return ResponseEntity.ok(services.getById(studentId));
    }

    @PostMapping("/add")
    public ResponseEntity<Studentdto> createNewStudent(@RequestBody @Valid AddStudentDto addStudentDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(services.addStudent(addStudentDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudentById(@PathVariable Long id){
        services.deleteStudentWithId(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Studentdto> updateStudent(@PathVariable Long id, @RequestBody @Valid AddStudentDto addStudentDto){
        return ResponseEntity.ok(services.modifyStudent(id, addStudentDto));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Studentdto> updatePartially(@PathVariable Long id, @RequestBody Map<String, Object> updates){
        return ResponseEntity.ok(services.updatePartiallyToStudent(id, updates));
    }
}
