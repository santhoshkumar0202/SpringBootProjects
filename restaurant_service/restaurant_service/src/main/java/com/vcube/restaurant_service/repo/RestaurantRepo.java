package com.vcube.restaurant_service.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vcube.restaurant_service.model.RestaurantModel;

@Repository
public interface RestaurantRepo extends JpaRepository<RestaurantModel, Long> {

}
