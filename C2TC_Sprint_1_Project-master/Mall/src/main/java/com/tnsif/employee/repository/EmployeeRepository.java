

package com.tnsif.employee.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tnsif.employee.entity.Employee;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

    // Example of custom finder methods
    // List<Employee> findByDepartment(String department);
    // Employee findByEmail(String email);
}
