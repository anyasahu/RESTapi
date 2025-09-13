package coding.learningRESTAPIs.service;

import java.util.List;
import java.util.Map;

//import coding.learningRESTAPIs.controller.object;
import coding.learningRESTAPIs.dto.AddStudentRequestDto;
import coding.learningRESTAPIs.dto.StudentDto;

public interface StudentService {
	List<StudentDto> getAllStudent();

	List<StudentDto> getAllStudents();


	StudentDto getStudentById(Long id);

	StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto);

	void deleteStudentById(Long id);

	StudentDto changeStudent(Long id,AddStudentRequestDto addStudentRequestDto);
		
	StudentDto EditStudent(Long id, Map<String,Object> updates);

	
	
}
