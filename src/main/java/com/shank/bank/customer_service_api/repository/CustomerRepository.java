package com.shank.bank.customer_service_api.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import com.shank.bank.customer_service_api.entity.Customer;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, UUID> {

    @Query(value = "SELECT * FROM customer WHERE customer_id=?1", nativeQuery = true)
    public Optional<Customer> customerFindById(UUID uuid);

    @Query(value = "SELECT * FROM customer WHERE email=?1", nativeQuery = true)
    public Optional<Customer> CustomerFindByUsername(String email);

    @Query(value = "SELECT * FROM customer WHERE email Like?1 OR first_name LIKE?1 OR last_name Like?1", nativeQuery = true)
    public List<Customer> searchAllCustomers(String searchText, Pageable pageable);

    @Query(value = "SELECT COUNT(*) FROM customer WHERE email Like?1 OR first_name LIKE?1 OR last_name Like?1", nativeQuery = true)
    public Long countAll(String searchText);
}
