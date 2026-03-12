package com.example.sms.service;

import com.example.sms.model.Student;
import com.example.sms.repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepo repo;

    public List<Student> getAllStudents(){
        return repo.findAll();
    }

    public Student saveStudent(Student student){
        return repo.save(student);
    }

    public Student getStudentById(Long id){
        return repo.findById(id).orElse(null);
    }

    public Student updateStudent(Long id, Student studentDetails){
        Student student = repo.findById(id).orElse(null);

        if(student != null){
            student.setName(studentDetails.getName());
            student.setEmail(studentDetails.getEmail());
            student.setCourse(studentDetails.getCourse());
            return repo.save(student);
        }

        return null;
    }

    public void deleteStudent(Long id){
        repo.deleteById(id);
    }
}
