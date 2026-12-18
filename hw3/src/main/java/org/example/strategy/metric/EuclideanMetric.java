package org.example.strategy.metric;

public class EuclideanMetric implements Metric<Double> {
    @Override
    public Double measure(Double x, Double y) {
        if (x.equals(y)) return 0.0;

        return Math.abs(x - y);
    }
}
