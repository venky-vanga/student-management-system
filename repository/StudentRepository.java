package com.example.studentmanagement.repository;



import org.springframework.data.jpa.repository.JpaRepository;
import com.example.studentmanagement.entity.Student;

public interface StudentRepository
        extends JpaRepository<Student, Long> {

    // it will creates the
    //save()

  //  findAll()

   // findById()

   // deleteById()

   // count()

}
