package com.vcube.restaurant_service.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="restaurant5")
public class RestaurantModel {
      @Id
      @GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
      @Column(nullable = false)
	private String name;

}
