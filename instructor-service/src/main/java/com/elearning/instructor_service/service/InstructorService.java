package com.elearning.instructor_service.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.elearning.instructor_service.entity.Instructor;
import com.elearning.instructor_service.repository.InstructorRepository;

@Service
public class InstructorService {
	  private final InstructorRepository instructorRepository;
	  
	  public InstructorService(InstructorRepository instructorRepository) {
		  this.instructorRepository=instructorRepository;
	  }
	  
	  public Instructor addInstructor(Instructor instructor) {
	        return instructorRepository.save(instructor);
	    }
	  
	  public List<Instructor> getAllInstructors() {
	        return instructorRepository.findAll();
	    }
	  

}
