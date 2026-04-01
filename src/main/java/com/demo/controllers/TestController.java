package com.demo.controllers;


//package com.example.demo;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.web.bind.annotation.*;

@RestController
public class TestController {

  @GetMapping("/hello")
  public String hello() {
      return "Hello API Working ✅";
  }

  @GetMapping("/fail")
  @CircuitBreaker(name = "testCB", fallbackMethod = "fallback")
  public String failApi() {
      throw new RuntimeException("Service Failed ❌");
  }

  public String fallback(Exception e){
	    return "Fallback Response Service Down!";
	}
}