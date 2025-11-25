package com.vcube.order_service.respo;




import lombok.Data;
@Data
public class FoodRespo {
	private long id;
	private String name;
	private int price;
	private RestaurantRespo restaurant;
}
