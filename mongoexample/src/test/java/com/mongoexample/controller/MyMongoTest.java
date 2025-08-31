package com.mongoexample.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mongoexample.dto.RequestDto;
import com.mongoexample.dto.ResponseDto;
import com.mongoexample.service.EmployeeService;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class MyMongoTest {
	@Autowired
	private EmployeeService employeeService;
	private final ObjectMapper objectMapper = new ObjectMapper();
	@Test
	public void addEmployeeTest() throws JsonMappingException, JsonProcessingException {
		 String json = """
	                {
	                  "name": "Ananya Sharma",
	                  "age": 32,
	                  "phone": 9123456789,
	                  "address": "45, Lake View Apartments, Bengaluru, Karnataka",
	                  "email": "ananya.sharma@example.com"
	                }
	                """;
	        RequestDto requestDto = objectMapper.readValue(json, RequestDto.class);
	        ResponseDto responseDto = employeeService.addEmployee(requestDto);
	        assertNotNull(responseDto);
	        assertEquals("Ananya Sharma", responseDto.getName());
	}

}
