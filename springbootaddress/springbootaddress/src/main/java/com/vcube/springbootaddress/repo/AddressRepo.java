package com.vcube.springbootaddress.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.web.bind.annotation.PathVariable;

import com.vcube.springbootaddress.model.AddressModel;

public interface AddressRepo extends JpaRepository<AddressModel, Integer>{
 @Query(nativeQuery=true, value="select a.id ,a.city,a.state from employee5 as e join address5 as a on e.eid=a.id where eid=:id")
 Optional<AddressModel> getEmployeeByAddressId(@PathVariable("id") int id);
 
 

}
