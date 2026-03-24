package com.sanchitp.dev.Pagination_Sorting_Filtering.specification;

import com.sanchitp.dev.Pagination_Sorting_Filtering.model.Employee;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.lang.Nullable;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class EmployeeSpecification {

    /**
     * When you have to applied in oneSearch
     * @param search - search criteria
     * @return Pageable Employee list which match to search
     */
    public static Specification<Employee> getSpecificationInOneSearch(String search){
        return new Specification<Employee>() {
            @Nullable
            @Override
            public Predicate toPredicate(Root<Employee> root, @Nullable CriteriaQuery<?> query, CriteriaBuilder criteriaBuilder) {
                 if (search == null || search.isEmpty()){
                     criteriaBuilder.conjunction();
                 }

                List<Predicate> list = new ArrayList<>();

                 list.add(criteriaBuilder.like(root.get("name"),"%" + search + "%"));
                 list.add(criteriaBuilder.like(root.get("dept"),"%" + search + "%"));

                 return criteriaBuilder.or(list.toArray(new Predicate[0]));

            }
        };
    }

    /**
     * When the Search bar are different
     * @param id - Emp Id
     * @param name - Emp Name
     * @param department - Emp department
     * @param startDate - Start Date of Joining filed
     * @param endDate - End Date of  Joining files
     * @return Pageable Employee list which match to search
     */
    public static Specification<Employee> getSpecification(Long id,String name,String department,Date startDate, Date endDate){
        return new Specification<Employee>() {
            @Nullable
            @Override
            public Predicate toPredicate(Root<Employee> root, @Nullable CriteriaQuery<?> query, CriteriaBuilder criteriaBuilder) {

                List<Predicate> list = new ArrayList<>();

                if (name != null && !name.isEmpty()){
                    list.add(criteriaBuilder.equal(root.get("name"),name));
                }
                if (id != null){
                    list.add(criteriaBuilder.equal(root.get("id"),id));
                }
                if (department != null && !department.isEmpty()){
                    list.add(criteriaBuilder.equal(root.get("department"),department));
                }
                if (startDate != null && endDate != null){
                    list.add(criteriaBuilder.and(
                            criteriaBuilder.lessThanOrEqualTo(root.get("joiningDate"),endDate),
                            criteriaBuilder.greaterThanOrEqualTo(root.get("joiningdate"),startDate)
                    ));
                }

                return criteriaBuilder.or(list.toArray(new Predicate[0]));

            }
        };
    }
}

