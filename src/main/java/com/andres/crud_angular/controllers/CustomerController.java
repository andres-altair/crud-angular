package com.andres.crud_angular.controllers;

import com.andres.crud_angular.entities.Customer;
import com.andres.crud_angular.services.ICustomerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customer")
@CrossOrigin(origins = "http://localhost:4200")
public class CustomerController {

    private final ICustomerService iCustomerService;

    public CustomerController(ICustomerService iCustomerService) {
        this.iCustomerService = iCustomerService;
    }

    @PostMapping("/saveCustomer")
    public ResponseEntity<?> saveCustomer(@RequestBody Customer customer){
        Customer savedCustomer = iCustomerService.save(customer);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedCustomer);
    }

    @GetMapping("/allCustomers")
    public ResponseEntity<List<Customer>> findAllCustomers(){
        return ResponseEntity.ok(iCustomerService.findAllCustomers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> findCustomerById(@PathVariable long id){
        Customer customer = iCustomerService.findCustomerById(id);
        if(customer == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(customer);
    }

    @PutMapping("/updateCustomer/{id}")
    public ResponseEntity<?> updateCustomer(@RequestBody Customer customer, @PathVariable long id){
        customer.setId(id);
        Customer updatedCustomer = iCustomerService.updateCustomer(customer);
        if(updatedCustomer == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updatedCustomer);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCustomer(@PathVariable long id){
        boolean deleted = iCustomerService.deleteCustomerById(id);
        if(!deleted) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}
