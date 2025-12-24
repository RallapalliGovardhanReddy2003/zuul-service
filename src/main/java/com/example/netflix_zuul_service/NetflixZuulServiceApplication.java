package com.example.netflix_zuul_service;

import com.example.netflix_zuul_service.filter.ErrorFilter;
import com.example.netflix_zuul_service.filter.PostFilter;
import com.example.netflix_zuul_service.filter.PreFilter;
import com.example.netflix_zuul_service.filter.RouteFilter;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.netflix.zuul.EnableZuulProxy;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@EnableZuulProxy
@EnableDiscoveryClient

public class NetflixZuulServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(NetflixZuulServiceApplication.class, args);
	}

	@Bean
	public PreFilter preFilter() {
		return new PreFilter();
	}

	@Bean
	public PostFilter postFilter() {
		return new PostFilter();
	}

	@Bean
	public ErrorFilter errorFilter() {
		return new ErrorFilter();
	}

	@Bean
	public RouteFilter routeFilter() {
		return new RouteFilter();
	}
}
