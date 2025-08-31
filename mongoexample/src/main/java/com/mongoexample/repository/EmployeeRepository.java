package com.mongoexample.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.mongoexample.entity.Employee;

public interface EmployeeRepository extends MongoRepository<Employee, Integer> {

}
