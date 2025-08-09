package com.demo.SpringBootProjectDemo.Controllers;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import model.ecommerce.category.category;

@RestController
public class CategoryController {

	private List<category> categories = new ArrayList<category>();
	
	
	@GetMapping("api/public/categories")
	public List<category> getCategories() {
		return categories;
	}
	
	
	@PostMapping("api/public/categories")
	public String addCategory(@RequestBody category category) {
		categories.add(category);
		return "Category added successfully";
	}
	
	
	

}
