package com.vcube.order_service.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vcube.order_service.model.OrderModel;

public interface OrderRepository extends JpaRepository<OrderModel, Long> {

}
