package vn.edu.gdu.springjpalab.lap4.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.edu.gdu.springjpalab.lap4.entity.Course;
import vn.edu.gdu.springjpalab.lap4.entity.Student;
import vn.edu.gdu.springjpalab.lap4.repository.CourseRepository;
import vn.edu.gdu.springjpalab.lap4.repository.StudentRepository;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentRepository studentRepository;

    @Autowired
    private CourseRepository courseRepository; // Thêm repo này để làm tính năng đăng ký môn học của Lab 5

    // Constructor Injection cho StudentRepository
    public StudentController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // --- CÁC CHỨC NĂNG CRUD CŨ CỦA LAB 4 (Được giữ nguyên hoàn hảo) ---

    @GetMapping
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable Long id) {
        Optional<Student> student = studentRepository.findById(id);
        return student.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Student> createStudent(@RequestBody Student student) {
        Student savedStudent = studentRepository.save(student);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedStudent);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long id, @RequestBody Student studentDetails) {
        Optional<Student> existingStudent = studentRepository.findById(id);
        if (existingStudent.isPresent()) {
            Student student = existingStudent.get();
            student.setStudentCode(studentDetails.getStudentCode());
            student.setFullName(studentDetails.getFullName());
            student.setEmail(studentDetails.getEmail());
            student.setGpa(studentDetails.getGpa());
            student.setEnrollmentDate(studentDetails.getEnrollmentDate());

            Student updatedStudent = studentRepository.save(student);
            return ResponseEntity.ok(updatedStudent);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        if (studentRepository.existsById(id)) {
            studentRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    // --- CHỨC NĂNG MỚI: ĐĂNG KÝ HỌC PHẦN (Mục tiêu nâng cao của Lab 5) ---

    @PostMapping("/{studentId}/enroll/{courseId}")
    public ResponseEntity<String> enrollCourse(
            @PathVariable Long studentId,
            @PathVariable Long courseId) {

        Optional<Student> studentOpt = studentRepository.findById(studentId);
        Optional<Course> courseOpt = courseRepository.findById(courseId);

        if (studentOpt.isEmpty()) {
            return ResponseEntity.badRequest().body("Không tìm thấy sinh viên ID: " + studentId);
        }
        if (courseOpt.isEmpty()) {
            return ResponseEntity.badRequest().body("Không tìm thấy môn học ID: " + courseId);
        }

        Student student = studentOpt.get();
        Course course = courseOpt.get();

        // Gọi hàm tiện ích đăng ký liên kết nhiều - nhiều 2 chiều[cite: 1]
        student.enrollInCourse(course);
        studentRepository.save(student); // Lưu lại thông tin thay đổi vào bảng liên kết trung gian student_course[cite: 1]

        return ResponseEntity.ok("Sinh viên " + student.getFullName() + " đã đăng ký môn " + course.getTitle() + " thành công!");
    }
}