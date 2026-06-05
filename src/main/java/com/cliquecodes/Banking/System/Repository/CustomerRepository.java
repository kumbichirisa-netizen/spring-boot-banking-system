package com.cliquecodes.Banking.System.Repository;

import com.cliquecodes.Banking.System.Entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository
        extends JpaRepository<Customer, Long> {
}
