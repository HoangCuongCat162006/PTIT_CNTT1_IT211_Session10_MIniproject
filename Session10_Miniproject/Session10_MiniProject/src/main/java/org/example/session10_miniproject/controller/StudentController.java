package org.example.session10_miniproject.controller;

import org.example.session10_miniproject.entity.Student;
import org.example.session10_miniproject.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;


@RestController
@RequestMapping("/api/students")
public class StudentController {
    @Autowired
    private StudentRepository repo;

    //get all
    @GetMapping
    public ResponseEntity<List<Student>> getAll(){
        return ResponseEntity.ok(repo.findAll());
    }

    //get by id
    @GetMapping("/{id}")
    public ResponseEntity<Student> getById(Long id){
        return ResponseEntity.ok(repo.findById(id).get());
    }

    //post
    @GetMapping("{/id}")
    public ResponseEntity<Student> getById(Student student){
        return ResponseEntity.ok(repo.save(student));
    }

    //PUT
    @GetMapping("/{id}")
    public ResponseEntity<Student> update(@PathVariable Long id, @RequestBody Student student){
        if(!repo.existsById(id)){
            return ResponseEntity.notFound().build();
        }
        student.setId(id);
        return ResponseEntity.ok(repo.save(student));
    }

    //patch

    //delete
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        if(!repo.existsById(id)){
            return ResponseEntity.notFound().build();
        }
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }



}
