package com.vcube.order_service.config;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.vcube.restaurant_service.model.FoodModel;
import com.vcube.restaurant_service.model.RestaurantModel;

@FeignClient(name = "Restuarant-service", url = "http://localhost:8181/api/v1/restaurant")
public interface RestuarantClient {

	@GetMapping("/getRestaurantById/{id}")
	RestaurantModel getrestuarantById(@PathVariable("id") long id);

	@GetMapping("/findByRestaurantId/{id}")
	List<FoodModel> findByRestaurandId(@PathVariable("id") long id);

}
