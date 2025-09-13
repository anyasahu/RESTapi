package coding.learningRESTAPIs.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import coding.learningRESTAPIs.dto.AddStudentRequestDto;
import coding.learningRESTAPIs.dto.StudentDto;
import coding.learningRESTAPIs.entity.Student;
import coding.learningRESTAPIs.repository.StudentRepository;
import coding.learningRESTAPIs.service.StudentService;
import lombok.RequiredArgsConstructor;


@RequiredArgsConstructor
@Service
public class StudentServiceImpl implements StudentService{
	
	@Autowired
	private  StudentRepository stuRep;
	
	@Override
	public void deleteStudentById(Long id) {
		if(!stuRep.existsById(id)) {
			throw new IllegalArgumentException("Student id not found");
		}
		stuRep.deleteById(id);
		
	}

	@Override
	//in java memory not in the database
	public StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto) {
		 // Convert Request DTO → Entity
	Student newStudent= new Student();
		newStudent.setEmail(addStudentRequestDto.getEmail());
		newStudent.setName(addStudentRequestDto.getName());
		
		//to save entity in the database
		Student savedStudent=stuRep.save(newStudent);
		
		// Convert Entity → Response DTO
		StudentDto responseDto=new StudentDto(savedStudent.getId(),savedStudent.getName(),savedStudent.getEmail());
		return responseDto;
		
	
	}
	
	
	public StudentDto changeStudent(Long id,AddStudentRequestDto addStudentRequestDto) {
		Student student=stuRep.findById(id).orElseThrow(()->new IllegalArgumentException("Student not found"));
		//info from addStudentRequestdto to student(entity)
		Student newStudent=new Student();
		newStudent.setEmail(addStudentRequestDto.getEmail());
		newStudent.setName(addStudentRequestDto.getName());
		Student saveStudent=stuRep.save(newStudent);
		StudentDto responseDto=new StudentDto(saveStudent.getId(),saveStudent.getName(),saveStudent.getEmail());
		return responseDto;
	}
	public StudentDto EditStudent(Long id, Map<String, Object> updates) {
		Student student=stuRep.findById(id).orElseThrow(()->new IllegalArgumentException("Student not found"));
		updates.forEach((field,value) -> {
			switch(field) {
			case "name":
				student.setName((String)value);
				break;
			case "email":
				student.setEmail((String)value);
				break;
			default:
				throw new IllegalArgumentException("Field not supported");
				
			}
			
	});
		//to save entity in the database
				Student savedStudent=stuRep.save(student);
				
				// Convert Entity → Response DTO
				StudentDto responseDto=new StudentDto(savedStudent.getId(),savedStudent.getName(),savedStudent.getEmail());
				return responseDto;
	}

	@Override
	public List<StudentDto> getAllStudent() {
		List <Student> students = stuRep.findAll();
		//to map student to studentDto
		List<StudentDto> studentDtoList = new ArrayList<>();
		
		for(Student student : students) {
			StudentDto studentDto = new StudentDto(student.getId(),student.getName() ,student.getEmail());
			studentDtoList.add(studentDto);
			
		}
		
		return studentDtoList;
	}
	@Override
	public List<StudentDto> getAllStudents() {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public StudentDto getStudentById(Long id) {
		
		Student student=stuRep.findById(id).orElseThrow(()->new IllegalArgumentException("Student not found"));
		StudentDto returnDto=new StudentDto(student.getId(),student.getName(),student.getEmail());
		return returnDto;
	}
	
}
