package com.andres.crud_angular.services;

import com.andres.crud_angular.entities.Customer;
import com.andres.crud_angular.exceptions.ResourceNotFoundException;
import com.andres.crud_angular.repositories.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerServiceImp implements ICustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    @Override
    public Customer save(Customer customer) {
        return customerRepository.save(customer);
    }

    @Override
    public Customer findCustomerById(long id) {
         Customer customer= customerRepository.findById(id).orElseThrow(
                 ()->{
                     throw new ResourceNotFoundException("Customer not found with id " + id);
                 }
         );
         return customer;
    }

    @Override
    public List<Customer> findAllCustomers() {
        return customerRepository.findAll();
    }

    @Override
    public Customer updateCustomer(Customer customer) {
        // Validamos existencia en el servicio
        if(customer.getId() == null || !customerRepository.existsById(customer.getId())) {
            return null;
        }
        return customerRepository.save(customer);
    }

    @Override
    public boolean deleteCustomerById(long id) {
        if(customerRepository.existsById(id)) {
            customerRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
