package com.sadique.ideagen2.dao;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.sadique.ideagen2.model.Customer;

public interface CustomerRepository extends MongoRepository<Customer, String> {

    public Customer findByFirstName(String firstName);
    public List<Customer> findByLastName(String lastName);

}