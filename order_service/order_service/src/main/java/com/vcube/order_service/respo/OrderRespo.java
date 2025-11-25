package com.vcube.order_service.respo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderRespo {
long orderid;
FoodRespo foodRespo;
RestaurantRespo restaurantRespo;
}
