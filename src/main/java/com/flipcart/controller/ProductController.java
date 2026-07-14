package com.flipcart.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.flipcart.entity.ProductEntity;
import com.flipcart.request.ProductRequest;
import com.flipcart.response.ProductResponse;
import com.flipcart.service.ProductService;

@RestController
@RequestMapping("products")
public class ProductController {
	
	@Autowired
	ProductService service;
	
	@PostMapping("product")
	
	public ProductResponse saveProduct(@RequestBody ProductRequest request)
	{
		ProductResponse result = service.createProduct(request);
		
		return  result;
	}
	
	@PostMapping("delete")
	public String deleteProduct(@RequestParam("product_Id")long id)
			
	{
		return service.deleteProduct(id);
	}
	

    // Get Product By Id
    @GetMapping("/{id}")
    public ProductEntity getProductById(@PathVariable long id) {
        return service.getProductById(id);
    }

    // Update Product
    @PutMapping("/update/{id}")
    public String updateProduct(@PathVariable long id,
                                @RequestBody ProductEntity product) {

        return service.updateProduct(id, product);
    }
    
   
}