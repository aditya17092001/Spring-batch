package com.spring.batch.component;

import com.spring.batch.entity.Employee;
import org.springframework.batch.item.ItemProcessor;

public class EmployeeProcessor implements ItemProcessor<Employee, Employee> {
    @Override
    public Employee process(Employee item) throws Exception {
        long salary = item.getSalary();

        if(salary >= 50000) return item;

        return null;
    }
}
