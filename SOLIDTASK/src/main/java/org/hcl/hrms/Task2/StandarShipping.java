package org.hcl.hrms.Task2;

public class StandarShipping implements ShippingStrategy{
    @Override
    public double CalculateCost(double OrderAmount) {
        return 0.5;
    }
}
