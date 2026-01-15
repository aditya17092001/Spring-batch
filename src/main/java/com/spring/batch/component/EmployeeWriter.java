package com.spring.batch.component;

import com.spring.batch.entity.Employee;
import com.spring.batch.repository.EmployeeRepository;
import org.springframework.batch.item.Chunk;
import org.springframework.batch.item.ItemWriter;
import org.springframework.beans.factory.annotation.Autowired;

public class EmployeeWriter implements ItemWriter<Employee> {
    @Autowired
    private EmployeeRepository empRepo;

    @Override
    public void write(Chunk<? extends Employee> chunk) throws Exception {
        System.out.println("Thread Name : " + Thread.currentThread().getName());
        empRepo.saveAll(chunk.getItems());
    }
}
