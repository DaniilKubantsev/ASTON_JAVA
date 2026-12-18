package org.example.strategy.metric;

public class EuclideanMetric1D implements Metric<Double> {
    @Override
    public Double measure(Double x, Double y) {
        return Math.abs(x - y);
    }
}
