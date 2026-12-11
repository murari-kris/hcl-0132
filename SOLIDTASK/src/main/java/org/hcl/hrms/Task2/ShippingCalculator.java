package org.hcl.hrms.Task2;

public class ShippingCalculator {
    public double calculate(ShippingStrategy strategy,double OrderAmount){

        return strategy.CalculateCost(OrderAmount);
    }

}
