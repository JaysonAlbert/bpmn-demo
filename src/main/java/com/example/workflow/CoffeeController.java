package com.example.workflow;

import org.camunda.bpm.engine.RuntimeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/coffee")
public class CoffeeController {

  @Autowired
  private RuntimeService runtimeService;

  @PostMapping("/order")
  public String orderCoffee(@RequestParam("type") String type) {
    runtimeService.startProcessInstanceByKey("coffee-process", java.util.Map.of("coffeeType", type));
    return "Order sent!";
  }
}
