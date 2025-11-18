package com.example.CrudAPI.Services;


import com.example.CrudAPI.DTO.AddStudentDto;
import com.example.CrudAPI.DTO.Studentdto;
import com.example.CrudAPI.Entity.Student;
import com.example.CrudAPI.Repository.StudentRepo;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class Services {
    private final StudentRepo repo;

    private final ModelMapper mapper; //model mapper object bean for automatic mapping when similar fields

    public List<Studentdto> getAllStudents() {
        List<Student> students = repo.findAll();
        List<Studentdto> studentdtos = students
                .stream()
                .map(student-> new Studentdto(student.getId(), student.getName(), student.getEmail())).toList();
        return studentdtos;
    }

    public Studentdto getById(Long studentId) {
        Student student = repo.findById(studentId)
                .orElseThrow(()->new IllegalArgumentException("Student not found by the provided id"));

        return mapper.map(student, Studentdto.class);

//        OR
//        Create a StudentDTO and map the properties from the Student entity
//        StudentDTO studentDTO = new StudentDTO();
//        studentDTO.setId(student.getId());
//        studentDTO.setName(student.getName());
//        studentDTO.setEmail(student.getEmail());
//        return StudentDTO;
    }

    public Studentdto addStudent(AddStudentDto addStudentDto) {
        Student newStudent = new Student();
        //manually mapping to suitable Student class to save
        newStudent.setName(addStudentDto.getName());
        newStudent.setEmail(addStudentDto.getEmail());

        Student student = repo.save(newStudent);

        return mapper.map(student, Studentdto.class); //return via automatic mapping by modelMapper
    }

    public void deleteStudentWithId(Long id) {
        if(!repo.existsById(id)){
            throw new IllegalArgumentException("Student with provided id" + id + " not exist in DB");
        }
        repo.deleteById(id);
    }

    public Studentdto modifyStudent(Long id, AddStudentDto addStudentDto) {
        Student student = repo.findById(id)
                .orElseThrow(()->new IllegalArgumentException("Student not found"));
        mapper.map(addStudentDto, student); //we can map into class as well as object

        student = repo.save(student);
        return mapper.map(student, Studentdto.class);
    }

    public Studentdto updatePartiallyToStudent(Long id, Map<String, Object> updates) {
        Student student = repo.findById(id)
                .orElseThrow(()->new IllegalArgumentException("Student Not Found"));

        updates.forEach((field, value) ->{
            switch(field){
                case "name":
                    student.setName((String) value);
                    break;
                case "email":
                    student.setEmail((String) value);
                    break;
                default: throw new IllegalArgumentException("Field not supported");
            }
        });
        Student savedStudent = repo.save(student);
        return mapper.map(savedStudent, Studentdto.class);
    }
}
