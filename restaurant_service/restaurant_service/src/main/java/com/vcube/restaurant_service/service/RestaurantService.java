package com.vcube.restaurant_service.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vcube.restaurant_service.model.FoodModel;
import com.vcube.restaurant_service.model.RestaurantModel;
import com.vcube.restaurant_service.repo.FoodOrderRepo;
import com.vcube.restaurant_service.repo.RestaurantRepo;

@Service
public class RestaurantService {
	@Autowired
	RestaurantRepo restaurantRepo;

	@Autowired
	FoodOrderRepo foodOrderRepo;

	public RestaurantModel createRestaurant(RestaurantModel res) {

		return restaurantRepo.save(res);
	}

	public FoodModel createFood(FoodModel food) {

		RestaurantModel rest = restaurantRepo.findById(food.getRestaurant().getId())
				.orElseThrow(() -> new RuntimeException("not found res by id"));
//		food.setRestaurant(rest);
		return foodOrderRepo.save(food);
	}

	public List<FoodModel> GetItemsByRestaurantId(long id) {

		return foodOrderRepo.findByRestaurantId(id);
	}
	
	public List<RestaurantModel> getAllRestaurants(){
		return restaurantRepo.findAll();
	}
	public Optional<RestaurantModel> getRestaurantById(long id){
		return restaurantRepo.findById(id);
	}
	
	

}
