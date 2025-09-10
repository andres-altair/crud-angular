package com.andres.crud_angular.services;

import com.andres.crud_angular.entities.Customer;

import java.util.List;

/**
 * interface
 */
public interface ICustomerService {
    /**
     *
     * @param customer
     * @return
     */
     Customer save(Customer customer);
     Customer findCustomerById(long id);
     List<Customer> findAllCustomers();
     boolean deleteCustomerById(long id);
     Customer updateCustomer(Customer customer);

}
