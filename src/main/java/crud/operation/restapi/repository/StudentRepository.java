package crud.operation.restapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import crud.operation.restapi.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Integer>{

}
