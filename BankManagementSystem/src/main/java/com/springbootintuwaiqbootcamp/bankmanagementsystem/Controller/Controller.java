package com.springbootintuwaiqbootcamp.bankmanagementsystem.Controller;

import com.springbootintuwaiqbootcamp.bankmanagementsystem.Api.ApiResponse;
import com.springbootintuwaiqbootcamp.bankmanagementsystem.Model.Customer;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/bank")
public class Controller {

    private int nextID = 1;
    ArrayList<Customer> customers = new ArrayList<>();

    @PostMapping("/add")
    public ApiResponse addCustomer(@RequestBody Customer customer) {
        customer.setID(String.valueOf(nextID));
        customers.add(customer);
        nextID++;
        return new ApiResponse("Customer added");
    }

    @GetMapping("/get")
    public List<Customer> getAll() {
        return customers;
    }

    @PutMapping("/update/{index}")
    public ApiResponse updateCustomer(@PathVariable int index, @RequestBody Customer customer) {
        customer.setID(customers.get(index).getID());
        customers.set(index, customer);
        return new ApiResponse("Customer updated");
    }

    @DeleteMapping("/delete/{index}")
    public ApiResponse deleteCustomer(@PathVariable int index) {
        customers.remove(index);
        return new ApiResponse("Customer deleted");
    }


    @PutMapping("/deposit/{index}")
    public ApiResponse depositMoney(@PathVariable int index, @RequestBody double amount) {

        if (amount <= 0) {
            return new ApiResponse("Invalid amount");
        }

        customers.get(index).setBalance(customers.get(index).getBalance() + amount);

        return new ApiResponse("Deposit money successfully");
    }

    @PutMapping("/withdraw/{index}")
    public ApiResponse withDrawMoney(@PathVariable int index, @RequestBody double amount) {

        if (amount <= 0) {
            return new ApiResponse("Invalid amount");
        }

        if (amount > customers.get(index).getBalance()){
            return new ApiResponse("the amount larger than your account balance");
        }

        customers.get(index).setBalance(customers.get(index).getBalance() - amount);

        return new ApiResponse("Withdraw money successfully");
    }
}
