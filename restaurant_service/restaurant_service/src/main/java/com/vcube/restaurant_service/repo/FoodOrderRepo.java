package com.vcube.restaurant_service.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vcube.restaurant_service.model.FoodModel;

@Repository
public interface FoodOrderRepo extends JpaRepository<FoodModel, Long> {

	List<FoodModel> findByRestaurantId(long id);
}
