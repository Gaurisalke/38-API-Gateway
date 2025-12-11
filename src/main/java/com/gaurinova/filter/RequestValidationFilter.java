package com.gaurinova.filter;

import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;

import reactor.core.publisher.Mono;

@Component
public class RequestValidationFilter implements GlobalFilter
{

	@Override
	public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) 
	{
		System.out.println("filter() called....");
		
		// Logic to validate request
		
		/*
		 * ServerHttpRequest request = exchange.getRequest();
		 * 
		 * HttpHeaders headers = request.getHeaders();
		 * 
		 * Set<String> keySet = headers.keySet();
		 * 
		 * if(!keySet.contains("SecretToken")) throw new
		 * RuntimeException("Invalid request");
		 * 
		 * List<String> list = headers.get("SecretToken");
		 * 
		 * if(!list.get(0).equals("gauri@123")) throw new
		 * RuntimeException("Invalid request");
		 */
		
		return chain.filter(exchange);
	}

}
