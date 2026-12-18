package org.example.strategy.metric;

public class LogarithmicMetric implements Metric<Double> {
    @Override
    public Double measure(Double x, Double y) {
        if (x.equals(y)) return 0.0;

        return Math.abs(Math.log(x) - Math.log(y));
    }
}
