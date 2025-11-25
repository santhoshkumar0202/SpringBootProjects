package com.vcube.order_service.service;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vcube.order_service.config.RestuarantClient;
import com.vcube.order_service.model.OrderModel;
import com.vcube.order_service.repo.OrderRepository;
import com.vcube.order_service.respo.FoodRespo;
import com.vcube.order_service.respo.OrderRespo;
import com.vcube.order_service.respo.RestaurantRespo;

@Service
public class OrderService {

	@Autowired
	ModelMapper mapper;

	@Autowired
	RestuarantClient restuarantClient;

	@Autowired
	OrderRepository orderRepository;
// logger from maven
	public static final Logger logger = LogManager.getLogger(OrderService.class);

	public OrderRespo getOrderDetails(long id) {

		OrderModel orderdetails = orderRepository.findById(id).orElseThrow(() -> new RuntimeException("not found"));

		
		RestaurantRespo rs = mapper.map(restuarantClient.getrestuarantById(orderdetails.getRestaurantid()),
				RestaurantRespo.class);
// 
		FoodRespo fd = mapper.map(restuarantClient.findByRestaurandId(orderdetails.getRestaurantid()).stream()
				.filter((item) -> item.getId() == orderdetails.getItemid()).findFirst(), FoodRespo.class);
		doSomething();
		logger.info(fd.toString() + "  **** fd");
		return new OrderRespo(orderdetails.getId(), fd, rs);

	}

	public void doSomething() {
		logger.info("This is an info message");
		logger.debug("This is a debug message");
		logger.error("This is an error message");
	}

}
