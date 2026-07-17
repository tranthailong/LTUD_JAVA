package vn.edu.gdu.springjpalab.lap4.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vn.edu.gdu.springjpalab.lap4.entity.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
}