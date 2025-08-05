package com.gof.angular.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.gof.angular.model.Address;

@Repository
public interface AddressRepository extends JpaRepository<Address, Long>{

}
