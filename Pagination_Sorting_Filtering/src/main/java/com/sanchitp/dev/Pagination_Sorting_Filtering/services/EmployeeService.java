package com.sanchitp.dev.Pagination_Sorting_Filtering.services;

import com.sanchitp.dev.Pagination_Sorting_Filtering.model.Employee;
import com.sanchitp.dev.Pagination_Sorting_Filtering.repository.EmployeeRepository;
import com.sanchitp.dev.Pagination_Sorting_Filtering.specification.EmployeeSpecification;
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
