package com.vcube.restaurant_service.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.restaurant_service.model.FoodModel;
import com.vcube.restaurant_service.model.RestaurantModel;
import com.vcube.restaurant_service.service.RestaurantService;

@RestController
@RequestMapping("/api/v1/restaurant")

public class RestaurantController {
	@Autowired
	RestaurantService restaurantService;

	@PostMapping("/createRestaurant")

	RestaurantModel createRestaurant(@RequestBody RestaurantModel res) {
		return restaurantService.createRestaurant(res);
	}

	@PostMapping("/addFoodItem")

	FoodModel createFoodItem(@RequestBody FoodModel food) {

		return restaurantService.createFood(food);
	}

	@GetMapping("findByRestaurantId/{id}")
	List<FoodModel> findByRestaurandId(@PathVariable("id") long id) {
		return restaurantService.GetItemsByRestaurantId(id);
	}

	@GetMapping("/findAllRestaurants")
	List<RestaurantModel> findAllRestaurants() {
		return restaurantService.getAllRestaurants();
	}
	
	@GetMapping ("/getRestaurantById/{id}")
	RestaurantModel getrestuarantById(@PathVariable("id") long id){
		
 RestaurantModel	res= restaurantService.getRestaurantById(id).orElseThrow(()->new RuntimeException("not found"));
		return res;
	}

}
