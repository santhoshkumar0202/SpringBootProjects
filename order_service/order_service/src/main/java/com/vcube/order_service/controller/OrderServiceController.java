package com.vcube.order_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.order_service.model.OrderModel;
import com.vcube.order_service.repo.OrderRepository;
import com.vcube.order_service.respo.OrderRespo;
import com.vcube.order_service.service.OrderService;

//import io.swagger.v3.oas.annotations.responses.ApiResponse;
//import io.swagger.v3.oas.annotations.responses.ApiResponses;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

@RestController
@RequestMapping("/api/order")

public class OrderServiceController {

@Autowired	
 OrderService orderService;
 
	@Autowired
	OrderRepository orderRepository;

	// swagger config or api /controller related details . in response
	@Operation(summary = "create order ", description = "order will be created ")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Order created successfully"),
			@ApiResponse(responseCode = "400", description = "Invalid order details") })
	@PostMapping("/createOrder")

	public OrderModel createOrder(@RequestBody OrderModel order_details) {

		return orderRepository.save(order_details);
	}
	
	
	
	@GetMapping("/getDetails/{id}")
	
	OrderRespo getOrderDetails(@PathVariable long id) {
		
		return  orderService.getOrderDetails(id);
	}

}
