package com.mongoexample.service;

import java.util.List;

import com.mongoexample.dto.RequestDto;
import com.mongoexample.dto.ResponseDto;
import com.mongoexample.dto.UpdateRequestDto;

public interface EmployeeService {

	ResponseDto addEmployee(RequestDto requestDto);

	List<ResponseDto> getAllEmployees();

	ResponseDto findById(Integer id);

	ResponseDto updateEmployee(UpdateRequestDto req);

	String deleteEmployee(Integer id);

}
