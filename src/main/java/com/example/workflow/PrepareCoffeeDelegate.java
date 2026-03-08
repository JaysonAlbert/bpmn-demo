package com.example.workflow;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

@Component("prepareCoffeeDelegate")
public class PrepareCoffeeDelegate implements JavaDelegate {

  @Override
  public void execute(DelegateExecution execution) throws Exception {
    String type = (String) execution.getVariable("coffeeType");
    System.out.println("Brewing a fresh " + type + "...");
  }
}
