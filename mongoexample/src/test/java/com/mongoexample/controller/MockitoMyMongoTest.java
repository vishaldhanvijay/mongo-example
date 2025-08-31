package com.mongoexample.controller;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mongoexample.dto.RequestDto;
import com.mongoexample.dto.ResponseDto;
import com.mongoexample.service.EmployeeService;

@SpringBootTest
@AutoConfigureMockMvc
public class MockitoMyMongoTest {
	@Autowired
	private MockMvc mockMvc;
	@Autowired
	private ObjectMapper objectMapper;
	@Mock
	private EmployeeService employeeService;

	@BeforeEach
	void setup() {
		MockitoAnnotations.openMocks(this);
	}

	@Test
	public void MockitoAddEmployeeTest() throws Exception {

		String json = """
				{
				  "name": "Ananya Sharma",
				  "age": 28,
				  "email": "ananya@example.com"
				}
				""";

		RequestDto requestDto = objectMapper.readValue(json, RequestDto.class);
		ResponseDto responseDto = new ResponseDto();
		responseDto.setName("Ananya Sharma");
		responseDto.setAge(30);
		when(employeeService.addEmployee(requestDto)).thenReturn(responseDto);

		// Perform POST request and verify
		mockMvc.perform(post("/employees") // Replace with your actual endpoint
				.contentType(MediaType.APPLICATION_JSON).content(json)).andExpect(status().isCreated())
				.andExpect(jsonPath("$.statusCode").value(201))
				.andExpect(jsonPath("$.message").value("Employee added..."))
				.andExpect(jsonPath("$.data.name").value("Ananya Sharma")).andExpect(jsonPath("$.data.age").value(28));

	}
}
