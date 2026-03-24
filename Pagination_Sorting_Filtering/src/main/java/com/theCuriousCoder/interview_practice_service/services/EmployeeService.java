package com.theCuriousCoder.interview_practice_service.services;

import com.theCuriousCoder.interview_practice_service.model.Employee;
import com.theCuriousCoder.interview_practice_service.repository.EmployeeRepository;
import com.theCuriousCoder.interview_practice_service.specification.EmployeeSpecification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class EmployeeService {
    @Autowired
    private EmployeeRepository employeeRepository;

    /**
     * When you have to apply a sorting filtering in single search bar
     * @param pageable - Pageable Search
     * @param search - Search Filed
     * @return Pageable response
     */
    public List<Employee> fetchAllEmployeesInOneSearch(Pageable pageable, String search) {
//        if(search==null) {
//            return employeeRepository.findAll(pageable).getContent();
//        } else {
//            return employeeRepository.findByName(search, pageable).getContent();
//        }

        Specification<Employee> spec = EmployeeSpecification.getSpecificationInOneSearch(search);
        return employeeRepository.findAll(spec,pageable).getContent();
    }

    /**
     * When you have to apply a sorting filtering in multiple search bar
     */
    public List<Employee> fetchAllEmployees(Pageable pageable, Long id, String name, String department, Date startDate, Date endDate) {
//        if(search==null) {
//            return employeeRepository.findAll(pageable).getContent();
//        } else {
//            return employeeRepository.findByName(search, pageable).getContent();
//        }

        Specification<Employee> spec = EmployeeSpecification.getSpecification(id,name,department,startDate,endDate);
        return employeeRepository.findAll(spec,pageable).getContent();
    }
}
