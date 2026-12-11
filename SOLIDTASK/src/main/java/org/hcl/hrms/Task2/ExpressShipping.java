package org.hcl.hrms.Task2;

public class ExpressShipping implements ShippingStrategy{
    @Override
    public double CalculateCost(double OrderAmount) {
        return 15.0;
    }
}
