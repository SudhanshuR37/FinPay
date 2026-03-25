package com.example.finpay.fraud.prototype.impl;

import lombok.Getter;
import lombok.Setter;

import com.example.finpay.fraud.prototype.Prototype;

@Getter
@Setter
public class FraudRule implements Prototype<FraudRule> {

    private String ruleName;

    private double threshold;

    public FraudRule(String ruleName, double threshold) {
        this.ruleName = ruleName;
        this.threshold = threshold;
    }

    @Override
    public FraudRule clone() {

        return new FraudRule(this.ruleName, this.threshold);
    }
}
