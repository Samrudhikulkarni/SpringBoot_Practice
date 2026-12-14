package com.example.springjdbc.springJDBCProj;

import com.example.springjdbc.springJDBCProj.model.FoodItem;
import com.example.springjdbc.springJDBCProj.service.FoodItemService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.List;

@SpringBootApplication
public class SpringJdbcProjApplication {

	public static void main(String[] args) {

		ApplicationContext context=SpringApplication.run(SpringJdbcProjApplication.class, args);

		FoodItem fd=context.getBean(FoodItem.class);
		fd.setFoodItemId(3);
		fd.setFoodItemName("Pizza");
		fd.setType("Junk Food");

		FoodItemService fs=context.getBean(FoodItemService.class);
		fs.addFoodItem(fd);

		List<FoodItem> items = fs.getAllFoodItem();
		items.forEach(System.out::println);

	}

}
