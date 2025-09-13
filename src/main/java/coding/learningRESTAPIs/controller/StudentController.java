package coding.learningRESTAPIs.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import coding.learningRESTAPIs.dto.AddStudentRequestDto;
import coding.learningRESTAPIs.dto.StudentDto;
import coding.learningRESTAPIs.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/students")
public class StudentController {

	@Autowired
	private StudentService studentService;


	@GetMapping
	public ResponseEntity<List<StudentDto>> getStudent() { // studentDto is a class,method name
//	return ResponseEntity.status(HttpStatus.OK).body(studentService.getAllStudents());
		return ResponseEntity.ok(studentService.getAllStudent());
	}
	//@RequestParam

	@GetMapping("/{id}")
	public ResponseEntity<StudentDto> getStudentById(@PathVariable Long id) {
		return ResponseEntity.ok(studentService.getStudentById(id));
	}

	@PostMapping
	public ResponseEntity<StudentDto> createNewStudent(@RequestBody @Valid AddStudentRequestDto addStudentRequestDto) {
		return ResponseEntity.status(HttpStatus.CREATED).body(studentService.createNewStudent(addStudentRequestDto));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> DeleteStudent(@PathVariable Long id) {
		studentService.deleteStudentById(id);
		return ResponseEntity.noContent().build();
	}
	@PutMapping("/{id}")
	public ResponseEntity<StudentDto> changeStudent(@PathVariable Long id,
			@RequestBody @Valid AddStudentRequestDto addStudentRequestDto){
		return ResponseEntity.ok(studentService.changeStudent(id, addStudentRequestDto));
	}
	@PatchMapping("/{id}")
	public ResponseEntity<StudentDto> EditStudent(@PathVariable Long id, @RequestBody Map<String,Object> updates){
		return ResponseEntity.ok(studentService.EditStudent(id,updates));
	}
}
