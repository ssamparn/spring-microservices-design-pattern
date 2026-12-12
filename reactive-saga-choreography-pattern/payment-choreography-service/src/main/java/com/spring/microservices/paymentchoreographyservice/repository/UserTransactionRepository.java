package com.spring.microservices.paymentchoreographyservice.repository;

import com.spring.microservices.paymentchoreographyservice.entity.UserTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface UserTransactionRepository extends JpaRepository<UserTransaction, UUID> {

}
