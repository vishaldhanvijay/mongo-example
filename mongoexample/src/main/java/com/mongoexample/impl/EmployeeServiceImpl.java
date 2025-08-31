package com.mongoexample.impl;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mongoexample.dto.RequestDto;
import com.mongoexample.dto.ResponseDto;
import com.mongoexample.dto.UpdateRequestDto;
import com.mongoexample.entity.Employee;
import com.mongoexample.repository.EmployeeRepository;
import com.mongoexample.service.EmployeeService;
import com.mongoexample.service.SequenceGeneratorService;

@Service
public class EmployeeServiceImpl implements EmployeeService {

	String user = "dhanvijayvsl";
	@Autowired
	private EmployeeRepository employeeRepository;
	@Autowired
	private SequenceGeneratorService sequenceGenerator;

	@Override
	public ResponseDto addEmployee(RequestDto requestDto) {

		Employee emp = new Employee();
		BeanUtils.copyProperties(requestDto, emp);
		emp.setId(sequenceGenerator.generateSequence("employees"));

		emp.setCreatedBy(user);
		emp.setUpdatedBy(user);
		emp.setCreatedDate(new Date());
		emp.setUpdatedDate(new Date());
		Employee res = employeeRepository.save(emp);

		ResponseDto resDto = new ResponseDto();
		BeanUtils.copyProperties(res, resDto);

		return resDto;
	}

	@Override
	public List<ResponseDto> getAllEmployees() {
		List<Employee> list = employeeRepository.findAll();
		return list.stream().map(emp -> {
			ResponseDto dto = new ResponseDto();
			BeanUtils.copyProperties(emp, dto);
			return dto;
		}).toList();
	}

	@Override
	public ResponseDto findById(Integer id) {
		Optional<Employee> emp = employeeRepository.findById(id);
		if (emp.isPresent()) {
			ResponseDto resDto = new ResponseDto();
			BeanUtils.copyProperties(emp.get(), resDto);
			return resDto;
		} else {
			return null;
		}

	}

	@Override
	public ResponseDto updateEmployee(UpdateRequestDto req) {
		String user = "dhanvijayvsl";
		Optional<Employee> emp = employeeRepository.findById(req.getId());
		if (emp.isPresent()) {
			Employee employee = new Employee();
			BeanUtils.copyProperties(req, employee);
			employee.setCreatedBy(user);
			employee.setUpdatedBy(user);
			employee.setCreatedDate(new Date());
			employee.setUpdatedDate(new Date());
			Employee res = employeeRepository.save(employee);

			ResponseDto resDto = new ResponseDto();
			BeanUtils.copyProperties(res, resDto);

			return resDto;
		} else {
			return null;
		}
	}

	@Override
	public String deleteEmployee(Integer id) {
		Optional<Employee> emp = employeeRepository.findById(id);
		if (emp.isPresent()) {
			employeeRepository.delete(emp.get());
			return "Employee deleted successfully";
		} else {
			return "Employee not found";
		}
	}

}
