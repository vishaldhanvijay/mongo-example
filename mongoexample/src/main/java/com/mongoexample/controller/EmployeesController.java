package com.mongoexample.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mongoexample.dto.RequestDto;
import com.mongoexample.dto.Response;
import com.mongoexample.dto.ResponseDto;
import com.mongoexample.dto.UpdateRequestDto;
import com.mongoexample.service.EmployeeService;

@RestController
@RequestMapping("/employees")
public class EmployeesController {
	@Autowired
	private EmployeeService employeeService;

	@PostMapping
	public ResponseEntity<Response> addEmployee(@RequestBody RequestDto requestDto) {

		ResponseDto responseDto = employeeService.addEmployee(requestDto);
		Response response = new Response();
		response.setStatusCode(201);
		response.setMessage("Employee added...");
		response.setData(responseDto);

		return new ResponseEntity<Response>(response, HttpStatus.CREATED);
	}

	@GetMapping
	public ResponseEntity<Response> getEmployee() {
		List<ResponseDto> res = employeeService.getAllEmployees();
		Response response = new Response();
		response.setStatusCode(201);
		response.setMessage("All Employees...");
		response.setData(res);
		return new ResponseEntity<Response>(response, HttpStatus.CREATED);

	}

	@GetMapping("/employee/{id}")
	public ResponseEntity<Response> getEmployeeById(@PathVariable Integer id) {
		ResponseDto res = employeeService.findById(id);
		Response response = new Response();
		response.setStatusCode(200);
		response.setMessage("Employee with id " + id + " is fetched");
		response.setData(res);
		return new ResponseEntity<Response>(response, HttpStatus.OK);
	}

	@PutMapping()
	public ResponseEntity<Response> updateEmployee(@RequestBody UpdateRequestDto req) {
		ResponseDto res = employeeService.updateEmployee(req);
		Response response = new Response();
		response.setStatusCode(200);
		response.setMessage("Employee with id " + req.getId() + " is updated.");
		response.setData(res);
		return new ResponseEntity<Response>(response, HttpStatus.OK);
	}

	@DeleteMapping("/employee/{id}")
	public ResponseEntity<Response> deleteEmployee(@PathVariable Integer id) {
		String res = employeeService.deleteEmployee(id);
		Response response = new Response();
		response.setStatusCode(200);
		response.setMessage("Employee with id " + id + " is deleted.");
		response.setData(res);
		return new ResponseEntity<Response>(response, HttpStatus.OK);
	}
}
