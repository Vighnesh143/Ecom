package com.example.Ecom.Controller;

import com.example.Ecom.Repository.ProductRepository;
import com.example.Ecom.Repository.ReviewRepository;
import com.example.Ecom.Repository.ServiceRepository;
import com.example.Ecom.model.Product;
import com.example.Ecom.model.Service;
import com.example.Ecom.model.Product;
import com.example.Ecom.model.Service;
import com.example.Ecom.model.Review;
import com.example.Ecom.Repository.ProductRepository;
import com.example.Ecom.Repository.ServiceRepository;
import com.example.Ecom.Repository.ReviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class HomeController {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private ServiceRepository serviceRepository;

    @Autowired
    private ReviewRepository reviewRepository;

    @GetMapping("/api/products")
    public List<Product> getProducts() {
        return productRepository.findAll();
    }

    @GetMapping("/api/services")
    public List<Service> getServices() {
        return serviceRepository.findAll();
    }

    @GetMapping("/api/reviews")
    public List<Review> getReviews() {
        return reviewRepository.findAll();
    }
}
