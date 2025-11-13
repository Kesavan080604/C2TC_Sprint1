//package com.tnsif.employee.service;
//
//
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//import java.util.List;
//import java.util.Optional;
//
//import com.tnsif.employee.entity.Mall;
//import com.tnsif.employee.repository.MallRepository;
//
//@Service
//public class MallService {
//
//    @Autowired
////    private MallRepository mallRepository;
//
//    // Create or Update Mall
//    public Mall saveMall(Mall mall) {
//        return mallRepository.save(mall);
//    }
//
//    // Get all Malls
//    public List<Mall> getAllMalls() {
//        return mallRepository.findAll();
//    }
//
//    // Get Mall by ID
//    public Optional<Mall> getMallById(Long id) {
//        return mallRepository.findById(id);
//    }
//
//    // Delete Mall by ID
//    public void deleteMall(Long id) {
//        mallRepository.deleteById(id);
//    }
//}
//





package com.tnsif.employee.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tnsif.employee.entity.Employee;
import com.tnsif.employee.repository.EmployeeRepository;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    public Employee getEmployeeById(int employeeId) {
        Optional<Employee> employee = employeeRepository.findById(employeeId);
        return employee.orElse(null);
    }

    public void addEmployee(Employee employee) {
        employeeRepository.save(employee);
    }

    public void updateEmployee(Employee employee) {
        employeeRepository.save(employee);
    }

    public void deleteEmployee(int employeeId) {
        employeeRepository.deleteById(employeeId);
    }
}
