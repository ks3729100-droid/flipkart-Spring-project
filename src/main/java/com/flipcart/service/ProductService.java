package com.flipcart.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.flipcart.entity.ProductEntity;
import com.flipcart.repository.ProductRepository;
import com.flipcart.request.ProductRequest;
import com.flipcart.response.ProductResponse;

@Service
public class ProductService {

	@Autowired
	ProductRepository repository;

	public ProductResponse createProduct(ProductRequest request) {
		ProductEntity product = new ProductEntity();

		product.setProduct_Name(request.getProduct_Name());
		product.setPrice(request.getPrice());
		product.setQuantity(request.getQuantity());
		product.setMfd(request.getMfd());
		product.setExpry(request.getExpry());
		product.setDiscription(request.getDiscription());

		System.out.println("Product is get-created.....!");

		ProductEntity res = repository.save(product);

		// it return the product information from the databse
		ProductResponse response = new ProductResponse();
		// here we are getting product one by one from database
		response.setProduct_Id(res.getProduct_Id());
		response.setProduct_Name(res.getProduct_Name());
		response.setPrice(res.getPrice());
		response.setQuantity(res.getQuantity());
		response.setMfd(res.getMfd());
		response.setExpry(res.getExpry());
		response.setDiscription(res.getDiscription());

		return response;

	}

	public String deleteProduct(long id) {
		repository.deleteById(id);
		Optional<ProductEntity> result = repository.findById(id);

		if (result.isPresent()) {
			System.out.println("Find product not got deleted:");
			return " product not got deleted:";
		} else {
			System.out.println("Find product  got delete......");
			return "product  got deleted";
		}

	}

	public ProductEntity getProductById(long id) {
		return repository.findById(id).orElse(null);
	}

	public String updateProduct(long id, ProductEntity product) {

		ProductEntity existingProduct = repository.findById(id).orElse(null);

		if (existingProduct != null) {

			existingProduct.setProduct_Name(product.getProduct_Name());
			existingProduct.setPrice(product.getPrice());
			existingProduct.setQuantity(product.getQuantity());
			existingProduct.setMfd(product.getMfd());
			existingProduct.setExpry(product.getExpry());
			existingProduct.setDiscription(product.getDiscription());

			repository.save(existingProduct);

			return "Product Updated Successfully";
		}

		return "Product Not Found";
	}
}
